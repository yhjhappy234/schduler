package com.yhj.scheduler.common.enums;

/**
 * 节点状态枚举
 */
public enum NodeStatus {
    READY("节点就绪，可接受调度"),
    DRAINING("节点正在排水，不接受新调度"),
    MAINTENANCE("节点维护中"),
    UNREACHABLE("节点不可达"),
    OFFLINE("节点离线");

    private final String description;

    NodeStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}