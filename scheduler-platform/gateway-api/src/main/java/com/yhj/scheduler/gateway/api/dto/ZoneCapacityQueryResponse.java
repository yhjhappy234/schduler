package com.yhj.scheduler.gateway.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Zone容量查询响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Zone容量查询响应")
public class ZoneCapacityQueryResponse {

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "Zone状态", example = "READY")
    private String status;

    @Schema(description = "可用CPU(millicores)", example = "50000")
    private Long availableCpu;

    @Schema(description = "可用内存(bytes)", example = "343597383680")
    private Long availableMem;

    @Schema(description = "可用GPU", example = "20")
    private Long availableGpu;

    @Schema(description = "可用容量比例", example = "0.50")
    private BigDecimal availableRatio;

    @Schema(description = "节点数量", example = "10")
    private Integer nodeCount;

    @Schema(description = "平均每CPU成本", example = "0.0010")
    private BigDecimal avgCostPerCpu;

    @Schema(description = "是否接受新调度", example = "true")
    private Boolean canSchedule;

    @Schema(description = "最小可接受优先级(0表示接受所有)", example = "0")
    private Integer minAcceptablePriority;
}