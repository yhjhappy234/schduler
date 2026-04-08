package com.yhj.scheduler.common.exception;

/**
 * 系统异常 (5xx)
 */
public class SystemException extends SchedulerException {

    public SystemException(String message) {
        super("SCHD5000", message, 500);
    }

    public SystemException(String message, Throwable cause) {
        super("SCHD5000", message, 500, cause);
    }

    public SystemException(String errorCode, String message, int httpStatus) {
        super(errorCode, message, httpStatus);
    }
}