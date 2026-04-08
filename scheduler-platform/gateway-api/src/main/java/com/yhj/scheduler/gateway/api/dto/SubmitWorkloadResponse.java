package com.yhj.scheduler.gateway.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 提交工作负载响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "提交工作负载响应")
public class SubmitWorkloadResponse {

    @Schema(description = "是否成功", example = "true")
    private Boolean success;

    @Schema(description = "工作负载ID", example = "wl-123456")
    private String workloadId;

    @Schema(description = "绑定ID", example = "binding-123456")
    private String bindingId;

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "工作负载状态", example = "SCHEDULED")
    private String workloadStatus;

    @Schema(description = "绑定状态", example = "PENDING")
    private String bindingStatus;

    @Schema(description = "处理耗时(ms)", example = "35")
    private Long processingTimeMs;

    @Schema(description = "错误码")
    private String errorCode;

    @Schema(description = "错误信息")
    private String errorMessage;

    @Schema(description = "建议重试时间(ms)")
    private Long retryAfterMs;

    @Schema(description = "请求ID", example = "req-123456")
    private String requestId;
}