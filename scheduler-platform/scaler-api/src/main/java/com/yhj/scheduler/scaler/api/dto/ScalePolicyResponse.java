package com.yhj.scheduler.scaler.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 扩缩容策略响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "扩缩容策略响应")
public class ScalePolicyResponse {

    @Schema(description = "策略ID", example = "policy-123456")
    private String policyId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "是否启用", example = "true")
    private Boolean enabled;

    @Schema(description = "CRITICAL状态触发扩容数量", example = "3")
    private Integer criticalScaleCount;

    @Schema(description = "PRESSURE状态触发扩容数量", example = "1")
    private Integer pressureScaleCount;

    @Schema(description = "PRESSURE状态持续阈值时间(分钟)", example = "10")
    private Integer pressureThresholdMinutes;

    @Schema(description = "Zone最大节点数", example = "100")
    private Integer maxNodes;

    @Schema(description = "Zone最小节点数", example = "1")
    private Integer minNodes;

    @Schema(description = "新节点CPU规格(millicores)", example = "10000")
    private Long nodeSpecCpu;

    @Schema(description = "新节点内存规格(bytes)", example = "68719476736")
    private Long nodeSpecMem;

    @Schema(description = "新节点GPU规格", example = "4")
    private Long nodeSpecGpu;

    @Schema(description = "扩容冷却时间(分钟)", example = "5")
    private Integer cooldownMinutes;

    @Schema(description = "缩容阈值利用率", example = "0.30")
    private Double scaleDownThresholdRatio;

    @Schema(description = "当前节点数", example = "10")
    private Integer currentNodes;

    @Schema(description = "上次扩容时间")
    private LocalDateTime lastScaleUpTime;

    @Schema(description = "上次缩容时间")
    private LocalDateTime lastScaleDownTime;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}