package com.yhj.scheduler.zone.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Zone利用率响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Zone利用率响应")
public class ZoneUtilizationResponse {

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "Zone状态", example = "READY")
    private String status;

    @Schema(description = "CPU利用率", example = "0.50")
    private BigDecimal cpuUtilization;

    @Schema(description = "内存利用率", example = "0.50")
    private BigDecimal memUtilization;

    @Schema(description = "GPU利用率", example = "0.50")
    private BigDecimal gpuUtilization;

    @Schema(description = "综合利用率", example = "0.50")
    private BigDecimal totalUtilization;

    @Schema(description = "超卖利用率CPU", example = "0.50")
    private BigDecimal oversellCpuRatio;

    @Schema(description = "超卖利用率内存", example = "0.50")
    private BigDecimal oversellMemRatio;

    @Schema(description = "可用容量比例", example = "0.50")
    private BigDecimal availableRatio;

    @Schema(description = "节点数量", example = "10")
    private Integer nodeCount;

    @Schema(description = "绑定数量", example = "50")
    private Integer bindingCount;

    @Schema(description = "运行中工作负载数量", example = "45")
    private Integer runningWorkloadCount;
}