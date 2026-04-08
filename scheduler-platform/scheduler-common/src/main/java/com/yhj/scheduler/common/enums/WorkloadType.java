package com.yhj.scheduler.common.enums;

/**
 * 工作负载类型枚举
 */
public enum WorkloadType {
    VM("虚拟机"),
    POD("容器Pod"),
    ALL("所有类型");

    private final String description;

    WorkloadType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}