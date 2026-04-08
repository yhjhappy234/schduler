# Node Management Specification

## ADDED Requirements

### Requirement: Node Registration

The system SHALL allow registration of compute nodes with resource capacity and metadata.

#### Scenario: Register new node

- **WHEN** admin registers a node with zone-id, type VM, CPU 10000m, Memory 65536MB
- **THEN** system creates a node record with status READY
- **AND** system initializes allocated resources to zero

#### Scenario: Node with GPU capacity

- **WHEN** admin registers a node with GPU capacity 4
- **THEN** system records GPU capacity
- **AND** GPU becomes available for scheduling

### Requirement: Node Status Management

The system SHALL track and manage node operational status.

#### Scenario: Node status transitions

- **WHEN** node is registered
- **THEN** status is READY
- **WHEN** admin triggers drain
- **THEN** status becomes DRAINING
- **WHEN** drain completes
- **THEN** status becomes MAINTENANCE

#### Scenario: Node unreachable detection

- **WHEN** node heartbeat timeout exceeds 90 seconds
- **THEN** system changes node status to UNREACHABLE
- **AND** system triggers binding migration process

### Requirement: Node Resource Tracking

The system SHALL track node resource allocation in real-time.

#### Scenario: Resource allocation update

- **WHEN** binding is created on node
- **THEN** node allocated resources increase by binding resources
- **AND** node available resources decrease accordingly

#### Scenario: Resource release

- **WHEN** binding is released from node
- **THEN** node allocated resources decrease by binding resources
- **AND** node available resources increase accordingly

### Requirement: Node Labels and Taints

The system SHALL support node labels for scheduling and taints for node restrictions.

#### Scenario: Node labels

- **WHEN** node is registered with labels {"zone": "a", "gpu": "true"}
- **THEN** scheduler can match workloads with node selector

#### Scenario: Node taints

- **WHEN** node has taint {"key": "dedicated", "effect": "NoSchedule"}
- **THEN** workloads without matching toleration cannot be scheduled on this node

### Requirement: Node Cost Information

The system SHALL track node cost for scheduling optimization.

#### Scenario: Cost-based scheduling

- **WHEN** multiple nodes satisfy resource requirements
- **THEN** scheduler considers cost per CPU in scoring
- **AND** lower cost nodes receive higher scores (when cost weight > 0)