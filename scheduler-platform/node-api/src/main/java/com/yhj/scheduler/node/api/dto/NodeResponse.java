package com.yhj.scheduler.node.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 节点响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "节点响应")
public class NodeResponse {

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "节点类型", example = "VM")
    private String type;

    @Schema(description = "节点状态", example = "READY")
    private String status;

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

    @Schema(description = "每CPU成本", example = "0.0010")
    private BigDecimal costPerCpu;

    @Schema(description = "节点标签")
    private Map<String, String> labels;

    @Schema(description = "节点污点")
    private Map<String, Object> taints;

    @Schema(description = "最后心跳时间")
    private LocalDateTime lastHeartbeat;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}