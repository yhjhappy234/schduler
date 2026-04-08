package com.yhj.scheduler.scheduling.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 绑定响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "绑定响应")
public class BindingResponse {

    @Schema(description = "绑定ID", example = "binding-123456")
    private String bindingId;

    @Schema(description = "工作负载ID", example = "wl-123456")
    private String workloadId;

    @Schema(description = "工作负载类型", example = "VM")
    private String workloadType;

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "绑定状态", example = "PENDING")
    private String status;

    @Schema(description = "CPU请求(millicores)", example = "2000")
    private Long requestCpu;

    @Schema(description = "内存请求(bytes)", example = "4294967296")
    private Long requestMem;

    @Schema(description = "GPU请求", example = "0")
    private Long requestGpu;

    @Schema(description = "CPU限制(millicores)", example = "4000")
    private Long limitCpu;

    @Schema(description = "内存限制(bytes)", example = "8589934592")
    private Long limitMem;

    @Schema(description = "优先级", example = "200")
    private Integer priority;

    @Schema(description = "是否可抢占", example = "false")
    private Boolean preemptible;

    @Schema(description = "确认时间")
    private LocalDateTime confirmedAt;

    @Schema(description = "完成时间")
    private LocalDateTime completedAt;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;

    @Schema(description = "失败原因")
    private String failureReason;
}