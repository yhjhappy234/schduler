package com.yhj.scheduler.common.exception;

import lombok.Getter;

/**
 * 调度器基础异常
 */
@Getter
public class SchedulerException extends RuntimeException {

    private final String errorCode;
    private final int httpStatus;

    public SchedulerException(String errorCode, String message, int httpStatus) {
        super(message);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }

    public SchedulerException(String errorCode, String message, int httpStatus, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }
}