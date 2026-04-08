# Zone Pressure Handling Specification

## ADDED Requirements

### Requirement: Pressure Level Detection

The system SHALL detect and track zone pressure levels based on available capacity ratio.

#### Scenario: READY level detection

- **WHEN** zone available capacity ratio > 20%
- **THEN** zone pressure level is READY

#### Scenario: PRESSURE level detection

- **WHEN** zone available capacity ratio is between 5% and 20%
- **THEN** zone pressure level is PRESSURE

#### Scenario: CRITICAL level detection

- **WHEN** zone available capacity ratio < 5%
- **THEN** zone pressure level is CRITICAL

### Requirement: Priority-based Request Filtering

The system SHALL filter scheduling requests based on zone pressure level and workload priority.

#### Scenario: READY zone accepts all

- **WHEN** zone pressure is READY
- **THEN** all priority workloads can be scheduled to this zone

#### Scenario: PRESSURE zone filters low priority

- **WHEN** zone pressure is PRESSURE
- **THEN** only workloads with priority >= 200 (MEDIUM) can be scheduled

#### Scenario: CRITICAL zone filters medium priority

- **WHEN** zone pressure is CRITICAL
- **THEN** only workloads with priority >= 500 (HIGH) can be scheduled

#### Scenario: DRAINING zone rejects all

- **WHEN** zone pressure is DRAINING
- **THEN** no new workloads can be scheduled

### Requirement: Automatic Scaling Trigger

The system SHALL trigger automatic scaling when zone enters CRITICAL state.

#### Scenario: CRITICAL triggers scaling

- **WHEN** zone enters CRITICAL state
- **THEN** auto-scaler is notified to provision new nodes
- **AND** alert is sent to monitoring system

#### Scenario: Sustained PRESSURE triggers scaling

- **WHEN** zone stays in PRESSURE state for more than configured threshold (default 10 minutes)
- **THEN** auto-scaler is notified to provision new nodes

### Requirement: Priority Level Assignment

The system SHALL define standard priority levels for workload classification.

#### Scenario: PRIORITY_CRITICAL (1000)

- **WHEN** workload has priority >= 1000
- **THEN** workload is critical and cannot be rejected due to pressure

#### Scenario: PRIORITY_HIGH (500)

- **WHEN** workload has priority >= 500 and < 1000
- **THEN** workload is high priority and can be scheduled in CRITICAL zones

#### Scenario: PRIORITY_MEDIUM (200)

- **WHEN** workload has priority >= 200 and < 500
- **THEN** workload is medium priority and can be scheduled in PRESSURE zones

#### Scenario: PRIORITY_LOW (100)

- **WHEN** workload has priority < 200
- **THEN** workload is low priority and can only be scheduled in READY zones

### Requirement: Preemptible Workload Demotion

The system SHALL demote preemptible workloads to lowest priority.

#### Scenario: Preemptible demotion

- **WHEN** workload is marked as preemptible=true
- **THEN** workload priority is treated as PRIORITY_BEST_EFFORT (0)
- **AND** workload can be evicted when zone is under pressure

### Requirement: Zone Pressure Alerts

The system SHALL emit alerts when zone pressure changes.

#### Scenario: Pressure level change alert

- **WHEN** zone pressure level changes from READY to PRESSURE
- **THEN** alert with level WARNING is sent
- **WHEN** zone pressure level changes to CRITICAL
- **THEN** alert with level CRITICAL is sent