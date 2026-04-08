package com.yhj.scheduler.admin.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 系统指标响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "系统指标响应")
public class SystemMetricsResponse {

    @Schema(description = "Zone数量", example = "3")
    private Integer zoneCount;

    @Schema(description = "节点总数", example = "30")
    private Integer totalNodes;

    @Schema(description = "就绪节点数", example = "28")
    private Integer readyNodes;

    @Schema(description = "不可达节点数", example = "2")
    private Integer unreachableNodes;

    @Schema(description = "工作负载总数", example = "150")
    private Integer totalWorkloads;

    @Schema(description = "运行中工作负载数", example = "120")
    private Integer runningWorkloads;

    @Schema(description = "待调度工作负载数", example = "10")
    private Integer pendingWorkloads;

    @Schema(description = "绑定总数", example = "120")
    private Integer totalBindings;

    @Schema(description = "已确认绑定数", example = "115")
    private Integer confirmedBindings;

    @Schema(description = "待确认绑定数", example = "5")
    private Integer pendingBindings;

    @Schema(description = "总CPU容量(millicores)", example = "300000")
    private Long totalCpuCapacity;

    @Schema(description = "总内存容量(bytes)", example = "2061584302080")
    private Long totalMemCapacity;

    @Schema(description = "总GPU容量", example = "120")
    private Long totalGpuCapacity;

    @Schema(description = "已分配CPU(millicores)", example = "150000")
    private Long allocatedCpu;

    @Schema(description = "已分配内存(bytes)", example = "1030792151040")
    private Long allocatedMem;

    @Schema(description = "已分配GPU", example = "60")
    private Long allocatedGpu;

    @Schema(description = "系统CPU利用率", example = "0.50")
    private BigDecimal systemCpuUtilization;

    @Schema(description = "系统内存利用率", example = "0.50")
    private BigDecimal systemMemUtilization;

    @Schema(description = "系统GPU利用率", example = "0.50")
    private BigDecimal systemGpuUtilization;

    @Schema(description = "调度成功率(24小时)", example = "0.995")
    private BigDecimal schedulingSuccessRate;

    @Schema(description = "调度平均耗时(ms)", example = "25")
    private BigDecimal avgSchedulingTimeMs;

    @Schema(description = "调度P99耗时(ms)", example = "45")
    private BigDecimal p99SchedulingTimeMs;

    @Schema(description = "调度吞吐量(每秒)", example = "3500")
    private Integer schedulingThroughput;
}