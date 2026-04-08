# Zone Management Specification

## ADDED Requirements

### Requirement: Zone Capacity Aggregation

The system SHALL aggregate node capacity by zone for scheduling decisions.

#### Scenario: Zone capacity calculation

- **WHEN** nodes are registered in zone-a with total CPU 30000m
- **THEN** zone-a total capacity is 30000m CPU
- **AND** zone-a available capacity is total minus allocated

#### Scenario: Zone oversell capacity

- **WHEN** zone has oversell budget of 20%
- **THEN** zone available capacity includes oversell budget
- **AND** available = total - allocated + oversell_budget - oversold

### Requirement: Zone Status Management

The system SHALL maintain zone operational status based on capacity pressure.

#### Scenario: READY status

- **WHEN** zone available capacity is greater than 20%
- **THEN** zone status is READY
- **AND** all priority workloads can be scheduled

#### Scenario: PRESSURE status

- **WHEN** zone available capacity is between 5% and 20%
- **THEN** zone status is PRESSURE
- **AND** only medium and high priority workloads can be scheduled

#### Scenario: CRITICAL status

- **WHEN** zone available capacity is less than 5%
- **THEN** zone status is CRITICAL
- **AND** only high priority workloads can be scheduled
- **AND** auto-scaler is triggered

#### Scenario: DRAINING status

- **WHEN** admin triggers zone drain
- **THEN** zone status is DRAINING
- **AND** no new workloads can be scheduled
- **AND** existing workloads are migrated out

### Requirement: Zone Query

The system SHALL provide zone status and capacity information.

#### Scenario: List all zones

- **WHEN** user queries zone list
- **THEN** system returns all zones with status, capacity, and utilization

#### Scenario: Query specific zone

- **WHEN** user queries zone by ID
- **THEN** system returns zone details including node count and average cost

### Requirement: Zone Drain Operation

The system SHALL support graceful zone drain for maintenance.

#### Scenario: Trigger zone drain

- **WHEN** admin triggers drain on zone
- **THEN** zone status changes to DRAINING
- **AND** scheduler stops scheduling new workloads to this zone
- **AND** existing bindings are marked for migration

### Requirement: Zone Capacity Real-time Update

The system SHALL update zone capacity within 150ms of node or binding changes.

#### Scenario: Binding creation updates capacity

- **WHEN** binding is created in zone
- **THEN** zone capacity view is updated within 150ms
- **AND** API Gateway sees updated capacity

#### Scenario: Node addition updates capacity

- **WHEN** new node is added to zone
- **THEN** zone capacity view reflects new node within 150ms