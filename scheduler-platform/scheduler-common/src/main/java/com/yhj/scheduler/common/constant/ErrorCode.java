package com.yhj.scheduler.common.constant;

/**
 * 错误码定义
 * 格式: SCHD{HTTP状态码后3位}{序号}
 */
public final class ErrorCode {

    private ErrorCode() {}

    // ==================== 公共错误 (000-099) ====================
    public static final String INTERNAL_ERROR = "SCHD0001";
    public static final String CONFIG_ERROR = "SCHD0002";

    // ==================== 工作负载错误 (100-199) ====================
    public static final String WORKLOAD_CREATE_FAILED = "SCHD1000";
    public static final String WORKLOAD_NOT_FOUND = "SCHD1001";
    public static final String WORKLOAD_STATUS_INVALID = "SCHD1002";

    // ==================== 节点错误 (200-299) ====================
    public static final String NODE_NOT_FOUND = "SCHD2000";
    public static final String NODE_INSUFFICIENT_RESOURCES = "SCHD2001";
    public static final String NODE_UNREACHABLE = "SCHD2002";
    public static final String NODE_DRAINING = "SCHD2003";

    // ==================== Zone 错误 (300-399) ====================
    public static final String ZONE_NOT_FOUND = "SCHD3000";
    public static final String ZONE_INSUFFICIENT_CAPACITY = "SCHD3001";
    public static final String ZONE_PRESSURE = "SCHD3002";
    public static final String ZONE_CRITICAL = "SCHD3003";
    public static final String ZONE_DRAINING = "SCHD3004";

    // ==================== 调度错误 (400-499) ====================
    public static final String SCHEDULING_FAILED = "SCHD4000";
    public static final String NO_AVAILABLE_NODE = "SCHD4001";
    public static final String NO_AVAILABLE_ZONE = "SCHD4002";
    public static final String SCHEDULING_TIMEOUT = "SCHD4003";
    public static final String BINDING_FAILED = "SCHD4004";

    // ==================== 权重配置错误 (500-599) ====================
    public static final String WEIGHT_CONFIG_NOT_FOUND = "SCHD5000";
    public static final String WEIGHT_VALUE_INVALID = "SCHD5001";

    // ==================== 扩缩容错误 (600-699) ====================
    public static final String SCALE_UP_FAILED = "SCHD6000";
    public static final String SCALE_DOWN_FAILED = "SCHD6001";

    // ==================== HTTP 状态码映射 ====================
    public static final String NOT_FOUND = "SCHD4040";
    public static final String CONFLICT = "SCHD4090";
}