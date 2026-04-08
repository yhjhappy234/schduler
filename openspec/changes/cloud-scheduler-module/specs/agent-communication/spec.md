# Agent Communication Specification

## ADDED Requirements

### Requirement: Node Status Push

The system SHALL receive node status updates pushed by agents via Kafka.

#### Scenario: Resource update push

- **WHEN** agent pushes resource update with CPU usage, Memory usage, GPU usage
- **THEN** system updates node in-memory state
- **AND** node metrics are available for scoring

#### Scenario: Status change push

- **WHEN** agent pushes status change (e.g., entering maintenance)
- **THEN** system updates node status immediately
- **AND** scheduler stops scheduling to this node if status is not READY

### Requirement: Heartbeat Monitoring

The system SHALL monitor agent heartbeats to detect node failures.

#### Scenario: Heartbeat received

- **WHEN** agent sends heartbeat
- **THEN** system updates node last_heartbeat timestamp
- **AND** node remains in READY status

#### Scenario: Heartbeat timeout

- **WHEN** no heartbeat received for 90 seconds (3 × 30s interval)
- **THEN** system marks node as UNREACHABLE
- **AND** system initiates binding recovery process

### Requirement: Node Failure Handling

The system SHALL handle node failure by migrating or releasing bindings.

#### Scenario: Preemptible workload migration

- **WHEN** node becomes UNREACHABLE
- **AND** binding has preemptible=true
- **THEN** binding is released
- **AND** workload can be rescheduled

#### Scenario: Non-preemptible workload handling

- **WHEN** node becomes UNREACHABLE
- **AND** binding has preemptible=false
- **THEN** binding is marked for recovery
- **AND** system waits for node recovery or manual intervention

### Requirement: Agent Reconnection

The system SHALL handle agent reconnection after temporary failure.

#### Scenario: Agent reconnects

- **WHEN** agent reconnects after being UNREACHABLE
- **THEN** system checks actual workload status on node
- **AND** if workloads still running, bindings are restored
- **AND** node status returns to READY

### Requirement: Status Push Frequency

The system SHALL define status push policies for agents.

#### Scenario: Regular heartbeat

- **WHEN** 30 seconds have passed since last heartbeat
- **THEN** agent sends heartbeat regardless of state changes

#### Scenario: Immediate status change

- **WHEN** node status changes (e.g., entering maintenance)
- **THEN** agent pushes update immediately without waiting for interval

#### Scenario: Incremental resource update

- **WHEN** resource usage changes by more than threshold (CPU > 100m, Memory > 100MB)
- **THEN** agent pushes resource update

### Requirement: Grace Period for New Nodes

The system SHALL provide grace period for newly registered nodes.

#### Scenario: New node grace period

- **WHEN** node is newly registered
- **THEN** system allows 60 seconds grace period before requiring heartbeat
- **AND** node remains in READY status during grace period