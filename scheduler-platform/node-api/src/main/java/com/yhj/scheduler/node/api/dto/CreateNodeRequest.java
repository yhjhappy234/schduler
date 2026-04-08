package com.yhj.scheduler.node.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 创建节点请求
 */
@Data
@Schema(description = "创建节点请求")
public class CreateNodeRequest {

    @NotBlank(message = "Zone ID不能为空")
    @Schema(description = "Zone ID", example = "zone-a", required = true)
    private String zoneId;

    @NotBlank(message = "节点类型不能为空")
    @Schema(description = "节点类型", example = "VM", required = true)
    private String type;

    @NotNull(message = "CPU容量不能为空")
    @Min(value = 1, message = "CPU容量必须大于0")
    @Schema(description = "CPU容量(millicores)", example = "10000", required = true)
    private Long capacityCpu;

    @NotNull(message = "内存容量不能为空")
    @Min(value = 1, message = "内存容量必须大于0")
    @Schema(description = "内存容量(bytes)", example = "68719476736", required = true)
    private Long capacityMem;

    @Schema(description = "GPU容量", example = "4")
    private Long capacityGpu = 0L;

    @Schema(description = "超卖额度CPU(millicores)", example = "2000")
    private Long oversellBudgetCpu = 0L;

    @Schema(description = "超卖额度内存(bytes)", example = "13743895347")
    private Long oversellBudgetMem = 0L;

    @Schema(description = "每CPU成本", example = "0.0010")
    private BigDecimal costPerCpu;

    @Schema(description = "节点标签")
    private Map<String, String> labels = new HashMap<>();

    @Schema(description = "节点污点")
    private Map<String, Object> taints = new HashMap<>();
}