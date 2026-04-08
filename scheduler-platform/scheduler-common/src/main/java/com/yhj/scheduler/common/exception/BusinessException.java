package com.yhj.scheduler.common.exception;

/**
 * 业务异常 (4xx)
 */
public class BusinessException extends SchedulerException {

    public BusinessException(String errorCode, String message) {
        super(errorCode, message, 400);
    }

    public BusinessException(String errorCode, String message, int httpStatus) {
        super(errorCode, message, httpStatus);
    }

    public BusinessException(String errorCode, String message, int httpStatus, Throwable cause) {
        super(errorCode, message, httpStatus, cause);
    }
}