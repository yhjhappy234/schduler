package com.yhj.scheduler.agent.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 节点状态推送请求
 */
@Data
@Schema(description = "节点状态推送请求")
public class NodeStatusPushRequest {

    @NotBlank(message = "节点状态不能为空")
    @Schema(description = "节点状态", example = "READY", required = true)
    private String status;

    @Schema(description = "前一个状态", example = "DRAINING")
    private String previousStatus;

    @Schema(description = "状态变更原因", example = "维护完成")
    private String reason;

    @Schema(description = "发送时间")
    private LocalDateTime timestamp;

    @Schema(description = "附加信息")
    private String message;
}