-- V1__create_initial_tables.sql
-- Initial database schema for Cloud Scheduler

-- Nodes table
CREATE TABLE nodes (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    zone_id VARCHAR(32) NOT NULL,
    type VARCHAR(16) NOT NULL,
    status VARCHAR(16) NOT NULL DEFAULT 'READY',

    capacity_cpu BIGINT NOT NULL,
    capacity_mem BIGINT NOT NULL,
    capacity_gpu BIGINT NOT NULL DEFAULT 0,

    allocated_cpu BIGINT NOT NULL DEFAULT 0,
    allocated_mem BIGINT NOT NULL DEFAULT 0,
    allocated_gpu BIGINT NOT NULL DEFAULT 0,

    oversell_budget_cpu BIGINT NOT NULL DEFAULT 0,
    oversell_budget_mem BIGINT NOT NULL DEFAULT 0,
    oversold_cpu BIGINT NOT NULL DEFAULT 0,
    oversold_mem BIGINT NOT NULL DEFAULT 0,

    cost_per_cpu DECIMAL(10, 4),
    labels JSON,
    taints JSON,
    last_heartbeat DATETIME NOT NULL,

    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT,

    INDEX idx_zone_id (zone_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Workloads table
CREATE TABLE workloads (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    type VARCHAR(8) NOT NULL,
    status VARCHAR(16) NOT NULL DEFAULT 'PENDING',

    request_cpu BIGINT NOT NULL,
    request_mem BIGINT NOT NULL,
    request_gpu BIGINT NOT NULL DEFAULT 0,

    limit_cpu BIGINT,
    limit_mem BIGINT,

    priority INT NOT NULL DEFAULT 100,
    preemptible BOOLEAN NOT NULL DEFAULT FALSE,
    constraints JSON,

    scheduled_at DATETIME,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT,

    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Bindings table
CREATE TABLE bindings (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    workload_id VARCHAR(36) NOT NULL,
    workload_type VARCHAR(8) NOT NULL,
    node_id VARCHAR(36) NOT NULL,
    zone_id VARCHAR(32) NOT NULL,
    status VARCHAR(16) NOT NULL DEFAULT 'PENDING',

    request_cpu BIGINT NOT NULL,
    request_mem BIGINT NOT NULL,
    request_gpu BIGINT NOT NULL DEFAULT 0,

    limit_cpu BIGINT,
    limit_mem BIGINT,

    priority INT NOT NULL,
    preemptible BOOLEAN NOT NULL DEFAULT FALSE,

    confirmed_at DATETIME,
    completed_at DATETIME,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT,

    INDEX idx_workload_id (workload_id),
    INDEX idx_node_id (node_id),
    INDEX idx_zone_id (zone_id),
    INDEX idx_status_created (status, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Zone capacity table
CREATE TABLE zone_capacity (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    zone_id VARCHAR(32) NOT NULL UNIQUE,
    status VARCHAR(16) NOT NULL DEFAULT 'READY',

    total_cpu BIGINT NOT NULL DEFAULT 0,
    total_mem BIGINT NOT NULL DEFAULT 0,
    total_gpu BIGINT NOT NULL DEFAULT 0,

    allocated_cpu BIGINT NOT NULL DEFAULT 0,
    allocated_mem BIGINT NOT NULL DEFAULT 0,
    allocated_gpu BIGINT NOT NULL DEFAULT 0,

    available_cpu BIGINT NOT NULL DEFAULT 0,
    available_mem BIGINT NOT NULL DEFAULT 0,
    available_gpu BIGINT NOT NULL DEFAULT 0,

    oversell_budget_cpu BIGINT NOT NULL DEFAULT 0,
    oversell_budget_mem BIGINT NOT NULL DEFAULT 0,
    oversold_cpu BIGINT NOT NULL DEFAULT 0,
    oversold_mem BIGINT NOT NULL DEFAULT 0,

    node_count INT NOT NULL DEFAULT 0,
    utilization DECIMAL(5, 4),
    avg_cost_per_cpu DECIMAL(10, 4),

    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Scoring weights table
CREATE TABLE scoring_weights (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    name VARCHAR(32) NOT NULL,

    cpu_weight DECIMAL(3, 2) NOT NULL,
    mem_weight DECIMAL(3, 2) NOT NULL,
    cost_weight DECIMAL(3, 2) NOT NULL,
    affinity_weight DECIMAL(3, 2) NOT NULL,
    anti_affinity_weight DECIMAL(3, 2) NOT NULL,

    workload_type VARCHAR(8),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Scale policies table
CREATE TABLE scale_policies (
    id VARCHAR(36) NOT NULL PRIMARY KEY,
    zone_id VARCHAR(32) NOT NULL UNIQUE,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,

    critical_scale_count INT NOT NULL DEFAULT 3,
    pressure_scale_count INT NOT NULL DEFAULT 1,
    pressure_threshold_minutes INT NOT NULL DEFAULT 10,
    max_nodes INT NOT NULL DEFAULT 100,

    node_spec_cpu BIGINT NOT NULL,
    node_spec_mem BIGINT NOT NULL,
    node_spec_gpu BIGINT NOT NULL DEFAULT 0,
    cooldown_minutes INT NOT NULL DEFAULT 5,

    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    version BIGINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert default scoring weights
INSERT INTO scoring_weights (id, name, cpu_weight, mem_weight, cost_weight, affinity_weight, anti_affinity_weight, workload_type, is_active, created_at, updated_at)
VALUES
    (UUID(), 'default', 0.30, 0.30, 0.20, 0.10, 0.10, NULL, TRUE, NOW(), NOW()),
    (UUID(), 'cost-first', 0.20, 0.20, 0.40, 0.10, 0.10, NULL, FALSE, NOW(), NOW()),
    (UUID(), 'packing-first', 0.40, 0.40, 0.10, 0.05, 0.05, NULL, FALSE, NOW(), NOW()),
    (UUID(), 'vm-specific', 0.35, 0.35, 0.15, 0.10, 0.05, 'VM', FALSE, NOW(), NOW()),
    (UUID(), 'pod-specific', 0.25, 0.25, 0.25, 0.15, 0.10, 'POD', FALSE, NOW(), NOW());