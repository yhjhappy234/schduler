# Workload Management Specification

## ADDED Requirements

### Requirement: Workload Creation

The system SHALL allow users to create workloads with unified resource requirements for both VM and Pod types.

#### Scenario: Create VM workload successfully

- **WHEN** user submits a create workload request with type VM, CPU 2000m, Memory 4096MB
- **THEN** system creates a workload record with status PENDING
- **AND** system returns workload ID and creation timestamp

#### Scenario: Create Pod workload successfully

- **WHEN** user submits a create workload request with type POD, CPU 500m, Memory 1024MB
- **THEN** system creates a workload record with status PENDING
- **AND** system returns workload ID and creation timestamp

#### Scenario: Reject invalid resource request

- **WHEN** user submits a workload request with CPU 0 or negative
- **THEN** system returns error code SCHD1000
- **AND** system does not create any workload record

### Requirement: Workload Query

The system SHALL allow users to query workload details by ID.

#### Scenario: Query existing workload

- **WHEN** user queries a workload that exists
- **THEN** system returns workload details including type, resources, status, and constraints

#### Scenario: Query non-existent workload

- **WHEN** user queries a workload ID that does not exist
- **THEN** system returns error code SCHD1001 with HTTP 404

### Requirement: Workload Status Tracking

The system SHALL track workload scheduling status through its lifecycle.

#### Scenario: Status progression

- **WHEN** workload is created
- **THEN** status is PENDING
- **WHEN** workload is successfully scheduled
- **THEN** status becomes SCHEDULED
- **WHEN** workload binding is confirmed
- **THEN** status becomes RUNNING

### Requirement: Workload Priority

The system SHALL support workload priority levels affecting scheduling decisions.

#### Scenario: High priority workload

- **WHEN** workload is created with priority 500 or higher
- **THEN** system records the priority
- **AND** scheduler considers priority for Zone pressure filtering

#### Scenario: Default priority

- **WHEN** workload is created without explicit priority
- **THEN** system assigns default priority based on workload type (VM: 200, POD: 100)

### Requirement: Workload Constraints

The system SHALL support scheduling constraints including affinity, anti-affinity, and zone preferences.

#### Scenario: Zone affinity constraint

- **WHEN** workload is created with required zone affinity to zone-a
- **THEN** scheduler only considers zone-a for placement

#### Scenario: Node label selector

- **WHEN** workload is created with node label selector {"gpu": "true"}
- **THEN** scheduler only considers nodes with matching labels