package com.yhj.scheduler.scaler.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 手动扩容请求
 */
@Data
@Schema(description = "手动扩容请求")
public class ScaleUpRequest {

    @NotNull(message = "扩容数量不能为空")
    @Min(value = 1, message = "扩容数量必须大于0")
    @Schema(description = "扩容数量", example = "2", required = true)
    private Integer count;

    @Schema(description = "扩容原因", example = "手动扩容")
    private String reason;

    @Schema(description = "是否跳过冷却时间检查", example = "false")
    private Boolean skipCooldown = false;

    @Schema(description = "请求ID", example = "req-123456")
    private String requestId;
}