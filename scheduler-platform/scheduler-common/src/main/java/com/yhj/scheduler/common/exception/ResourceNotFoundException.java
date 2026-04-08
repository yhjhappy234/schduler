package com.yhj.scheduler.common.exception;

/**
 * 资源不存在异常 (404)
 */
public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resourceType, String resourceId) {
        super("SCHD4040",
            String.format("%s not found: %s", resourceType, resourceId),
            404);
    }

    public ResourceNotFoundException(String message) {
        super("SCHD4040", message, 404);
    }
}