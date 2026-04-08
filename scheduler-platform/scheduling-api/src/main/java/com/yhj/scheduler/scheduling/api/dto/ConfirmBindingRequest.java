package com.yhj.scheduler.scheduling.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 确认绑定请求
 */
@Data
@Schema(description = "确认绑定请求")
public class ConfirmBindingRequest {

    @Schema(description = "确认消息", example = "工作负载已成功启动")
    private String message;

    @Schema(description = "实际使用的资源CPU(millicores)", example = "2000")
    private Long actualCpu;

    @Schema(description = "实际使用的资源内存(bytes)", example = "4294967296")
    private Long actualMem;

    @Schema(description = "实际使用的资源GPU", example = "0")
    private Long actualGpu;
}