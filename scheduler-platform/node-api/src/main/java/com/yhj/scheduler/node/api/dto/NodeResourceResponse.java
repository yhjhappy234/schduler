package com.yhj.scheduler.node.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 节点资源响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "节点资源响应")
public class NodeResourceResponse {

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "CPU容量(millicores)", example = "10000")
    private Long capacityCpu;

    @Schema(description = "内存容量(bytes)", example = "68719476736")
    private Long capacityMem;

    @Schema(description = "GPU容量", example = "4")
    private Long capacityGpu;

    @Schema(description = "已分配CPU(millicores)", example = "5000")
    private Long allocatedCpu;

    @Schema(description = "已分配内存(bytes)", example = "34359738368")
    private Long allocatedMem;

    @Schema(description = "已分配GPU", example = "2")
    private Long allocatedGpu;

    @Schema(description = "可用CPU(millicores)", example = "5000")
    private Long availableCpu;

    @Schema(description = "可用内存(bytes)", example = "34359738368")
    private Long availableMem;

    @Schema(description = "可用GPU", example = "2")
    private Long availableGpu;

    @Schema(description = "超卖额度CPU(millicores)", example = "2000")
    private Long oversellBudgetCpu;

    @Schema(description = "超卖额度内存(bytes)", example = "13743895347")
    private Long oversellBudgetMem;

    @Schema(description = "已超卖CPU(millicores)", example = "1000")
    private Long oversoldCpu;

    @Schema(description = "已超卖内存(bytes)", example = "6871947673")
    private Long oversoldMem;

    @Schema(description = "CPU利用率", example = "0.50")
    private BigDecimal cpuUtilization;

    @Schema(description = "内存利用率", example = "0.50")
    private BigDecimal memUtilization;

    @Schema(description = "GPU利用率", example = "0.50")
    private BigDecimal gpuUtilization;

    @Schema(description = "总利用率", example = "0.50")
    private BigDecimal totalUtilization;

    @Schema(description = "绑定数量", example = "5")
    private Integer bindingCount;
}