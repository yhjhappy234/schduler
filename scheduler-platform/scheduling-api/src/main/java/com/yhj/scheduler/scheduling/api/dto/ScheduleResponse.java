package com.yhj.scheduler.scheduling.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 调度响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "调度响应")
public class ScheduleResponse {

    @Schema(description = "是否成功", example = "true")
    private Boolean success;

    @Schema(description = "绑定ID", example = "binding-123456")
    private String bindingId;

    @Schema(description = "工作负载ID", example = "wl-123456")
    private String workloadId;

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "绑定状态", example = "PENDING")
    private String status;

    @Schema(description = "调度耗时(ms)", example = "30")
    private Long schedulingTimeMs;

    @Schema(description = "Zone选择得分", example = "0.85")
    private Double zoneScore;

    @Schema(description = "节点选择得分", example = "0.92")
    private Double nodeScore;

    @Schema(description = "错误码")
    private String errorCode;

    @Schema(description = "错误信息")
    private String errorMessage;

    @Schema(description = "建议重试时间(ms)")
    private Long retryAfterMs;
}