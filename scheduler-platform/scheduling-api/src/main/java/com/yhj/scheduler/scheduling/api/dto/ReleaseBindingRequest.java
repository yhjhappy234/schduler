package com.yhj.scheduler.scheduling.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 释放绑定请求
 */
@Data
@Schema(description = "释放绑定请求")
public class ReleaseBindingRequest {

    @Schema(description = "释放原因", example = "工作负载正常终止")
    private String reason;

    @Schema(description = "是否需要重新调度", example = "false")
    private Boolean reschedule;
}