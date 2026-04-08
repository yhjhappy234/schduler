package com.yhj.scheduler.workload.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * 更新工作负载请求
 */
@Data
@Schema(description = "更新工作负载请求")
public class UpdateWorkloadRequest {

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

    @Schema(description = "优先级(0-1000)", example = "300")
    private Integer priority;

    @Schema(description = "是否可抢占", example = "false")
    private Boolean preemptible;

    @Schema(description = "Zone亲和性")
    private String zoneAffinity;

    @Schema(description = "节点标签选择器")
    private Map<String, String> nodeSelector;

    @Schema(description = "调度约束")
    private Map<String, Object> constraints;
}