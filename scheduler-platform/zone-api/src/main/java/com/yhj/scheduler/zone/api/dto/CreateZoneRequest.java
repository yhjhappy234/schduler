package com.yhj.scheduler.zone.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 创建Zone请求
 */
@Data
@Schema(description = "创建Zone请求")
public class CreateZoneRequest {

    @NotBlank(message = "Zone ID不能为空")
    @Schema(description = "Zone ID", example = "zone-a", required = true)
    private String zoneId;

    @Schema(description = "Zone名称", example = "华东一区")
    private String name;

    @Schema(description = "Zone描述", example = "华东地区主数据中心")
    private String description;

    @Schema(description = "超卖预算比例CPU", example = "0.20")
    private Double oversellBudgetRatioCpu;

    @Schema(description = "超卖预算比例内存", example = "0.20")
    private Double oversellBudgetRatioMem;
}