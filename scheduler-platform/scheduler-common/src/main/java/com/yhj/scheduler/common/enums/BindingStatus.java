package com.yhj.scheduler.common.enums;

/**
 * 绑定状态枚举
 */
public enum BindingStatus {
    PENDING("调度成功，等待确认"),
    CONFIRMED("绑定已确认"),
    COMPLETED("绑定已完成，资源已释放"),
    FAILED("绑定失败");

    private final String description;

    BindingStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}