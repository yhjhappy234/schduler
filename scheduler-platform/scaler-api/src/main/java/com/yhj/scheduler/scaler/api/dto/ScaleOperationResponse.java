package com.yhj.scheduler.scaler.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 扩缩容操作响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "扩缩容操作响应")
public class ScaleOperationResponse {

    @Schema(description = "是否成功", example = "true")
    private Boolean success;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "操作类型", example = "SCALE_UP")
    private String operationType;

    @Schema(description = "触发类型", example = "AUTO")
    private String triggerType;

    @Schema(description = "操作数量", example = "3")
    private Integer count;

    @Schema(description = "成功数量", example = "3")
    private Integer successCount;

    @Schema(description = "失败数量", example = "0")
    private Integer failCount;

    @Schema(description = "创建的节点ID列表")
    private List<String> createdNodeIds;

    @Schema(description = "删除的节点ID列表")
    private List<String> removedNodeIds;

    @Schema(description = "扩容前节点数", example = "10")
    private Integer previousNodeCount;

    @Schema(description = "扩容后节点数", example = "13")
    private Integer currentNodeCount;

    @Schema(description = "触发原因", example = "Zone CRITICAL pressure")
    private String triggerReason;

    @Schema(description = "错误信息")
    private String errorMessage;

    @Schema(description = "警报级别", example = "WARNING")
    private String alertLevel;

    @Schema(description = "操作时间")
    private LocalDateTime operationTime;

    @Schema(description = "请求ID", example = "req-123456")
    private String requestId;
}