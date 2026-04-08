# Scheduling API

## Overview

The Scheduling API provides endpoints for managing bindings between workloads and nodes, as well as triggering manual scheduling operations.

## Base URL

```
/api/v1
```

## Authentication

All endpoints require authentication via JWT token in the Authorization header:

```
Authorization: Bearer <token>
```

## Endpoints

### List Bindings

List all bindings with optional filtering.

**Request**

```http
GET /api/v1/bindings?workloadId=vm-001&status=PENDING&page=0&size=20
```

**Query Parameters**

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| workloadId | string | - | Filter by workload ID |
| nodeId | string | - | Filter by node ID |
| zoneId | string | - | Filter by zone ID |
| status | string | - | Filter by status |
| page | integer | 0 | Page number (0-indexed) |
| size | integer | 20 | Page size (max: 100) |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "content": [
      {
        "id": "binding-001",
        "workloadId": "vm-001",
        "workloadType": "VM",
        "nodeId": "node-001",
        "zoneId": "zone-east-1",
        "status": "PENDING",
        "requestCpu": 4000,
        "requestMem": 8589934592,
        "requestGpu": 0,
        "priority": 100,
        "preemptible": false,
        "confirmedAt": null,
        "completedAt": null,
        "createdAt": "2024-04-07T10:30:00Z",
        "updatedAt": "2024-04-07T10:30:00Z"
      }
    ],
    "totalElements": 1,
    "totalPages": 1,
    "number": 0,
    "size": 20,
    "first": true,
    "last": true
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

### Get Binding

Retrieve a specific binding by ID.

**Request**

```http
GET /api/v1/bindings/{bindingId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| bindingId | string | Binding ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "binding-001",
    "workloadId": "vm-001",
    "workloadType": "VM",
    "nodeId": "node-001",
    "zoneId": "zone-east-1",
    "status": "CONFIRMED",
    "requestCpu": 4000,
    "requestMem": 8589934592,
    "requestGpu": 0,
    "limitCpu": null,
    "limitMem": null,
    "priority": 100,
    "preemptible": false,
    "confirmedAt": "2024-04-07T10:31:00Z",
    "completedAt": null,
    "createdAt": "2024-04-07T10:30:00Z",
    "updatedAt": "2024-04-07T10:31:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 404 | 404002 | Binding not found |

---

### Confirm Binding

Confirm a pending binding. This indicates the workload has started running on the node.

**Request**

```http
POST /api/v1/bindings/{bindingId}/confirm
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| bindingId | string | Binding ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "binding-001",
    "workloadId": "vm-001",
    "nodeId": "node-001",
    "status": "CONFIRMED",
    "confirmedAt": "2024-04-07T10:31:00Z",
    "updatedAt": "2024-04-07T10:31:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400020 | Cannot confirm binding in current status |
| 404 | 404002 | Binding not found |

---

### Complete Binding

Mark a binding as completed. This indicates the workload has finished running.

**Request**

```http
POST /api/v1/bindings/{bindingId}/complete
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| bindingId | string | Binding ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "binding-001",
    "workloadId": "vm-001",
    "nodeId": "node-001",
    "status": "COMPLETED",
    "completedAt": "2024-04-07T12:00:00Z",
    "updatedAt": "2024-04-07T12:00:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400021 | Cannot complete binding in current status |
| 404 | 404002 | Binding not found |

---

### Trigger Manual Scheduling

Trigger a manual scheduling run for pending workloads.

**Request**

```http
POST /api/v1/scheduling/trigger
Content-Type: application/json

{
  "zoneId": "zone-east-1",
  "workloadType": "VM",
  "batchSize": 100
}
```

**Request Body Fields**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| zoneId | string | No | Target zone (all zones if omitted) |
| workloadType | string | No | Filter by type (VM, POD) |
| batchSize | integer | No | Max workloads to schedule (default: 100) |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "scheduled": 25,
    "failed": 5,
    "pending": 70,
    "details": [
      {
        "workloadId": "vm-001",
        "nodeId": "node-001",
        "status": "SCHEDULED"
      },
      {
        "workloadId": "vm-002",
        "nodeId": null,
        "status": "FAILED",
        "reason": "No available resources"
      }
    ]
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400030 | Invalid scheduling request |

---

### Get Scheduling Metrics

Get current scheduling metrics and statistics.

**Request**

```http
GET /api/v1/scheduling/metrics
```

**Query Parameters**

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| zoneId | string | - | Filter by zone |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "pendingWorkloads": 150,
    "scheduledToday": 450,
    "failedToday": 12,
    "avgScheduleTimeMs": 1250,
    "byType": {
      "VM": {
        "pending": 30,
        "scheduled": 100,
        "failed": 3
      },
      "POD": {
        "pending": 120,
        "scheduled": 350,
        "failed": 9
      }
    },
    "byZone": {
      "zone-east-1": {
        "pending": 75,
        "scheduled": 200,
        "failed": 5
      },
      "zone-west-1": {
        "pending": 75,
        "scheduled": 250,
        "failed": 7
      }
    }
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

## Binding States

### State Machine

```
+--------+     +-----------+     +-----------+
|PENDING +---->| CONFIRMED +---->| COMPLETED |
+---+----+     +-----------+     +-----------+
    |                |
    |                |
    v                v
+--------+     +--------+
| FAILED |     | FAILED |
+--------+     +--------+
```

### State Transitions

| Current State | Event | Next State |
|---------------|-------|------------|
| PENDING | Confirm | CONFIRMED |
| PENDING | Fail | FAILED |
| CONFIRMED | Complete | COMPLETED |
| CONFIRMED | Fail | FAILED |

---

## Scheduling Algorithm

### Overview

The scheduler uses a weighted scoring algorithm to select the best node for each workload:

1. **Filter**: Remove nodes that don't meet requirements
2. **Score**: Score remaining nodes based on weighted factors
3. **Select**: Choose the node with the highest score

### Filtering Criteria

Nodes are filtered based on:

1. **Resource Availability**: Node must have sufficient CPU, memory, and GPU
2. **Status**: Node must be in READY status
3. **Zone Constraint**: If workload specifies zone, node must be in that zone
4. **Affinity**: If workload specifies node affinity, node must be in the list
5. **Anti-Affinity**: If workload specifies anti-affinity, node must not be in the list
6. **Taints/Tolerations**: Workload must tolerate node taints

### Scoring Factors

| Factor | Weight | Description |
|--------|--------|-------------|
| CPU Fit | 0.30 | How well CPU matches request vs capacity |
| Memory Fit | 0.30 | How well memory matches request vs capacity |
| Cost | 0.20 | Lower cost nodes score higher |
| Affinity | 0.10 | Bonus for matching affinity preferences |
| Anti-Affinity | 0.10 | Bonus for spreading workloads |

### Scoring Formula

```
score = (cpuFit * cpuWeight) 
       + (memFit * memWeight) 
       + (costFit * costWeight) 
       + (affinityScore * affinityWeight) 
       + (antiAffinityScore * antiAffinityWeight)
```

Where:
- `cpuFit = 1 - (requestedCpu / nodeCpuCapacity)`
- `memFit = 1 - (requestedMem / nodeMemCapacity)`
- `costFit = 1 - (nodeCost / maxNodeCost)`
- `affinityScore = 1 if node in affinity list, else 0`
- `antiAffinityScore = based on workload spread on node`

---

## Preemption

When high-priority workloads cannot be scheduled due to resource constraints, the scheduler may preempt lower-priority workloads:

### Preemption Rules

1. Only preemptible workloads can be preempted
2. Lower priority workloads are preempted first
3. Minimum number of workloads are preempted
4. Preemption respects PDB (Pod Disruption Budget) for PODs

### Preemption Process

1. Identify candidate nodes with preemptible workloads
2. Calculate preemption score
3. Select workloads to preempt
4. Evict selected workloads
5. Schedule high-priority workload

---

## Examples

### List Bindings for a Workload

```bash
curl -X GET "https://scheduler.example.com/api/v1/bindings?workloadId=vm-001" \
  -H "Authorization: Bearer $TOKEN"
```

### Confirm a Binding

```bash
curl -X POST https://scheduler.example.com/api/v1/bindings/binding-001/confirm \
  -H "Authorization: Bearer $TOKEN"
```

### Complete a Binding

```bash
curl -X POST https://scheduler.example.com/api/v1/bindings/binding-001/complete \
  -H "Authorization: Bearer $TOKEN"
```

### Trigger Manual Scheduling

```bash
curl -X POST https://scheduler.example.com/api/v1/scheduling/trigger \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "zoneId": "zone-east-1",
    "batchSize": 50
  }'
```

---

## Rate Limits

| Endpoint | Rate Limit |
|----------|------------|
| GET /bindings | 1000 requests/minute |
| GET /bindings/{id} | 1000 requests/minute |
| POST /bindings/{id}/confirm | 100 requests/minute |
| POST /bindings/{id}/complete | 100 requests/minute |
| POST /scheduling/trigger | 10 requests/minute |
| GET /scheduling/metrics | 100 requests/minute |

---

## Error Codes

| Code | HTTP Status | Description |
|------|-------------|-------------|
| 400020 | 400 | Cannot confirm binding in current status |
| 400021 | 400 | Cannot complete binding in current status |
| 400030 | 400 | Invalid scheduling request |
| 400031 | 400 | Invalid zone ID |
| 404002 | 404 | Binding not found |
| 429002 | 429 | Rate limit exceeded |
| 500002 | 500 | Scheduling service error |