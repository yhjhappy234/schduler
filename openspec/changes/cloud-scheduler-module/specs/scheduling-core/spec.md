# Scheduling Core Specification

## ADDED Requirements

### Requirement: Two-stage Scheduling Pipeline

The system SHALL implement a two-stage scheduling pipeline: Zone selection followed by Node selection.

#### Scenario: Zone selection stage

- **WHEN** scheduling request arrives at API Gateway
- **THEN** system filters zones by capacity and constraints
- **AND** system scores remaining zones by utilization and cost
- **AND** system selects highest scoring zone

#### Scenario: Node selection stage

- **WHEN** workload reaches scheduler shard for selected zone
- **THEN** system filters nodes by resources and constraints
- **AND** system scores remaining nodes by Most Requested strategy
- **AND** system binds workload to highest scoring node

### Requirement: Node Filtering

The system SHALL filter nodes based on resource availability and constraints.

#### Scenario: Resource sufficiency filter

- **WHEN** node has available CPU >= workload request CPU
- **AND** node has available Memory >= workload request Memory
- **THEN** node passes resource filter

#### Scenario: Node status filter

- **WHEN** node status is READY
- **THEN** node passes status filter
- **WHEN** node status is DRAINING or UNREACHABLE
- **THEN** node is excluded from scheduling

#### Scenario: Affinity filter

- **WHEN** workload requires node with label "gpu=true"
- **AND** node has label "gpu=true"
- **THEN** node passes affinity filter

#### Scenario: Taint tolerance filter

- **WHEN** node has taint with effect NoSchedule
- **AND** workload has matching toleration
- **THEN** node passes taint filter

### Requirement: Most Requested Scoring

The system SHALL score nodes using Most Requested strategy prioritizing higher utilization.

#### Scenario: CPU utilization scoring

- **WHEN** node has CPU utilization 80%
- **THEN** node CPU score is 0.80 × cpu_weight

#### Scenario: Memory utilization scoring

- **WHEN** node has Memory utilization 70%
- **THEN** node Memory score is 0.70 × mem_weight

#### Scenario: Combined scoring

- **WHEN** node has CPU utilization 80%, Memory utilization 70%, cost weight -0.1
- **AND** weights are cpu=0.3, mem=0.3, cost=0.2
- **THEN** total score = (0.80 × 0.3) + (0.70 × 0.3) + (-0.1 × 0.2) = 0.46

### Requirement: Scheduling Latency

The system SHALL complete scheduling within 50ms P99 latency.

#### Scenario: Fast scheduling path

- **WHEN** workload request is processed
- **THEN** scheduling decision is returned within 50ms for 99% of requests

#### Scenario: Timeout handling

- **WHEN** scheduling does not complete within 50ms
- **THEN** system returns timeout error
- **AND** system logs the timeout for monitoring

### Requirement: Scheduling Throughput

The system SHALL support at least 3000 scheduling requests per second.

#### Scenario: High throughput scheduling

- **WHEN** multiple concurrent scheduling requests arrive
- **THEN** system processes at least 3000 requests per second
- **AND** each shard processes requests sequentially to maintain consistency

### Requirement: No Available Resources

The system SHALL handle cases where no node satisfies requirements.

#### Scenario: No suitable node

- **WHEN** no node passes all filters
- **THEN** system returns error code SCHD4001
- **AND** system provides reason in error message

#### Scenario: Insufficient capacity

- **WHEN** all zones have insufficient capacity
- **THEN** system returns error code SCHD4002
- **AND** system suggests retry after capacity expansion