package com.yhj.scheduler.common.enums;

/**
 * 节点类型枚举
 */
public enum NodeType {
    VM("虚拟机节点"),
    PHYSICAL("物理机节点"),
    POD_CLUSTER("容器集群节点");

    private final String description;

    NodeType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}