# Testing Guide

## Overview

This guide covers the testing strategy for the Cloud Scheduler Platform, including unit tests, integration tests, and end-to-end tests.

## Test Coverage Requirements

- **Minimum Line Coverage**: 90%
- **Minimum Branch Coverage**: 90%
- Coverage is enforced by JaCoCo during the `verify` phase.

## Test Categories

### 1. Unit Tests

Unit tests are located in `src/test/java` and use JUnit 5 and Mockito.

```java
@ExtendWith(MockitoExtension.class)
class WorkloadServiceImplTest {

    @Mock
    private WorkloadRepository repository;

    @Mock
    private WorkloadMapper mapper;

    @InjectMocks
    private WorkloadServiceImpl service;

    @Test
    void shouldCreateWorkload() {
        // Arrange
        CreateWorkloadRequest request = new CreateWorkloadRequest();
        // ... setup request

        // Act
        var result = service.createWorkload(request);

        // Assert
        assertNotNull(result);
        verify(repository).save(any());
    }
}
```

### 2. Integration Tests

Integration tests use `@SpringBootTest` and test the full Spring context.

```java
@SpringBootTest
@Transactional
class WorkloadServiceIntegrationTest {

    @Autowired
    private WorkloadService workloadService;

    @Autowired
    private WorkloadRepository workloadRepository;

    @Test
    void shouldPersistWorkload() {
        // Test full integration
    }
}
```

### 3. End-to-End Tests

E2E tests are located in `scripts/e2e_test/` and use pytest.

```python
def test_create_workload(api_client, data_factory):
    """Test workload creation via API."""
    workload = data_factory.create_workload_request()
    response = api_client.post("/api/v1/workloads", json=workload)
    assert response.status_code == 200
```

## Running Tests

### Unit Tests

```bash
mvn test
```

### Integration Tests

```bash
mvn verify -Pintegration-test
```

### All Tests with Coverage

```bash
mvn clean verify
```

### Specific Module Tests

```bash
cd workload-service
mvn test
```

## Test Data

### Data Factory

Use the `TestDataFactory` for creating test data:

```java
@Test
void testWithFactory() {
    var workload = TestDataFactory.createWorkload();
    var node = TestDataFactory.createNode();
}
```

### Test Fixtures

Test fixtures are defined in `src/test/resources/fixtures/`.

## Mocking

### Mocking External Services

```java
@MockBean
private KafkaTemplate<String, Object> kafkaTemplate;

@Test
void shouldSendMessage() {
    // Kafka template is mocked
}
```

### Mocking Time

```java
@Mock
private Clock clock;

@BeforeEach
void setup() {
    when(clock.instant()).thenReturn(Instant.parse("2024-01-01T00:00:00Z"));
}
```

## Test Configuration

### application-test.yml

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
  kafka:
    bootstrap-servers: ${spring.embedded.kafka.brokers}
```

## Best Practices

### 1. Test Naming

```java
// Good
@Test
void shouldReturnWorkloadWhenExists() {}

@Test
void shouldThrowExceptionWhenWorkloadNotFound() {}

// Bad
@Test
void test1() {}
```

### 2. Test Structure

Use Given-When-Then pattern:

```java
@Test
void shouldScheduleWorkload() {
    // Given
    var workload = createWorkload();
    var node = createNode();

    // When
    var result = scheduler.schedule(workload);

    // Then
    assertThat(result.getNodeId()).isEqualTo(node.getId());
}
```

### 3. Assertions

Use AssertJ for fluent assertions:

```java
assertThat(result)
    .isNotNull()
    .extracting("id", "status")
    .contains("workload-1", WorkloadStatus.SCHEDULED);
```

## Continuous Integration

Tests run automatically on:
- Pull requests
- Commits to main branch
- Release tags

## Coverage Reports

After running tests, view the coverage report:

```bash
open target/site/jacoco/index.html
```

## Performance Testing

Performance tests validate the 3000+ TPS requirement:

```java
@Test
void shouldHandleHighThroughput() {
    var requests = IntStream.range(0, 10000)
        .mapToObj(i -> createScheduleRequest())
        .toList();

    var start = System.currentTimeMillis();
    requests.parallelStream().forEach(gateway::submit);
    var duration = System.currentTimeMillis() - start;

    assertThat(duration).isLessThan(3000); // 10k requests in < 3s
}
```

## Troubleshooting Tests

### Flaky Tests

1. Use `@RepeatedTest` for unstable tests
2. Check for timing issues
3. Ensure proper test isolation

### Database Tests

1. Use `@Transactional` for automatic rollback
2. Clean up data in `@AfterEach`
