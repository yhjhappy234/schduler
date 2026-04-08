package com.yhj.scheduler.common.exception;

/**
 * 无可用资源异常 (409)
 */
public class NoAvailableResourceException extends BusinessException {

    public NoAvailableResourceException(String message) {
        super("SCHD4090", message, 409);
    }
}