package com.yhj.scheduler.scaler.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 手动缩容请求
 */
@Data
@Schema(description = "手动缩容请求")
public class ScaleDownRequest {

    @NotNull(message = "缩容数量不能为空")
    @Min(value = 1, message = "缩容数量必须大于0")
    @Schema(description = "缩容数量", example = "2", required = true)
    private Integer count;

    @Schema(description = "缩容原因", example = "手动缩容")
    private String reason;

    @Schema(description = "是否强制缩容(忽略最小节点数限制)", example = "false")
    private Boolean force = false;

    @Schema(description = "请求ID", example = "req-123456")
    private String requestId;
}