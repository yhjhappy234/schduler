package com.yhj.scheduler.common.enums;

/**
 * Zone 压力状态枚举
 */
public enum ZoneStatus {
    READY("可用容量 > 20%，接受所有优先级请求"),
    PRESSURE("可用容量 5%-20%，只接受中高优先级请求"),
    CRITICAL("可用容量 < 5%，只接受高优先级请求，触发扩容"),
    DRAINING("Zone正在排水，不接受新请求");

    private final String description;

    ZoneStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据可用容量比例判断状态
     */
    public static ZoneStatus fromAvailableRatio(double availableRatio) {
        if (availableRatio < 0.05) {
            return CRITICAL;
        } else if (availableRatio < 0.20) {
            return PRESSURE;
        } else {
            return READY;
        }
    }
}