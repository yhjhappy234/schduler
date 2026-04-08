# Scheduling Weight Configuration Specification

## ADDED Requirements

### Requirement: Weight Configuration CRUD

The system SHALL allow administrators to create, read, update, and delete scoring weight configurations.

#### Scenario: Create weight configuration

- **WHEN** admin creates weight config with cpu=0.3, mem=0.3, cost=0.2, affinity=0.1, anti_affinity=0.1
- **THEN** system stores configuration in database
- **AND** configuration becomes available for scheduling

#### Scenario: Update weight configuration

- **WHEN** admin updates existing weight config to cpu=0.4, mem=0.4
- **THEN** system updates configuration
- **AND** new configuration is used within 10 seconds

#### Scenario: Delete weight configuration

- **WHEN** admin deletes a weight configuration
- **THEN** configuration is removed
- **AND** default configuration is used if this was active

### Requirement: Weight Validation

The system SHALL validate weight values to ensure consistency.

#### Scenario: Valid weight sum

- **WHEN** admin creates weight config with sum of weights = 1.0
- **THEN** configuration is accepted

#### Scenario: Invalid weight values

- **WHEN** admin creates weight config with negative value or value > 1.0
- **THEN** system returns validation error SCHD5001

### Requirement: Workload Type Specific Weights

The system SHALL support different weight configurations for different workload types.

#### Scenario: VM-specific weights

- **WHEN** weight config is set for workload_type VM
- **THEN** only VM workloads use this configuration for scoring

#### Scenario: Pod-specific weights

- **WHEN** weight config is set for workload_type POD
- **THEN** only Pod workloads use this configuration for scoring

#### Scenario: Default weights

- **WHEN** weight config is set for workload_type ALL or null
- **THEN** all workload types use this configuration unless type-specific exists

### Requirement: Weight Configuration Activation

The system SHALL support activating and deactivating weight configurations.

#### Scenario: Activate configuration

- **WHEN** admin sets is_active=true on weight config
- **THEN** configuration is used for subsequent scheduling decisions

#### Scenario: Multiple active configurations

- **WHEN** multiple configurations are active for same workload type
- **THEN** system uses the most recently updated configuration

### Requirement: Weight Refresh

The system SHALL refresh weight configuration from database periodically.

#### Scenario: Periodic refresh

- **WHEN** scheduler cache refresh interval (10s) passes
- **THEN** system reloads active weight configurations from database

#### Scenario: Immediate availability

- **WHEN** weight config is updated
- **THEN** changes are reflected within one refresh cycle (max 10s)