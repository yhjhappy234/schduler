package com.yhj.scheduler.scaler.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建扩缩容策略请求
 */
@Data
@Schema(description = "创建扩缩容策略请求")
public class CreateScalePolicyRequest {

    @NotBlank(message = "Zone ID不能为空")
    @Schema(description = "Zone ID", example = "zone-a", required = true)
    private String zoneId;

    @Schema(description = "是否启用自动扩缩容", example = "true")
    private Boolean enabled = true;

    @NotNull(message = "CRITICAL状态扩容数量不能为空")
    @Min(value = 1, message = "扩容数量必须大于0")
    @Schema(description = "CRITICAL状态触发扩容数量", example = "3", required = true)
    private Integer criticalScaleCount;

    @NotNull(message = "PRESSURE状态扩容数量不能为空")
    @Min(value = 1, message = "扩容数量必须大于0")
    @Schema(description = "PRESSURE状态触发扩容数量", example = "1", required = true)
    private Integer pressureScaleCount;

    @NotNull(message = "PRESSURE状态阈值时间不能为空")
    @Min(value = 1, message = "阈值时间必须大于0")
    @Schema(description = "PRESSURE状态持续阈值时间(分钟)", example = "10", required = true)
    private Integer pressureThresholdMinutes;

    @NotNull(message = "最大节点数不能为空")
    @Min(value = 1, message = "最大节点数必须大于0")
    @Schema(description = "Zone最大节点数", example = "100", required = true)
    private Integer maxNodes;

    @Schema(description = "最小节点数", example = "1")
    private Integer minNodes = 1;

    @NotNull(message = "节点规格CPU不能为空")
    @Min(value = 1, message = "节点规格CPU必须大于0")
    @Schema(description = "新节点CPU规格(millicores)", example = "10000", required = true)
    private Long nodeSpecCpu;

    @NotNull(message = "节点规格内存不能为空")
    @Min(value = 1, message = "节点规格内存必须大于0")
    @Schema(description = "新节点内存规格(bytes)", example = "68719476736", required = true)
    private Long nodeSpecMem;

    @Schema(description = "新节点GPU规格", example = "4")
    private Long nodeSpecGpu = 0L;

    @Schema(description = "扩容冷却时间(分钟)", example = "5")
    private Integer cooldownMinutes = 5;

    @Schema(description = "缩容阈值利用率", example = "0.30")
    private Double scaleDownThresholdRatio = 0.30;
}