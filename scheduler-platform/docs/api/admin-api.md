# Admin API

## Overview

The Admin API provides endpoints for system administration, configuration management, and operational tasks.

## Base URL

```
/api/v1/admin
```

## Authentication

All endpoints require admin authentication via JWT token with admin role:

```
Authorization: Bearer <admin-token>
```

## Endpoints

### Scoring Weights

#### List Scoring Weights

Retrieve all scoring weight configurations.

**Request**

```http
GET /api/v1/admin/scoring-weights
```

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": "weights-001",
      "name": "default",
      "cpuWeight": 0.30,
      "memWeight": 0.30,
      "costWeight": 0.20,
      "affinityWeight": 0.10,
      "antiAffinityWeight": 0.10,
      "workloadType": null,
      "isActive": true,
      "createdAt": "2024-04-01T00:00:00Z",
      "updatedAt": "2024-04-01T00:00:00Z"
    },
    {
      "id": "weights-002",
      "name": "cost-first",
      "cpuWeight": 0.20,
      "memWeight": 0.20,
      "costWeight": 0.40,
      "affinityWeight": 0.10,
      "antiAffinityWeight": 0.10,
      "workloadType": null,
      "isActive": false,
      "createdAt": "2024-04-01T00:00:00Z",
      "updatedAt": "2024-04-01T00:00:00Z"
    },
    {
      "id": "weights-003",
      "name": "vm-specific",
      "cpuWeight": 0.35,
      "memWeight": 0.35,
      "costWeight": 0.15,
      "affinityWeight": 0.10,
      "antiAffinityWeight": 0.05,
      "workloadType": "VM",
      "isActive": false,
      "createdAt": "2024-04-01T00:00:00Z",
      "updatedAt": "2024-04-01T00:00:00Z"
    }
  ],
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Get Scoring Weights

Retrieve a specific scoring weight configuration by ID.

**Request**

```http
GET /api/v1/admin/scoring-weights/{weightsId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| weightsId | string | Scoring weights ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "weights-001",
    "name": "default",
    "cpuWeight": 0.30,
    "memWeight": 0.30,
    "costWeight": 0.20,
    "affinityWeight": 0.10,
    "antiAffinityWeight": 0.10,
    "workloadType": null,
    "isActive": true,
    "createdAt": "2024-04-01T00:00:00Z",
    "updatedAt": "2024-04-01T00:00:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Create Scoring Weights

Create a new scoring weight configuration.

**Request**

```http
POST /api/v1/admin/scoring-weights
Content-Type: application/json

{
  "name": "balanced",
  "cpuWeight": 0.25,
  "memWeight": 0.25,
  "costWeight": 0.25,
  "affinityWeight": 0.125,
  "antiAffinityWeight": 0.125,
  "workloadType": null,
  "isActive": false
}
```

**Request Body Fields**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| name | string | Yes | Configuration name (unique) |
| cpuWeight | decimal | Yes | CPU weight (0.00-1.00) |
| memWeight | decimal | Yes | Memory weight (0.00-1.00) |
| costWeight | decimal | Yes | Cost weight (0.00-1.00) |
| affinityWeight | decimal | Yes | Affinity weight (0.00-1.00) |
| antiAffinityWeight | decimal | Yes | Anti-affinity weight (0.00-1.00) |
| workloadType | string | No | Workload type (VM, POD, or null for all) |
| isActive | boolean | No | Set as active configuration (default: false) |

**Note**: All weights must sum to 1.00.

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "weights-004",
    "name": "balanced",
    "cpuWeight": 0.25,
    "memWeight": 0.25,
    "costWeight": 0.25,
    "affinityWeight": 0.125,
    "antiAffinityWeight": 0.125,
    "workloadType": null,
    "isActive": false,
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
| 400 | 400100 | Invalid weight values |
| 400 | 400101 | Weights must sum to 1.0 |
| 409 | 409002 | Scoring weights name already exists |

---

#### Update Scoring Weights

Update an existing scoring weight configuration.

**Request**

```http
PUT /api/v1/admin/scoring-weights/{weightsId}
Content-Type: application/json

{
  "cpuWeight": 0.35,
  "memWeight": 0.35,
  "costWeight": 0.15,
  "affinityWeight": 0.10,
  "antiAffinityWeight": 0.05
}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| weightsId | string | Scoring weights ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "weights-001",
    "name": "default",
    "cpuWeight": 0.35,
    "memWeight": 0.35,
    "costWeight": 0.15,
    "affinityWeight": 0.10,
    "antiAffinityWeight": 0.05,
    "workloadType": null,
    "isActive": true,
    "updatedAt": "2024-04-07T10:35:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Activate Scoring Weights

Activate a scoring weight configuration as the current active policy.

**Request**

```http
POST /api/v1/admin/scoring-weights/{weightsId}/activate
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| weightsId | string | Scoring weights ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "weights-002",
    "name": "cost-first",
    "isActive": true,
    "updatedAt": "2024-04-07T10:40:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Delete Scoring Weights

Delete a scoring weight configuration. Cannot delete the active configuration.

**Request**

```http
DELETE /api/v1/admin/scoring-weights/{weightsId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| weightsId | string | Scoring weights ID |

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
| 400 | 400102 | Cannot delete active scoring weights |
| 404 | 404003 | Scoring weights not found |

---

### Scale Policies

#### List Scale Policies

Retrieve all auto-scaling policies.

**Request**

```http
GET /api/v1/admin/scale-policies
```

**Query Parameters**

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| zoneId | string | - | Filter by zone ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": "policy-001",
      "zoneId": "zone-east-1",
      "enabled": true,
      "criticalScaleCount": 3,
      "pressureScaleCount": 1,
      "pressureThresholdMinutes": 10,
      "maxNodes": 100,
      "nodeSpecCpu": 16000,
      "nodeSpecMem": 68719476736,
      "nodeSpecGpu": 0,
      "cooldownMinutes": 5,
      "createdAt": "2024-04-01T00:00:00Z",
      "updatedAt": "2024-04-01T00:00:00Z"
    }
  ],
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Get Scale Policy

Retrieve a specific scale policy.

**Request**

```http
GET /api/v1/admin/scale-policies/{policyId}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| policyId | string | Scale policy ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "policy-001",
    "zoneId": "zone-east-1",
    "enabled": true,
    "criticalScaleCount": 3,
    "pressureScaleCount": 1,
    "pressureThresholdMinutes": 10,
    "maxNodes": 100,
    "nodeSpecCpu": 16000,
    "nodeSpecMem": 68719476736,
    "nodeSpecGpu": 0,
    "cooldownMinutes": 5,
    "createdAt": "2024-04-01T00:00:00Z",
    "updatedAt": "2024-04-01T00:00:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Create Scale Policy

Create a new auto-scaling policy for a zone.

**Request**

```http
POST /api/v1/admin/scale-policies
Content-Type: application/json

{
  "zoneId": "zone-west-1",
  "enabled": true,
  "criticalScaleCount": 5,
  "pressureScaleCount": 2,
  "pressureThresholdMinutes": 15,
  "maxNodes": 50,
  "nodeSpecCpu": 32000,
  "nodeSpecMem": 137438953472,
  "nodeSpecGpu": 0,
  "cooldownMinutes": 10
}
```

**Request Body Fields**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| zoneId | string | Yes | Zone ID (unique) |
| enabled | boolean | No | Enable policy (default: true) |
| criticalScaleCount | integer | Yes | Nodes to add on critical pressure |
| pressureScaleCount | integer | Yes | Nodes to add on normal pressure |
| pressureThresholdMinutes | integer | Yes | Duration threshold for pressure |
| maxNodes | integer | Yes | Maximum nodes in zone |
| nodeSpecCpu | integer | Yes | CPU spec for new nodes (millicores) |
| nodeSpecMem | integer | Yes | Memory spec for new nodes (bytes) |
| nodeSpecGpu | integer | No | GPU spec for new nodes (default: 0) |
| cooldownMinutes | integer | Yes | Cooldown between scale events |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "policy-002",
    "zoneId": "zone-west-1",
    "enabled": true,
    "criticalScaleCount": 5,
    "pressureScaleCount": 2,
    "pressureThresholdMinutes": 15,
    "maxNodes": 50,
    "nodeSpecCpu": 32000,
    "nodeSpecMem": 137438953472,
    "nodeSpecGpu": 0,
    "cooldownMinutes": 10,
    "createdAt": "2024-04-07T10:30:00Z",
    "updatedAt": "2024-04-07T10:30:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Update Scale Policy

Update an existing scale policy.

**Request**

```http
PUT /api/v1/admin/scale-policies/{policyId}
Content-Type: application/json

{
  "criticalScaleCount": 4,
  "pressureScaleCount": 2,
  "maxNodes": 75,
  "cooldownMinutes": 8
}
```

**Path Parameters**

| Parameter | Type | Description |
|-----------|------|-------------|
| policyId | string | Scale policy ID |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "policy-001",
    "zoneId": "zone-east-1",
    "enabled": true,
    "criticalScaleCount": 4,
    "pressureScaleCount": 2,
    "pressureThresholdMinutes": 10,
    "maxNodes": 75,
    "nodeSpecCpu": 16000,
    "nodeSpecMem": 68719476736,
    "nodeSpecGpu": 0,
    "cooldownMinutes": 8,
    "updatedAt": "2024-04-07T10:35:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Enable/Disable Scale Policy

Enable or disable a scale policy.

**Request**

```http
POST /api/v1/admin/scale-policies/{policyId}/toggle
Content-Type: application/json

{
  "enabled": false
}
```

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": "policy-001",
    "zoneId": "zone-east-1",
    "enabled": false,
    "updatedAt": "2024-04-07T10:40:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

### System Operations

#### Get System Health

Get the health status of all system components.

**Request**

```http
GET /api/v1/admin/health
```

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "status": "UP",
    "components": {
      "database": {
        "status": "UP",
        "details": {
          "connections": 15,
          "maxConnections": 50,
          "latencyMs": 2
        }
      },
      "kafka": {
        "status": "UP",
        "details": {
          "brokers": 3,
          "topics": 12
        }
      },
      "redis": {
        "status": "UP",
        "details": {
          "memory": "256MB",
          "hitRate": 0.95
        }
      },
      "workloadService": {
        "status": "UP",
        "details": {
          "instances": 2
        }
      },
      "nodeService": {
        "status": "UP",
        "details": {
          "instances": 2
        }
      },
      "schedulingService": {
        "status": "UP",
        "details": {
          "instances": 3,
          "pendingWorkloads": 45
        }
      }
    }
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Get System Metrics

Get system-wide metrics.

**Request**

```http
GET /api/v1/admin/metrics
```

**Query Parameters**

| Parameter | Type | Default | Description |
|-----------|------|---------|-------------|
| period | string | 1h | Time period (1h, 6h, 24h, 7d) |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "period": "1h",
    "workloads": {
      "total": 1250,
      "byStatus": {
        "PENDING": 45,
        "SCHEDULED": 12,
        "RUNNING": 1150,
        "COMPLETED": 3800,
        "FAILED": 43
      },
      "byType": {
        "VM": 320,
        "POD": 930
      }
    },
    "nodes": {
      "total": 25,
      "byStatus": {
        "READY": 22,
        "DRAINING": 2,
        "MAINTENANCE": 1,
        "OFFLINE": 0
      },
      "avgUtilization": 0.72
    },
    "zones": {
      "total": 3,
      "utilization": {
        "zone-east-1": 0.78,
        "zone-west-1": 0.65,
        "zone-central-1": 0.71
      }
    },
    "scheduling": {
      "throughput": 45.2,
      "avgLatencyMs": 125,
      "successRate": 0.98
    }
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

#### Clear Caches

Clear system caches.

**Request**

```http
POST /api/v1/admin/caches/clear
Content-Type: application/json

{
  "cacheNames": ["nodes", "zones", "scoring-weights"]
}
```

**Request Body Fields**

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| cacheNames | string[] | No | Specific caches to clear (all if omitted) |

**Response**

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "clearedCaches": ["nodes", "zones", "scoring-weights"],
    "clearedAt": "2024-04-07T10:45:00Z"
  },
  "traceId": "abc123",
  "timestamp": 1712505600000
}
```

---

## Examples

### Update Default Scoring Weights

```bash
curl -X PUT https://admin.scheduler.example.com/api/v1/admin/scoring-weights/weights-001 \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "cpuWeight": 0.35,
    "memWeight": 0.35,
    "costWeight": 0.15,
    "affinityWeight": 0.10,
    "antiAffinityWeight": 0.05
  }'
```

### Configure Scale Policy

```bash
curl -X POST https://admin.scheduler.example.com/api/v1/admin/scale-policies \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "zoneId": "zone-east-1",
    "enabled": true,
    "criticalScaleCount": 5,
    "pressureScaleCount": 2,
    "pressureThresholdMinutes": 10,
    "maxNodes": 200,
    "nodeSpecCpu": 32000,
    "nodeSpecMem": 137438953472,
    "cooldownMinutes": 5
  }'
```

### Check System Health

```bash
curl -X GET https://admin.scheduler.example.com/api/v1/admin/health \
  -H "Authorization: Bearer $ADMIN_TOKEN"
```

### Clear All Caches

```bash
curl -X POST https://admin.scheduler.example.com/api/v1/admin/caches/clear \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{}'
```

---

## Rate Limits

| Endpoint | Rate Limit |
|----------|------------|
| GET /scoring-weights | 100 requests/minute |
| POST /scoring-weights | 10 requests/minute |
| PUT /scoring-weights/{id} | 10 requests/minute |
| DELETE /scoring-weights/{id} | 10 requests/minute |
| GET /scale-policies | 100 requests/minute |
| POST /scale-policies | 10 requests/minute |
| PUT /scale-policies/{id} | 10 requests/minute |
| GET /health | 60 requests/minute |
| GET /metrics | 60 requests/minute |
| POST /caches/clear | 10 requests/minute |

---

## Error Codes

| Code | HTTP Status | Description |
|------|-------------|-------------|
| 400100 | 400 | Invalid weight values |
| 400101 | 400 | Weights must sum to 1.0 |
| 400102 | 400 | Cannot delete active scoring weights |
| 400110 | 400 | Invalid scale policy values |
| 400111 | 400 | Invalid zone ID |
| 403001 | 403 | Admin access required |
| 404003 | 404 | Scoring weights not found |
| 404004 | 404 | Scale policy not found |
| 409002 | 409 | Scoring weights name already exists |
| 409003 | 409 | Scale policy already exists for zone |
| 500003 | 500 | Admin service error |