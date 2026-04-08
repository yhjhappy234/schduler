package com.yhj.scheduler.zone.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Zone容量响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Zone容量响应")
public class ZoneCapacityResponse {

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "Zone状态", example = "READY")
    private String status;

    @Schema(description = "总CPU(millicores)", example = "100000")
    private Long totalCpu;

    @Schema(description = "总内存(bytes)", example = "687194767360")
    private Long totalMem;

    @Schema(description = "总GPU", example = "40")
    private Long totalGpu;

    @Schema(description = "已分配CPU(millicores)", example = "50000")
    private Long allocatedCpu;

    @Schema(description = "已分配内存(bytes)", example = "343597383680")
    private Long allocatedMem;

    @Schema(description = "已分配GPU", example = "20")
    private Long allocatedGpu;

    @Schema(description = "可用CPU(millicores)", example = "50000")
    private Long availableCpu;

    @Schema(description = "可用内存(bytes)", example = "343597383680")
    private Long availableMem;

    @Schema(description = "可用GPU", example = "20")
    private Long availableGpu;

    @Schema(description = "超卖额度CPU(millicores)", example = "20000")
    private Long oversellBudgetCpu;

    @Schema(description = "超卖额度内存(bytes)", example = "137438953472")
    private Long oversellBudgetMem;

    @Schema(description = "已超卖CPU(millicores)", example = "10000")
    private Long oversoldCpu;

    @Schema(description = "已超卖内存(bytes)", example = "68719476736")
    private Long oversoldMem;

    @Schema(description = "节点数量", example = "10")
    private Integer nodeCount;

    @Schema(description = "利用率", example = "0.50")
    private BigDecimal utilization;

    @Schema(description = "可用容量比例", example = "0.50")
    private BigDecimal availableRatio;

    @Schema(description = "平均每CPU成本", example = "0.0010")
    private BigDecimal avgCostPerCpu;
}