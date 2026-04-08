package com.yhj.scheduler.node.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * 更新节点标签请求
 */
@Data
@Schema(description = "更新节点标签请求")
public class UpdateNodeLabelsRequest {

    @Schema(description = "新增/更新的标签")
    private Map<String, String> labelsToAdd;

    @Schema(description = "删除的标签key列表")
    private String[] labelsToRemove;

    @Schema(description = "新增/更新的污点")
    private Map<String, Object> taintsToAdd;

    @Schema(description = "删除的污点key列表")
    private String[] taintsToRemove;
}