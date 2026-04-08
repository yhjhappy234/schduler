package com.yhj.scheduler.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * 统一 API 响应体
 * 所有 REST API 必须使用此响应格式
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private int code;
    private String message;
    private T data;
    private String traceId;
    private long timestamp;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
            .code(200)
            .message("success")
            .data(data)
            .timestamp(Instant.now().toEpochMilli())
            .build();
    }

    public static <T> ApiResponse<T> success() {
        return success(null);
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return ApiResponse.<T>builder()
            .code(code)
            .message(message)
            .timestamp(Instant.now().toEpochMilli())
            .build();
    }

    public static <T> ApiResponse<T> error(int code, String message, String traceId) {
        return ApiResponse.<T>builder()
            .code(code)
            .message(message)
            .traceId(traceId)
            .timestamp(Instant.now().toEpochMilli())
            .build();
    }
}