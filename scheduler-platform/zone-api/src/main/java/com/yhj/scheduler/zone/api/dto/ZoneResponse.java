package com.yhj.scheduler.zone.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Zone响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Zone响应")
public class ZoneResponse {

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "Zone名称", example = "华东一区")
    private String name;

    @Schema(description = "Zone描述", example = "华东地区主数据中心")
    private String description;

    @Schema(description = "Zone状态", example = "READY")
    private String status;

    @Schema(description = "节点数量", example = "10")
    private Integer nodeCount;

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

    @Schema(description = "利用率", example = "0.50")
    private BigDecimal utilization;

    @Schema(description = "平均每CPU成本", example = "0.0010")
    private BigDecimal avgCostPerCpu;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}