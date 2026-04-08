# System Overview

## Introduction

Cloud Scheduler Platform is an enterprise-grade cloud resource scheduling system designed to efficiently manage and allocate compute resources across multiple zones. The platform supports heterogeneous workloads including Virtual Machines (VMs) and Container Pods.

## Architecture

### High-Level Architecture

```
                                    +-------------------+
                                    |   Admin Console   |
                                    +--------+----------+
                                             |
                                    +--------v----------+
                                    |   Admin Service   |
                                    +--------+----------+
                                             |
+-------------+    +-------------+    +------v-----+    +-------------+    +-------------+
|   External  |--->|   Gateway   |--->|   API      |--->|  Scheduling |--->|   Agent     |
|   Clients   |    |   Service   |    |   Gateway  |    |   Service   |    |   Service   |
+-------------+    +-------------+    +------------+    +-------------+    +-------------+
                                             |
                    +------------------------+------------------------+
                    |                        |                        |
           +--------v--------+      +--------v--------+      +--------v--------+
           |   Workload      |      |   Node Service   |      |   Zone Service  |
           |   Service       |      |                  |      |                 |
           +--------+--------+      +--------+--------+      +--------+--------+
                    |                        |                        |
                    +------------------------+------------------------+
                                             |
                                    +--------v----------+
                                    |   MySQL Database  |
                                    +-------------------+
```

### Core Components

#### API Layer

| Service | Port | Description |
|---------|------|-------------|
| Gateway Service | 8080 | API Gateway, routing, rate limiting |
| Admin Service | 8081 | Administration and configuration |

#### Business Services

| Service | Description |
|---------|-------------|
| Workload Service | Manages workload lifecycle (VM/Pod) |
| Node Service | Manages compute node registration and heartbeats |
| Zone Service | Manages availability zones and capacity |
| Scheduling Service | Core scheduling engine and binding management |
| Agent Service | Node agent for resource monitoring |
| Scaler Service | Auto-scaling based on capacity pressure |

#### Infrastructure

| Component | Description |
|-----------|-------------|
| MySQL | Primary data store |
| Kafka | Event streaming for async communication |
| Redis | Caching layer |

## Key Concepts

### Workload Types

The platform supports two primary workload types:

1. **VM (Virtual Machine)**
   - Long-running virtual machine instances
   - Higher priority by default
   - Non-preemptible by default
   - Supports GPU allocation

2. **POD (Container Pod)**
   - Kubernetes-style container workloads
   - Lower priority by default
   - Preemptible by default
   - Supports affinity/anti-affinity constraints

### Workload Lifecycle

```
PENDING --> SCHEDULED --> RUNNING --> COMPLETED
    |           |            |
    v           v            v
  FAILED     FAILED       FAILED
```

- **PENDING**: Initial state, awaiting scheduling
- **SCHEDULED**: Binding created, waiting for confirmation
- **RUNNING**: Successfully running on a node
- **COMPLETED**: Workload finished successfully
- **FAILED**: Workload failed during any stage

### Node States

| State | Description |
|-------|-------------|
| READY | Node is healthy and accepting workloads |
| DRAINING | Node is draining workloads, no new schedules |
| MAINTENANCE | Node is under maintenance |
| UNREACHABLE | Node is not responding to heartbeats |
| OFFLINE | Node is administratively offline |

### Scheduling Strategy

The scheduler uses a weighted scoring algorithm with configurable weights:

| Weight Factor | Default | Description |
|---------------|---------|-------------|
| CPU Fit | 0.30 | CPU resource matching score |
| Memory Fit | 0.30 | Memory resource matching score |
| Cost | 0.20 | Cost optimization score |
| Affinity | 0.10 | Node affinity score |
| Anti-Affinity | 0.10 | Spread workloads score |

### Oversubscription

The platform supports memory oversubscription:

- Nodes can allocate memory beyond physical capacity
- Oversell budgets define maximum oversubscription limits
- Used primarily for stateless, preemptible workloads

## API Design Principles

### RESTful APIs

All APIs follow RESTful conventions:

- **GET**: Retrieve resources
- **POST**: Create resources
- **PUT**: Update resources
- **DELETE**: Remove resources

### Response Format

All APIs return a consistent response structure:

```json
{
  "code": 200,
  "message": "success",
  "data": { ... },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

### Error Handling

Error responses include:

- Standard HTTP status codes
- Application-specific error codes
- Human-readable error messages
- Trace IDs for debugging

## Scalability

### Horizontal Scaling

- Stateles services can be horizontally scaled
- Load balancer distributes traffic
- Database connection pooling

### Auto-Scaling

The Scaler Service automatically:

1. Monitors zone capacity utilization
2. Triggers scaling based on pressure thresholds
3. Creates new nodes when needed
4. Respects cooldown periods

## High Availability

### Service Availability

- Multiple instances per service
- Health check endpoints
- Graceful shutdown handling

### Data Availability

- MySQL master-slave replication
- Automated backups
- Point-in-time recovery

## Security

### Authentication

- JWT-based authentication
- Role-based access control (RBAC)

### Network Security

- Service-to-service authentication
- Encrypted communication (TLS)

## Technology Stack

| Layer | Technology |
|-------|------------|
| Language | Java 21 |
| Framework | Spring Boot 3.4 |
| ORM | Spring Data JPA |
| Database | MySQL 8.0 |
| Message Queue | Apache Kafka |
| Cache | Redis |
| Build | Maven |
| Testing | JUnit 5, Mockito |

## Module Structure

```
scheduler-platform/
|-- scheduler-common/          # Common utilities and DTOs
|-- scheduler-common-db/       # Database common layer
|-- workload-api/              # Workload API interfaces
|-- workload-service/          # Workload implementation
|-- node-api/                  # Node API interfaces
|-- node-service/              # Node implementation
|-- zone-api/                  # Zone API interfaces
|-- zone-service/              # Zone implementation
|-- scheduling-api/            # Scheduling API interfaces
|-- scheduling-service/        # Scheduling implementation
|-- gateway-api/               # Gateway API interfaces
|-- gateway-service/           # Gateway implementation
|-- agent-api/                 # Agent API interfaces
|-- agent-service/             # Agent implementation
|-- scaler-api/                # Scaler API interfaces
|-- scaler-service/            # Scaler implementation
|-- admin-api/                 # Admin API interfaces
|-- admin-service/             # Admin implementation
|-- aggregator-service/        # Service aggregation
|-- scheduler-app/             # Application starter
|-- scripts/                   # Utility scripts
|-- docs/                      # Documentation
```

## Getting Started

See [Getting Started Guide](../development/getting-started.md) for setup instructions.