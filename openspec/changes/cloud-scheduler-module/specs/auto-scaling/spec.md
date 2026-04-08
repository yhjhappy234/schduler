# Auto Scaling Specification

## ADDED Requirements

### Requirement: Scale-up Trigger

The system SHALL trigger scale-up when zone enters CRITICAL pressure state.

#### Scenario: CRITICAL triggers immediate scale-up

- **WHEN** zone enters CRITICAL state
- **THEN** scaler provisions critical_scale_count nodes (default 3)
- **AND** scaler sends CRITICAL alert

#### Scenario: Sustained PRESSURE triggers scale-up

- **WHEN** zone stays in PRESSURE state for more than pressure_threshold_minutes (default 10)
- **THEN** scaler provisions pressure_scale_count nodes (default 1)
- **AND** scaler sends WARNING alert

### Requirement: Scale Policy Configuration

The system SHALL support per-zone scale policies.

#### Scenario: Create scale policy

- **WHEN** admin creates scale policy for zone with critical_scale_count=5, pressure_scale_count=2
- **THEN** policy is stored and used for scaling decisions

#### Scenario: Default scale policy

- **WHEN** zone has no explicit scale policy
- **THEN** default policy is used with critical_scale_count=3, pressure_scale_count=1

### Requirement: Scale Cooldown

The system SHALL enforce cooldown period between scaling operations.

#### Scenario: Cooldown enforcement

- **WHEN** scale-up has been triggered for zone
- **THEN** no additional scale-up is triggered during cooldown period (default 5 minutes)

#### Scenario: Cooldown bypass for CRITICAL

- **WHEN** zone enters CRITICAL state
- **AND** cooldown period has not elapsed since last scale
- **THEN** scale-up is still triggered (CRITICAL overrides cooldown)

### Requirement: Maximum Node Limit

The system SHALL enforce maximum node count per zone.

#### Scenario: Max nodes check

- **WHEN** scale-up would cause zone to exceed max_nodes
- **THEN** scale-up is capped to not exceed max_nodes
- **AND** alert is sent indicating max capacity reached

#### Scenario: Max nodes already reached

- **WHEN** zone already has max_nodes
- **AND** scale-up is needed
- **THEN** no new nodes are provisioned
- **AND** CRITICAL alert is sent

### Requirement: Node Specification

The system SHALL provision nodes with specified resource configuration.

#### Scenario: Provision with specification

- **WHEN** scale-up is triggered
- **THEN** new nodes are provisioned with node_spec_cpu, node_spec_mem, node_spec_gpu
- **AND** new nodes are registered in the same zone

### Requirement: Scale-down Support

The system SHALL support scale-down when zone is over-provisioned.

#### Scenario: Low utilization scale-down

- **WHEN** zone utilization drops below 30%
- **AND** zone has more nodes than minimum
- **THEN** scaler marks nodes for drain and removal

#### Scenario: Preemptible workload eviction first

- **WHEN** scale-down is needed
- **THEN** preemptible workloads are evicted first
- **AND** nodes are drained before removal

### Requirement: Scaling Alerts

The system SHALL send alerts for scaling events.

#### Scenario: Scale-up alert

- **WHEN** scale-up is triggered
- **THEN** alert includes zone ID, trigger reason, nodes being added, new expected total

#### Scenario: Max capacity alert

- **WHEN** zone reaches max_nodes capacity
- **THEN** alert is sent with level CRITICAL
- **AND** alert indicates no more capacity can be added

### Requirement: Scale Policy CRUD

The system SHALL support CRUD operations on scale policies.

#### Scenario: Update scale policy

- **WHEN** admin updates scale policy
- **THEN** policy is updated in database
- **AND** new policy is used for subsequent scaling decisions

#### Scenario: Disable scaling for zone

- **WHEN** admin sets enabled=false on scale policy
- **THEN** no automatic scaling occurs for this zone
- **AND** manual scaling may still be possible