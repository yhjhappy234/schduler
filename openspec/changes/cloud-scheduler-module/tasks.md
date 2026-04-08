# Cloud Scheduler Module - Implementation Tasks

## 1. Project Setup

- [x] 1.1 Create Maven parent POM with dependency management (com.yhj.scheduler)
- [x] 1.2 Create scheduler-common module with constants, DTOs, exceptions, enums
- [x] 1.3 Create scheduler-common-db module with BaseEntity, BaseRepository, config
- [x] 1.4 Configure JaCoCo plugin for 90% coverage gate
- [x] 1.5 Configure Flyway for database migrations
- [x] 1.6 Create Kafka topics: node-status, binding-events, zone-capacity, workload-scheduling

## 2. Core Domain Models

- [x] 2.1 Create NodeEntity with capacity, allocated, labels, taints fields
- [x] 2.2 Create WorkloadEntity with resources, constraints, priority fields
- [x] 2.3 Create BindingEntity with workload, node, zone, status fields
- [x] 2.4 Create ZoneCapacityEntity with aggregated capacity fields
- [x] 2.5 Create ScoringWeightsEntity with weight values and workload type
- [x] 2.6 Create ScalePolicyEntity with zone scaling configuration
- [x] 2.7 Create Flyway migration scripts for all tables

## 3. Workload Module

- [ ] 3.1 Create workload-api module with WorkloadService interface and DTOs
- [ ] 3.2 Create workload-service module with Spring Boot configuration
- [ ] 3.3 Implement WorkloadServiceImpl with create, query, status tracking
- [ ] 3.4 Implement WorkloadController REST endpoints (/api/v1/workloads)
- [ ] 3.5 Implement WorkloadRepository with custom queries
- [ ] 3.6 Implement WorkloadMapper using MapStruct
- [ ] 3.7 Write unit tests for WorkloadServiceImpl (90% coverage)

## 4. Node Module

- [ ] 4.1 Create node-api module with NodeService interface and DTOs
- [ ] 4.2 Create node-service module with Spring Boot configuration
- [ ] 4.3 Implement NodeServiceImpl with register, status management
- [ ] 4.4 Implement NodeController REST endpoints (/api/v1/nodes)
- [ ] 4.5 Implement NodeRepository with capacity queries
- [ ] 4.6 Implement NodeMapper using MapStruct
- [ ] 4.7 Write unit tests for NodeServiceImpl (90% coverage)

## 5. Zone Module

- [ ] 5.1 Create zone-api module with ZoneService interface and DTOs
- [ ] 5.2 Create zone-service module with Spring Boot configuration
- [ ] 5.3 Implement ZoneServiceImpl with capacity aggregation, status management
- [ ] 5.4 Implement ZoneController REST endpoints (/api/v1/zones)
- [ ] 5.5 Implement ZoneRepository with aggregation queries
- [ ] 5.6 Implement ZoneMapper using MapStruct
- [ ] 5.7 Write unit tests for ZoneServiceImpl (90% coverage)

## 6. Scheduling Core Module

- [ ] 6.1 Create scheduling-api module with interfaces and DTOs
- [ ] 6.2 Create scheduling-service module with Spring Boot and Kafka configuration
- [ ] 6.3 Implement NodeCache for in-memory node state management
- [ ] 6.4 Implement MostRequestedScorer with configurable weights
- [ ] 6.5 Implement NodeFilter with resource, status, affinity, taint filters
- [ ] 6.6 Implement SchedulingPipeline (Filter → Score → Bind)
- [ ] 6.7 Implement ZoneBasedSchedulerShard with single-thread executor
- [ ] 6.8 Implement AsyncPersister for batch MySQL writes
- [ ] 6.9 Implement SchedulingController REST endpoints (/api/v1/scheduling)
- [ ] 6.10 Configure Kafka consumer for workload-scheduling topic
- [ ] 6.11 Emit binding events to binding-events topic
- [ ] 6.12 Write unit tests for all scheduling components (90% coverage)

## 7. Gateway Module

- [ ] 7.1 Create gateway-api module with ZoneSelector interface
- [ ] 7.2 Create gateway-service module with Spring Boot configuration
- [ ] 7.3 Implement ZoneCapacityView consuming zone-capacity topic
- [ ] 7.4 Implement ZoneSelectorImpl with Most Requested + Cost optimization
- [ ] 7.5 Implement pressure-level filtering (READY/PRESSURE/CRITICAL)
- [ ] 7.6 Configure Kafka producer for workload-scheduling topic
- [ ] 7.7 Write unit tests for gateway components (90% coverage)

## 8. Aggregator Module (Kafka Streams)

- [ ] 8.1 Create aggregator-service module with Kafka Streams configuration
- [ ] 8.2 Implement ZoneCapacityAggregator consuming node-status and binding-events
- [ ] 8.3 Implement zone capacity aggregation logic with KTable
- [ ] 8.4 Output aggregated results to zone-capacity topic
- [ ] 8.5 Implement MySQL persistence (every 30s)
- [ ] 8.6 Implement startup recovery from MySQL
- [ ] 8.7 Write unit tests for aggregator (90% coverage)

## 9. Agent Communication Module

- [ ] 9.1 Create agent-api module with AgentService interface
- [ ] 9.2 Create agent-service module with Spring Boot configuration
- [ ] 9.3 Implement NodeStatusConsumer for node-status topic
- [ ] 9.4 Implement HeartbeatMonitor with 90s timeout detection
- [ ] 9.5 Implement node failure handling and binding recovery
- [ ] 9.6 Implement agent reconnection handling
- [ ] 9.7 Write unit tests for agent communication (90% coverage)

## 10. Binding Lifecycle Module

- [ ] 10.1 Implement BindingService with create, confirm, release operations
- [ ] 10.2 Implement BindingRepository with status and time queries
- [ ] 10.3 Implement BindingTimeoutRecovery worker (60s timeout)
- [ ] 10.4 Implement recovery logic for PENDING bindings on restart
- [ ] 10.5 Implement binding status query endpoints
- [ ] 10.6 Write unit tests for binding lifecycle (90% coverage)

## 11. Zone Pressure Handling

- [ ] 11.1 Implement pressure level detection (READY/PRESSURE/CRITICAL/DRAINING)
- [ ] 11.2 Implement priority-based request filtering in ZoneSelector
- [ ] 11.3 Implement preemptible workload demotion logic
- [ ] 11.4 Implement pressure change alert emission
- [ ] 11.5 Write unit tests for pressure handling (90% coverage)

## 12. Weight Configuration Module

- [ ] 12.1 Create admin-api module with WeightConfigService interface
- [ ] 12.2 Create admin-service module with Spring Boot configuration
- [ ] 12.3 Implement WeightConfigService with CRUD operations
- [ ] 12.4 Implement WeightConfigController REST endpoints (/api/v1/admin/scoring-weights)
- [ ] 12.5 Implement weight validation (sum check, value range)
- [ ] 12.6 Implement workload-type-specific weight handling
- [ ] 12.7 Implement periodic weight cache refresh (10s)
- [ ] 12.8 Write unit tests for weight configuration (90% coverage)

## 13. Auto Scaling Module

- [ ] 13.1 Create scaler-api module with ScaleService interface
- [ ] 13.2 Create scaler-service module with Spring Boot configuration
- [ ] 13.3 Implement ZoneAutoScaler with pressure monitoring
- [ ] 13.4 Implement scale-up trigger for CRITICAL and sustained PRESSURE
- [ ] 13.5 Implement scale policy CRUD via ScalePolicyController
- [ ] 13.6 Implement cooldown enforcement (5 minutes)
- [ ] 13.7 Implement max nodes limit check
- [ ] 13.8 Implement scaling alert emission
- [ ] 13.9 Write unit tests for auto-scaling (90% coverage)

## 14. Aggregate Application

- [ ] 14.1 Create scheduler-app module as aggregation starter
- [ ] 14.2 Create SchedulerApplication with scanBasePackages="com.yhj.scheduler"
- [ ] 14.3 Configure application.yml aggregating all module configs
- [ ] 14.4 Configure multi-DataSource for MySQL
- [ ] 14.5 Create shared Thymeleaf layout templates

## 15. Recovery and Reconciliation

- [ ] 15.1 Implement Reconciler for MySQL-to-memory consistency check (every 5 minutes)
- [ ] 15.2 Implement Scheduler restart recovery flow
- [ ] 15.3 Implement oversell monitor with threshold detection
- [ ] 15.4 Implement mitigation strategies (preemption, migration)

## 16. Integration Testing

- [ ] 16.1 Write integration tests for workload-service (@SpringBootTest)
- [ ] 16.2 Write integration tests for node-service (@SpringBootTest)
- [ ] 16.3 Write integration tests for scheduling-service (@SpringBootTest)
- [ ] 16.4 Write integration tests for gateway-service (@SpringBootTest)
- [ ] 16.5 Write Kafka integration tests using embedded Kafka
- [ ] 16.6 Ensure all integration tests pass

## 17. E2E Testing

- [ ] 17.1 Create scripts/e2e_test directory structure
- [ ] 17.2 Create pytest configuration (conftest.py, requirements.txt)
- [ ] 17.3 Create HTTP client utility (utils/http_client.py)
- [ ] 17.4 Create test data factory (utils/data_factory.py)
- [ ] 17.5 Write E2E tests for workload API
- [ ] 17.6 Write E2E tests for scheduling API
- [ ] 17.7 Write E2E tests for admin API
- [ ] 17.8 Ensure all E2E tests pass

## 18. Documentation

- [ ] 18.1 Create docs/architecture/system-overview.md
- [ ] 18.2 Create docs/architecture/database-design.md with ER diagram
- [ ] 18.3 Create docs/api/workload-api.md
- [ ] 18.4 Create docs/api/scheduling-api.md
- [ ] 18.5 Create docs/api/admin-api.md
- [ ] 18.6 Create docs/development/getting-started.md
- [ ] 18.7 Create docs/development/testing-guide.md

## 19. Performance Validation

- [ ] 19.1 Create performance test suite for scheduling latency (P99 < 50ms)
- [ ] 19.2 Create performance test for throughput (> 3000 TPS)
- [ ] 19.3 Create performance test for zone capacity latency (< 150ms)
- [ ] 19.4 Validate all performance targets are met

## 20. Final Verification

- [ ] 20.1 Run `mvn clean verify` - all tests pass
- [ ] 20.2 Verify JaCoCo coverage >= 90% for all modules
- [ ] 20.3 Run E2E tests - all pass
- [ ] 20.4 Review all API documentation is complete
- [ ] 20.5 Final code review and cleanup