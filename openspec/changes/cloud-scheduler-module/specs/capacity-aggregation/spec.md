# Capacity Aggregation Specification

## ADDED Requirements

### Requirement: Real-time Zone Capacity Aggregation

The system SHALL aggregate zone capacity from node status and binding events in real-time using Kafka Streams.

#### Scenario: Aggregate from node status

- **WHEN** node status update is received in node-status topic
- **THEN** Kafka Streams aggregator updates zone capacity
- **AND** zone capacity includes this node's contribution

#### Scenario: Aggregate from binding events

- **WHEN** binding created event is received in binding-events topic
- **THEN** zone allocated resources increase
- **AND** zone available resources decrease

#### Scenario: Aggregate from binding release

- **WHEN** binding released event is received in binding-events topic
- **THEN** zone allocated resources decrease
- **AND** zone available resources increase

### Requirement: Aggregation Latency

The system SHALL produce zone capacity updates within 150ms of input event.

#### Scenario: End-to-end latency

- **WHEN** node status or binding event is published
- **THEN** zone-capacity topic receives updated aggregation within 150ms

#### Scenario: Multiple events aggregation

- **WHEN** multiple events arrive in quick succession
- **THEN** aggregator processes all events
- **AND** final zone capacity reflects all changes

### Requirement: Zone Capacity Output

The system SHALL output zone capacity to zone-capacity topic for consumption by API Gateway.

#### Scenario: Zone capacity message format

- **WHEN** zone capacity is updated
- **THEN** message includes zoneId, availableCpu, availableMem, totalCpu, totalMem, utilization, nodeCount, status, timestamp

#### Scenario: Zone status calculation

- **WHEN** zone utilization is calculated
- **THEN** status is set based on available ratio: READY if >20%, PRESSURE if 5-20%, CRITICAL if <5%

### Requirement: Aggregation Persistence

The system SHALL persist aggregation state to MySQL for recovery.

#### Scenario: Periodic persistence

- **WHEN** 30 seconds have passed since last persistence
- **THEN** aggregator writes all zone capacities to MySQL

#### Scenario: Startup recovery

- **WHEN** aggregator starts up
- **THEN** aggregator loads zone capacity from MySQL as initial state
- **AND** aggregator continues processing from last committed offset

### Requirement: Aggregation Fault Tolerance

The system SHALL handle aggregator failures gracefully.

#### Scenario: Aggregator restart

- **WHEN** aggregator restarts after failure
- **THEN** aggregator restores state from Kafka changelog topic
- **AND** aggregator replays events from last committed offset

#### Scenario: MySQL fallback

- **WHEN** Kafka Streams state is not available
- **THEN** aggregator loads initial state from MySQL
- **AND** aggregation continues normally

### Requirement: Node Addition and Removal

The system SHALL handle node lifecycle events in aggregation.

#### Scenario: Node added to zone

- **WHEN** new node is registered in zone
- **THEN** zone total capacity increases by node capacity
- **AND** zone node count increases

#### Scenario: Node removed from zone

- **WHEN** node is removed from zone
- **THEN** zone total capacity decreases by node capacity
- **AND** zone allocated capacity decreases by node allocated
- **AND** zone node count decreases