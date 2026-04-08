# Database Design

## Overview

The Cloud Scheduler Platform uses MySQL 8.0 as its primary database. This document describes the database schema, table designs, and relationships.

## Schema Diagram

```
+----------------+       +----------------+       +----------------+
|    nodes       |       |   workloads    |       |   bindings    |
+----------------+       +----------------+       +----------------+
| id (PK)        |       | id (PK)        |       | id (PK)        |
| zone_id (FK)   |------>| type           |<------| workload_id   |
| type           |       | status         |       | workload_type  |
| status         |       | request_cpu    |       | node_id (FK)   |--+
| capacity_cpu   |       | request_mem    |       | zone_id (FK)   |  |
| capacity_mem   |       | request_gpu    |       | status         |  |
| capacity_gpu   |       | limit_cpu      |       | request_cpu    |  |
| allocated_cpu  |       | limit_mem      |       | request_mem    |  |
| allocated_mem  |       | priority       |       | request_gpu    |  |
| allocated_gpu  |       | preemptible    |       | limit_cpu      |  |
| oversell_*     |       | constraints    |       | limit_mem      |  |
| cost_per_cpu   |       | scheduled_at   |       | priority       |  |
| labels         |       +----------------+       | preemptible    |  |
| taints         |                                +----------------+  |
| last_heartbeat |                                |                  |
+----------------+                                +------------------+
       |                                                   |
       v                                                   v
+----------------+                                +----------------+
| zone_capacity  |                                | (same node)    |
+----------------+                                +----------------+
| id (PK)        |
| zone_id (UK)   |
| status         |
| total_cpu      |
| total_mem      |
| total_gpu      |
| allocated_*    |
| available_*    |
| oversell_*     |
| node_count     |
| utilization    |
| avg_cost_per_* |
+----------------+

+----------------+       +----------------+
| scoring_weights|       | scale_policies |
+----------------+       +----------------+
| id (PK)        |       | id (PK)        |
| name           |       | zone_id (UK)   |
| cpu_weight     |       | enabled        |
| mem_weight     |       | critical_*     |
| cost_weight    |       | pressure_*     |
| affinity_*     |       | max_nodes      |
| anti_affinity_*|       | node_spec_*    |
| workload_type  |       | cooldown_*     |
| is_active      |       +----------------+
+----------------+
```

## Table Definitions

### nodes

Stores compute node information and resource allocation.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| zone_id | VARCHAR(32) | NO | Zone identifier |
| type | VARCHAR(16) | NO | Node type (COMPUTE, GPU, HIGH_MEM) |
| status | VARCHAR(16) | NO | Node status (READY, DRAINING, etc.) |
| capacity_cpu | BIGINT | NO | Total CPU capacity (millicores) |
| capacity_mem | BIGINT | NO | Total memory capacity (bytes) |
| capacity_gpu | BIGINT | NO | Total GPU capacity |
| allocated_cpu | BIGINT | NO | Allocated CPU (millicores) |
| allocated_mem | BIGINT | NO | Allocated memory (bytes) |
| allocated_gpu | BIGINT | NO | Allocated GPU |
| oversell_budget_cpu | BIGINT | NO | CPU oversubscription budget |
| oversell_budget_mem | BIGINT | NO | Memory oversubscription budget |
| oversold_cpu | BIGINT | NO | Currently oversold CPU |
| oversold_mem | BIGINT | NO | Currently oversold memory |
| cost_per_cpu | DECIMAL(10,4) | YES | Cost per CPU unit |
| labels | JSON | YES | Node labels (key-value pairs) |
| taints | JSON | YES | Node taints |
| last_heartbeat | DATETIME | NO | Last heartbeat timestamp |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

**Indexes:**
- `idx_zone_id` on `zone_id`
- `idx_status` on `status`

### workloads

Stores workload definitions and lifecycle state.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| type | VARCHAR(8) | NO | Workload type (VM, POD) |
| status | VARCHAR(16) | NO | Workload status |
| request_cpu | BIGINT | NO | Requested CPU (millicores) |
| request_mem | BIGINT | NO | Requested memory (bytes) |
| request_gpu | BIGINT | NO | Requested GPU |
| limit_cpu | BIGINT | YES | CPU limit for oversubscription |
| limit_mem | BIGINT | YES | Memory limit for oversubscription |
| priority | INT | NO | Scheduling priority (higher = more important) |
| preemptible | BOOLEAN | NO | Can be preempted by higher priority workloads |
| constraints | JSON | YES | Scheduling constraints (affinity, zone, etc.) |
| scheduled_at | DATETIME | YES | Timestamp when scheduled |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

**Indexes:**
- `idx_status` on `status`

### bindings

Stores the relationship between workloads and nodes.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| workload_id | VARCHAR(36) | NO | Workload ID |
| workload_type | VARCHAR(8) | NO | Workload type |
| node_id | VARCHAR(36) | NO | Node ID |
| zone_id | VARCHAR(32) | NO | Zone ID |
| status | VARCHAR(16) | NO | Binding status |
| request_cpu | BIGINT | NO | CPU request (millicores) |
| request_mem | BIGINT | NO | Memory request (bytes) |
| request_gpu | BIGINT | NO | GPU request |
| limit_cpu | BIGINT | YES | CPU limit |
| limit_mem | BIGINT | YES | Memory limit |
| priority | INT | NO | Priority at binding time |
| preemptible | BOOLEAN | NO | Preemptible flag at binding time |
| confirmed_at | DATETIME | YES | Confirmation timestamp |
| completed_at | DATETIME | YES | Completion timestamp |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

**Indexes:**
- `idx_workload_id` on `workload_id`
- `idx_node_id` on `node_id`
- `idx_zone_id` on `zone_id`
- `idx_status_created` on `(status, created_at)`

### zone_capacity

Stores aggregate capacity information for each zone.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| zone_id | VARCHAR(32) | NO | Zone identifier (unique) |
| status | VARCHAR(16) | NO | Zone status |
| total_cpu | BIGINT | NO | Total CPU across all nodes |
| total_mem | BIGINT | NO | Total memory across all nodes |
| total_gpu | BIGINT | NO | Total GPU across all nodes |
| allocated_cpu | BIGINT | NO | Allocated CPU |
| allocated_mem | BIGINT | NO | Allocated memory |
| allocated_gpu | BIGINT | NO | Allocated GPU |
| available_cpu | BIGINT | NO | Available CPU |
| available_mem | BIGINT | NO | Available memory |
| available_gpu | BIGINT | NO | Available GPU |
| oversell_budget_cpu | BIGINT | NO | Total oversell budget CPU |
| oversell_budget_mem | BIGINT | NO | Total oversell budget memory |
| oversold_cpu | BIGINT | NO | Currently oversold CPU |
| oversold_mem | BIGINT | NO | Currently oversold memory |
| node_count | INT | NO | Number of nodes in zone |
| utilization | DECIMAL(5,4) | YES | Current utilization percentage |
| avg_cost_per_cpu | DECIMAL(10,4) | YES | Average cost per CPU |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

### scoring_weights

Stores configurable scoring weights for scheduling decisions.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| name | VARCHAR(32) | NO | Configuration name |
| cpu_weight | DECIMAL(3,2) | NO | CPU fit weight (0.00-1.00) |
| mem_weight | DECIMAL(3,2) | NO | Memory fit weight (0.00-1.00) |
| cost_weight | DECIMAL(3,2) | NO | Cost optimization weight (0.00-1.00) |
| affinity_weight | DECIMAL(3,2) | NO | Affinity weight (0.00-1.00) |
| anti_affinity_weight | DECIMAL(3,2) | NO | Anti-affinity weight (0.00-1.00) |
| workload_type | VARCHAR(8) | YES | Workload type (null = all types) |
| is_active | BOOLEAN | NO | Active configuration flag |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

### scale_policies

Stores auto-scaling policies for each zone.

| Column | Type | Nullable | Description |
|--------|------|----------|-------------|
| id | VARCHAR(36) | NO | Primary key (UUID) |
| zone_id | VARCHAR(32) | NO | Zone identifier (unique) |
| enabled | BOOLEAN | NO | Policy enabled flag |
| critical_scale_count | INT | NO | Nodes to add on critical pressure |
| pressure_scale_count | INT | NO | Nodes to add on pressure |
| pressure_threshold_minutes | INT | NO | Threshold duration for pressure |
| max_nodes | INT | NO | Maximum nodes in zone |
| node_spec_cpu | BIGINT | NO | CPU spec for new nodes |
| node_spec_mem | BIGINT | NO | Memory spec for new nodes |
| node_spec_gpu | BIGINT | NO | GPU spec for new nodes |
| cooldown_minutes | INT | NO | Cooldown between scale events |
| created_at | DATETIME | NO | Creation timestamp |
| updated_at | DATETIME | NO | Last update timestamp |
| version | BIGINT | YES | Optimistic lock version |

## Relationships

### Node -> Zone

- Each node belongs to exactly one zone
- Zone capacity aggregates node resources

### Workload -> Binding

- Each workload can have at most one active binding
- Binding history is preserved for completed workloads

### Node -> Binding

- A node can have multiple bindings
- Bindings track resource allocation per node

## Data Integrity

### Constraints

1. **Primary Keys**: UUID-based for distributed ID generation
2. **Foreign Keys**: Logical relationships maintained by application
3. **Unique Constraints**: Zone ID in zone_capacity and scale_policies
4. **Check Constraints**: Validated at application level

### Optimistic Locking

All entities use a `version` column for optimistic locking:

```java
@Version
private Long version;
```

### Soft Delete

Currently, records are hard-deleted. Future versions may implement soft delete:

```sql
ALTER TABLE workloads ADD COLUMN deleted_at DATETIME DEFAULT NULL;
```

## Indexing Strategy

### Primary Indexes

- All tables have clustered indexes on `id`
- UUID primary keys for distributed generation

### Secondary Indexes

1. **Query Optimization**: Indexes on frequently queried columns
2. **Covering Indexes**: Include commonly selected columns
3. **Composite Indexes**: For multi-column query patterns

### Index Maintenance

```sql
-- Analyze index usage
ANALYZE TABLE nodes;
ANALYZE TABLE workloads;
ANALYZE TABLE bindings;

-- Check index cardinality
SHOW INDEX FROM nodes;
```

## Migration Strategy

Database migrations are managed by Flyway:

```
db/migration/
|-- V1__create_initial_tables.sql
|-- V2__add_new_column.sql
|-- V3__create_index.sql
```

Migration naming convention: `V{number}__{description}.sql`

## Performance Considerations

### Connection Pooling

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      connection-timeout: 30000
```

### Query Optimization

1. Use prepared statements
2. Avoid N+1 queries with JPA fetch joins
3. Paginate large result sets
4. Use appropriate isolation levels

### Partitioning (Future)

For high-volume tables, consider partitioning:

```sql
-- Partition bindings by created_at
ALTER TABLE bindings PARTITION BY RANGE (YEAR(created_at)) (
    PARTITION p2024 VALUES LESS THAN (2025),
    PARTITION p2025 VALUES LESS THAN (2026),
    PARTITION pmax VALUES LESS THAN MAXVALUE
);
```

## Backup Strategy

1. **Daily Full Backup**: Complete database dump
2. **Binary Log Backup**: Point-in-time recovery capability
3. **Cross-Region Replication**: Disaster recovery