package com.yhj.scheduler.admin.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 系统配置响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "系统配置响应")
public class SystemConfigResponse {

    @Schema(description = "配置键", example = "scheduling.timeout.ms")
    private String configKey;

    @Schema(description = "配置值", example = "50000")
    private String configValue;

    @Schema(description = "配置描述", example = "调度超时时间(毫秒)")
    private String description;

    @Schema(description = "配置类型", example = "SCHEDULING")
    private String configType;

    @Schema(description = "是否可动态修改", example = "true")
    private Boolean dynamic;

    @Schema(description = "默认值", example = "50000")
    private String defaultValue;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}