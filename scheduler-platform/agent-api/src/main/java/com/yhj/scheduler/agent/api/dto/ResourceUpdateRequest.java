package com.yhj.scheduler.agent.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资源更新请求
 */
@Data
@Schema(description = "资源更新请求")
public class ResourceUpdateRequest {

    @Schema(description = "CPU使用量(millicores)", example = "5000")
    private Long usedCpu;

    @Schema(description = "内存使用量(bytes)", example = "34359738368")
    private Long usedMem;

    @Schema(description = "GPU使用量", example = "2")
    private Long usedGpu;

    @Schema(description = "CPU使用率", example = "0.50")
    private BigDecimal cpuUsageRate;

    @Schema(description = "内存使用率", example = "0.50")
    private BigDecimal memUsageRate;

    @Schema(description = "GPU使用率", example = "0.50")
    private BigDecimal gpuUsageRate;

    @Schema(description = "运行中工作负载数量", example = "5")
    private Integer runningWorkloadCount;

    @Schema(description = "发送时间")
    private LocalDateTime timestamp;

    @Schema(description = "变化增量CPU(millicores)", example = "100")
    private Long deltaCpu;

    @Schema(description = "变化增量内存(bytes)", example = "104857600")
    private Long deltaMem;
}