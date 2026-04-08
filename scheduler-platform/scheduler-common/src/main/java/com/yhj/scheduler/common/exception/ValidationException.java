package com.yhj.scheduler.common.exception;

/**
 * 验证异常 (400)
 */
public class ValidationException extends BusinessException {

    public ValidationException(String message) {
        super("SCHD4000", message, 400);
    }

    public ValidationException(String field, String message) {
        super("SCHD4000", String.format("%s: %s", field, message), 400);
    }
}