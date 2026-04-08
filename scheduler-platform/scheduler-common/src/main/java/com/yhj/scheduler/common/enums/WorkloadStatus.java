package com.yhj.scheduler.common.enums;

/**
 * 工作负载状态枚举
 */
public enum WorkloadStatus {
    PENDING("等待调度"),
    SCHEDULED("已调度"),
    RUNNING("运行中"),
    FAILED("失败"),
    COMPLETED("已完成");

    private final String description;

    WorkloadStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}