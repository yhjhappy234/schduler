# Binding Lifecycle Specification

## ADDED Requirements

### Requirement: Binding Creation

The system SHALL create a binding record when workload is scheduled to a node.

#### Scenario: Successful binding creation

- **WHEN** scheduler selects a node for workload
- **THEN** binding record is created with status PENDING
- **AND** binding includes workload ID, node ID, zone ID, and resources

#### Scenario: Binding includes allocation

- **WHEN** binding is created
- **THEN** binding records CPU, Memory, and GPU allocation
- **AND** binding records priority and preemptible flag

### Requirement: Binding Confirmation

The system SHALL support binding confirmation after workload starts successfully.

#### Scenario: Confirm binding

- **WHEN** workload has started on node and confirmation is received
- **THEN** binding status changes to CONFIRMED
- **AND** confirmed_at timestamp is set

#### Scenario: Confirm non-existent binding

- **WHEN** confirmation is requested for non-existent binding ID
- **THEN** system returns error SCHD4040 with HTTP 404

### Requirement: Binding Release

The system SHALL support binding release when workload terminates.

#### Scenario: Release binding

- **WHEN** workload terminates and release is requested
- **THEN** binding status changes to COMPLETED
- **AND** resources are returned to node available pool
- **AND** completed_at timestamp is set

#### Scenario: Release updates zone capacity

- **WHEN** binding is released
- **THEN** zone capacity view is updated within 150ms

### Requirement: Binding Timeout Recovery

The system SHALL recover bindings that remain in PENDING state too long.

#### Scenario: Timeout detection

- **WHEN** binding remains in PENDING for more than 60 seconds
- **THEN** recovery worker checks actual workload status
- **AND** if workload is running, binding is auto-confirmed
- **AND** if workload is not running, binding is marked FAILED and resources released

#### Scenario: Timeout recovery retry

- **WHEN** binding is marked FAILED due to timeout
- **AND** workload still needs scheduling
- **THEN** workload can be resubmitted for scheduling

### Requirement: Binding Failure

The system SHALL handle binding failure scenarios.

#### Scenario: Binding failure

- **WHEN** workload fails to start on assigned node
- **THEN** binding status changes to FAILED
- **AND** allocated resources are released
- **AND** error reason is recorded

### Requirement: Binding Query

The system SHALL support querying binding status by workload ID or binding ID.

#### Scenario: Query by workload ID

- **WHEN** user queries binding by workload ID
- **THEN** system returns binding details including status and node assignment

#### Scenario: Query by binding ID

- **WHEN** user queries binding by binding ID
- **THEN** system returns binding details

### Requirement: Binding Recovery on Restart

The system SHALL recover binding state from MySQL on scheduler restart.

#### Scenario: Scheduler restart recovery

- **WHEN** scheduler instance restarts
- **THEN** system loads nodes from MySQL
- **AND** system loads bindings from last 5 minutes with status PENDING or CONFIRMED
- **AND** system rebuilds in-memory node allocated state