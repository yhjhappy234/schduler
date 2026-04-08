package com.yhj.scheduler.agent.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 心跳请求
 */
@Data
@Schema(description = "心跳请求")
public class HeartbeatRequest {

    @Schema(description = "节点ID", example = "node-123456")
    private String nodeId;

    @Schema(description = "Agent版本", example = "1.0.0")
    private String agentVersion;

    @Schema(description = "发送时间")
    private LocalDateTime timestamp;

    @Schema(description = "运行中工作负载数量", example = "5")
    private Integer runningWorkloadCount;

    @Schema(description = "健康状态", example = "healthy")
    private String healthStatus;

    @Schema(description = "附加信息")
    private String message;
}