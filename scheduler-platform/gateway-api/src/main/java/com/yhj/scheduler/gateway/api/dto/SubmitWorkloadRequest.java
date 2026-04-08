package com.yhj.scheduler.gateway.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * 提交工作负载请求
 */
@Data
@Schema(description = "提交工作负载请求")
public class SubmitWorkloadRequest {

    @NotBlank(message = "工作负载类型不能为空")
    @Schema(description = "工作负载类型", example = "VM", required = true)
    private String type;

    @NotNull(message = "CPU请求不能为空")
    @Min(value = 1, message = "CPU请求必须大于0")
    @Schema(description = "CPU请求(millicores)", example = "2000", required = true)
    private Long requestCpu;

    @NotNull(message = "内存请求不能为空")
    @Min(value = 1, message = "内存请求必须大于0")
    @Schema(description = "内存请求(bytes)", example = "4294967296", required = true)
    private Long requestMem;

    @Schema(description = "GPU请求", example = "0")
    private Long requestGpu = 0L;

    @Schema(description = "CPU限制(millicores)", example = "4000")
    private Long limitCpu;

    @Schema(description = "内存限制(bytes)", example = "8589934592")
    private Long limitMem;

    @Schema(description = "优先级", example = "200")
    private Integer priority;

    @Schema(description = "是否可抢占", example = "false")
    private Boolean preemptible = false;

    @Schema(description = "Zone亲和性")
    private String zoneAffinity;

    @Schema(description = "节点标签选择器")
    private Map<String, String> nodeSelector;

    @Schema(description = "调度约束")
    private Map<String, Object> constraints;

    @Schema(description = "请求来源", example = "user")
    private String source;

    @Schema(description = "请求ID", example = "req-123456")
    private String requestId;
}