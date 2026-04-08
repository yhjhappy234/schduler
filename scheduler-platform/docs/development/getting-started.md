# Getting Started Guide

## Prerequisites

- JDK 21+
- Maven 3.9+
- MySQL 8.0+
- Kafka 3.0+
- Docker (optional, for local development)

## Quick Start

### 1. Clone the Repository

```bash
git clone https://github.com/yhjhappy234/schduler.git
cd schduler/scheduler-platform
```

### 2. Build the Project

```bash
mvn clean install -DskipTests
```

### 3. Configure Database

Create a MySQL database:

```sql
CREATE DATABASE scheduler_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'scheduler'@'%' IDENTIFIED BY 'scheduler123';
GRANT ALL PRIVILEGES ON scheduler_db.* TO 'scheduler'@'%';
FLUSH PRIVILEGES;
```

### 4. Configure Application

Edit `scheduler-app/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/scheduler_db
    username: scheduler
    password: scheduler123
```

### 5. Start Kafka

```bash
# Create required topics
./scripts/create-kafka-topics.sh
```

### 6. Run the Application

```bash
cd scheduler-app
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## Module Structure

```
scheduler-platform/
├── scheduler-common/          # Shared utilities, constants, DTOs
├── scheduler-common-db/       # Database infrastructure
├── workload-api/              # Workload API interfaces
├── workload-service/          # Workload service implementation
├── node-api/                  # Node API interfaces
├── node-service/              # Node service implementation
├── zone-api/                  # Zone API interfaces
├── zone-service/              # Zone service implementation
├── scheduling-api/            # Scheduling API interfaces
├── scheduling-service/        # Scheduling service implementation
├── gateway-api/               # Gateway API interfaces
├── gateway-service/           # Gateway service implementation
├── aggregator-service/        # Kafka Streams aggregator
├── agent-api/                 # Agent API interfaces
├── agent-service/             # Agent communication service
├── scaler-api/                # Scaler API interfaces
├── scaler-service/            # Auto-scaling service
├── admin-api/                 # Admin API interfaces
├── admin-service/             # Admin service implementation
└── scheduler-app/             # Main application entry point
```

## API Endpoints

| Service | Base Path | Description |
|---------|-----------|-------------|
| Workload | `/api/v1/workloads` | Workload management |
| Node | `/api/v1/nodes` | Node management |
| Zone | `/api/v1/zones` | Zone capacity management |
| Scheduling | `/api/v1/scheduling` | Scheduling operations |
| Gateway | `/api/v1/gateway` | Workload submission |
| Admin | `/api/v1/admin` | Configuration management |
| Scaler | `/api/v1/scaler` | Scaling policies |

## Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `SPRING_PROFILES_ACTIVE` | Active profile | `dev` |
| `DB_HOST` | Database host | `localhost` |
| `DB_PORT` | Database port | `3306` |
| `KAFKA_BOOTSTRAP_SERVERS` | Kafka servers | `localhost:9092` |

### Application Profiles

- `dev` - Development mode with debug logging
- `prod` - Production mode with optimized settings
- `test` - Testing mode with embedded dependencies

## Testing

```bash
# Run unit tests
mvn test

# Run integration tests
mvn verify -Pintegration-test

# Run with coverage
mvn verify jacoco:report
```

## Docker Deployment

```bash
# Build Docker image
docker build -t scheduler-platform:latest .

# Run container
docker run -d \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=mysql \
  -e KAFKA_BOOTSTRAP_SERVERS=kafka:9092 \
  scheduler-platform:latest
```

## Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Check MySQL is running
   - Verify credentials in application.yml

2. **Kafka Connection Failed**
   - Ensure Kafka is running
   - Check topic creation script

3. **Port Already in Use**
   - Change port in application.yml: `server.port: 8081`

### Logs

Application logs are written to:
- Console output (default)
- `/var/log/scheduler/` (production)

Enable debug logging:
```yaml
logging:
  level:
    com.yhj.scheduler: DEBUG
```
