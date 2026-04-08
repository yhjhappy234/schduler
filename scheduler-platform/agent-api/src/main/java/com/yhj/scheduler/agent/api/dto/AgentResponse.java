package com.yhj.scheduler.agent.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Agent响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Agent响应")
public class AgentResponse {

    @Schema(description = "是否成功", example = "true")
    private Boolean success;

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "节点状态", example = "READY")
    private String nodeStatus;

    @Schema(description = "最后心跳时间")
    private LocalDateTime lastHeartbeat;

    @Schema(description = "是否需要重连", example = "false")
    private Boolean needReconnect;

    @Schema(description = "恢复的绑定数量", example = "5")
    private Integer recoveredBindingCount;

    @Schema(description = "错误信息")
    private String errorMessage;

    @Schema(description = "处理时间(ms)", example = "10")
    private Long processingTimeMs;

    @Schema(description = "响应消息")
    private String message;
}