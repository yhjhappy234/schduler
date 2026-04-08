package com.yhj.scheduler.workload.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 工作负载响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "工作负载响应")
public class WorkloadResponse {

    @Schema(description = "工作负载ID", example = "wl-123456")
    private String workloadId;

    @Schema(description = "工作负载类型", example = "VM")
    private String type;

    @Schema(description = "工作负载状态", example = "PENDING")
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

    @Schema(description = "Zone亲和性")
    private String zoneAffinity;

    @Schema(description = "节点标签选择器")
    private Map<String, String> nodeSelector;

    @Schema(description = "调度约束")
    private Map<String, Object> constraints;

    @Schema(description = "绑定的节点ID")
    private String boundNodeId;

    @Schema(description = "绑定的Zone ID")
    private String boundZoneId;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "调度时间")
    private LocalDateTime scheduledAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}