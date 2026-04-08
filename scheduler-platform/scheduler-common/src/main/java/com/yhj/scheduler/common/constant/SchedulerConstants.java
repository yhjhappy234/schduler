package com.yhj.scheduler.common.constant;

/**
 * 全局常量定义
 */
public final class SchedulerConstants {

    private SchedulerConstants() {}

    // ==================== 模块名称 ====================
    public static final String MODULE_WORKLOAD = "WL";
    public static final String MODULE_NODE = "ND";
    public static final String MODULE_ZONE = "ZN";
    public static final String MODULE_SCHEDULING = "SC";
    public static final String MODULE_WEIGHT = "WT";
    public static final String MODULE_SCALER = "SX";

    // ==================== API 路径前缀 ====================
    public static final String API_V1_PREFIX = "/api/v1";

    // ==================== 心跳配置 ====================
    public static final int HEARTBEAT_INTERVAL_SECONDS = 30;
    public static final int HEARTBEAT_TIMEOUT_SECONDS = 90;
    public static final int NODE_GRACE_PERIOD_SECONDS = 60;

    // ==================== 调度配置 ====================
    public static final int SCHEDULING_TIMEOUT_MS = 50;
    public static final int BINDING_TIMEOUT_SECONDS = 60;
    public static final int RECOVERY_WINDOW_MINUTES = 5;

    // ==================== Zone 压力阈值 ====================
    public static final double PRESSURE_THRESHOLD = 0.20;    // 20%
    public static final double CRITICAL_THRESHOLD = 0.05;    // 5%

    // ==================== 默认权重 ====================
    public static final double DEFAULT_CPU_WEIGHT = 0.30;
    public static final double DEFAULT_MEM_WEIGHT = 0.30;
    public static final double DEFAULT_COST_WEIGHT = 0.20;
    public static final double DEFAULT_AFFINITY_WEIGHT = 0.10;
    public static final double DEFAULT_ANTI_AFFINITY_WEIGHT = 0.10;

    // ==================== 优先级级别 ====================
    public static final int PRIORITY_CRITICAL = 1000;
    public static final int PRIORITY_HIGH = 500;
    public static final int PRIORITY_MEDIUM = 200;
    public static final int PRIORITY_LOW = 100;
    public static final int PRIORITY_BEST_EFFORT = 0;

    // ==================== 默认优先级 ====================
    public static final int DEFAULT_VM_PRIORITY = PRIORITY_MEDIUM;
    public static final int DEFAULT_POD_PRIORITY = PRIORITY_LOW;

    // ==================== 扩缩容配置 ====================
    public static final int DEFAULT_CRITICAL_SCALE_COUNT = 3;
    public static final int DEFAULT_PRESSURE_SCALE_COUNT = 1;
    public static final int DEFAULT_PRESSURE_THRESHOLD_MINUTES = 10;
    public static final int DEFAULT_COOLDOWN_MINUTES = 5;

    // ==================== Kafka Topics ====================
    public static final String TOPIC_NODE_STATUS = "node-status";
    public static final String TOPIC_BINDING_EVENTS = "binding-events";
    public static final String TOPIC_ZONE_CAPACITY = "zone-capacity";
    public static final String TOPIC_WORKLOAD_SCHEDULING = "workload-scheduling";

    // ==================== 刷新间隔 ====================
    public static final int WEIGHT_REFRESH_INTERVAL_MS = 10000;
    public static final int ZONE_CAPACITY_PERSIST_INTERVAL_MS = 30000;
    public static final int RECONCILER_INTERVAL_MS = 300000;  // 5 minutes
}