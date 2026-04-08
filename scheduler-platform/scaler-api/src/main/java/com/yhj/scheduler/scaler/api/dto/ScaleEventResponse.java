package com.yhj.scheduler.scaler.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 扩缩容事件响应
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "扩缩容事件响应")
public class ScaleEventResponse {

    @Schema(description = "事件ID", example = "event-123456")
    private String eventId;

    @Schema(description = "Zone ID", example = "zone-a")
    private String zoneId;

    @Schema(description = "操作类型", example = "SCALE_UP")
    private String operationType;

    @Schema(description = "触发类型", example = "AUTO")
    private String triggerType;

    @Schema(description = "触发原因", example = "Zone CRITICAL pressure")
    private String triggerReason;

    @Schema(description = "操作数量", example = "3")
    private Integer count;

    @Schema(description = "成功数量", example = "3")
    private Integer successCount;

    @Schema(description = "失败数量", example = "0")
    private Integer failCount;

    @Schema(description = "扩容前节点数", example = "10")
    private Integer previousNodeCount;

    @Schema(description = "扩容后节点数", example = "13")
    private Integer currentNodeCount;

    @Schema(description = "警报级别", example = "CRITICAL")
    private String alertLevel;

    @Schema(description = "警报是否已发送", example = "true")
    private Boolean alertSent;

    @Schema(description = "事件时间")
    private LocalDateTime eventTime;

    @Schema(description = "处理时间(ms)", example = "1500")
    private Long processingTimeMs;

    @Schema(description = "附加信息")
    private String message;
}