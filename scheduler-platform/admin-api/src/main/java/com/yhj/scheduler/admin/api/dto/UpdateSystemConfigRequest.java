package com.yhj.scheduler.admin.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 更新系统配置请求
 */
@Data
@Schema(description = "更新系统配置请求")
public class UpdateSystemConfigRequest {

    @NotBlank(message = "配置键不能为空")
    @Schema(description = "配置键", example = "scheduling.timeout.ms", required = true)
    private String configKey;

    @NotBlank(message = "配置值不能为空")
    @Schema(description = "配置值", example = "50000", required = true)
    private String configValue;

    @Schema(description = "配置描述", example = "调度超时时间(毫秒)")
    private String description;
}