# Workload API

## Overview

The Workload API provides endpoints for managing workloads (VMs and Pods) in the Cloud Scheduler Platform.

## Base URL

```
/api/v1/workloads
```

## Authentication

All endpoints require authentication via JWT token in the Authorization header:

```
Authorization: Bearer <token>
```

## Endpoints

### Create Workload

Create a new workload for scheduling.

**Request**

```http
POST /api/v1/workloads
Content-Type: application/json

{
  "id": "vm-001",
  "type": "VM",
  "requestCpu": 4000,
  "requestMem": 8589934592,
  "requestGpu": 0,
  "priority": 100,
  "preemptible": false,
  "constraints": {
    "zoneId": "zone-east-1",
    "labels": {
      "environment": "production",
      "team": "backend"
    },
    "nodeAffinity": ["node-001", "node-002"],
    "nodeAntiAffinity": ["node-003"]
  }
}
```

**Request Body Fields**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| id | string | No | Custom workload ID (auto-generated if omitted) |
| type | string | Yes | Workload type: `VM` or `POD` |
| requestCpu | integer | Yes | CPU request in millicores (e.g., 1000 = 1 core) |
| requestMem | integer | Yes | Memory request in bytes |
| requestGpu | integer | No | GPU request (default: 0) |
| limitCpu | integer | No | CPU limit for oversubscription |
| limitMem | integer | No | Memory limit for oversubscription |
| priority | integer | No | Scheduling priority (default: 100, higher = more important) |
| preemptible | boolean | No | Can be preempted (default: false for VM, true for POD) |
| constraints | object | No | Scheduling constraints |

**Constraints Object**

| Field | Type | Description |
|-------|------|-------------|
| zoneId | string | Target zone constraint |
| labels | object | Workload labels for matching |
| nodeAffinity | string[] | Preferred nodes |
| nodeAntiAffinity | string[] | Nodes to avoid |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "vm-001",
    "type": "VM",
    "status": "PENDING",
    "requestCpu": 4000,
    "requestMem": 8589934592,
    "requestGpu": 0,
    "limitCpu": null,
    "limitMem": null,
    "priority": 100,
    "preemptible": false,
    "constraints": {
      "zoneId": "zone-east-1",
      "labels": {
        "environment": "production",
        "team": "backend"
      }
    },
    "scheduledAt": null,
    "createdAt": "2024-04-07T10:30:00Z",
    "updatedAt": "2024-04-07T10:30:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400001 | Invalid request body |
| 400 | 400002 | Invalid CPU value |
| 400 | 400003 | Invalid memory value |
| 409 | 409001 | Workload ID already exists |

---

### Get Workload

Retrieve a workload by ID.

**Request**

```http
GET /api/v1/workloads/{workloadId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| workloadId | string | Workload ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "vm-001",
    "type": "VM",
    "status": "SCHEDULED",
    "requestCpu": 4000,
    "requestMem": 8589934592,
    "requestGpu": 0,
    "limitCpu": null,
    "limitMem": null,
    "priority": 100,
    "preemptible": false,
    "constraints": {
      "zoneId": "zone-east-1"
    },
    "scheduledAt": "2024-04-07T10:31:00Z",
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
| 404 | 404001 | Workload not found |

---

### List Workloads

List workloads with optional filtering and pagination.

**Request**

```http
GET /api/v1/workloads?status=PENDING&type=VM&page=0&size=20
```

**Query Parameters**

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| status | string | - | Filter by status |
| type | string | - | Filter by type (VM, POD) |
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
        "id": "vm-001",
        "type": "VM",
        "status": "PENDING",
        "requestCpu": 4000,
        "requestMem": 8589934592,
        "priority": 100,
        "createdAt": "2024-04-07T10:30:00Z"
      }
    ],
    "totalElements": 15,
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

### Cancel Workload

Cancel a pending workload.

**Request**

```http
POST /api/v1/workloads/{workloadId}/cancel
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| workloadId | string | Workload ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "vm-001",
    "status": "FAILED",
    "updatedAt": "2024-04-07T10:35:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400010 | Cannot cancel workload in current status |
| 404 | 404001 | Workload not found |

---

### Delete Workload

Delete a workload. Only workloads in terminal states (COMPLETED, FAILED) can be deleted.

**Request**

```http
DELETE /api/v1/workloads/{workloadId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| workloadId | string | Workload ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": null,
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

**Error Responses**

| Status Code | Code | Description |
|-------------|------|-------------|
| 400 | 400011 | Cannot delete workload in current status |
| 404 | 404001 | Workload not found |

---

## Workload States

### State Machine

```
                 +-------+
                 |CREATE|
                 +---+---+
                     |
                     v
                +---------+
          +---->| PENDING |<----+
          |     +----+----+      |
          |          |          |
          |          v          |
          |     +---------+      |
          |     |SCHEDULED|      |
          |     +----+----+      |
          |          |          |
          |          v          |
          |     +---------+      |
          |     | RUNNING |      |
          |     +----+----+      |
          |          |          |
          |    +-----+-----+     |
          |    v           v     |
          | +------+   +--------+|
          | |FAILED|   |COMPLETED||
          | +------+   +--------+|
          +----------------------+
```

### State Transitions

| Current State | Event | Next State |
|---------------|-------|------------|
| - | Create | PENDING |
| PENDING | Schedule | SCHEDULED |
| PENDING | Cancel | FAILED |
| SCHEDULED | Confirm | RUNNING |
| SCHEDULED | Fail | FAILED |
| RUNNING | Complete | COMPLETED |
| RUNNING | Fail | FAILED |

---

## Examples

### Create a GPU Workload

```bash
curl -X POST https://scheduler.example.com/api/v1/workloads \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "VM",
    "requestCpu": 8000,
    "requestMem": 34359738368,
    "requestGpu": 2,
    "priority": 200,
    "constraints": {
      "labels": {"gpu": "required", "gpu-type": "nvidia-a100"}
    }
  }'
```

### Create a Stateless Pod

```bash
curl -X POST https://scheduler.example.com/api/v1/workloads \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "POD",
    "requestCpu": 500,
    "requestMem": 536870912,
    "priority": 50,
    "preemptible": true,
    "constraints": {
      "zoneId": "zone-west-1"
    }
  }'
```

### List Pending Workloads

```bash
curl -X GET "https://scheduler.example.com/api/v1/workloads?status=PENDING&page=0&size=50" \
  -H "Authorization: Bearer $TOKEN"
```

### Cancel a Workload

```bash
curl -X POST https://scheduler.example.com/api/v1/workloads/vm-001/cancel \
  -H "Authorization: Bearer $TOKEN"
```

---

## Rate Limits

| Endpoint | Rate Limit |
|----------|------------|
| POST /workloads | 100 requests/minute |
| GET /workloads | 1000 requests/minute |
| GET /workloads/{id} | 1000 requests/minute |
| POST /workloads/{id}/cancel | 100 requests/minute |
| DELETE /workloads/{id} | 100 requests/minute |

---

## Error Codes

| Code | HTTP Status | Description |
|------|-------------|-------------|
| 400001 | 400 | Invalid request body |
| 400002 | 400 | Invalid CPU value |
| 400003 | 400 | Invalid memory value |
| 400004 | 400 | Invalid GPU value |
| 400005 | 400 | Invalid priority value |
| 400010 | 400 | Cannot cancel workload in current status |
| 400011 | 400 | Cannot delete workload in current status |
| 404001 | 404 | Workload not found |
| 409001 | 409 | Workload ID already exists |
| 429001 | 429 | Rate limit exceeded |
| 500001 | 500 | Internal server error |