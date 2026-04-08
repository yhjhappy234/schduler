package com.yhj.scheduler.common.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

/**
 * 分页请求参数
 */
@Data
public class PageRequest {

    @Min(value = 1, message = "页码必须大于0")
    private int page = 1;

    @Min(value = 1, message = "每页大小必须大于0")
    @Max(value = 100, message = "每页大小不能超过100")
    private int size = 20;

    private String sortBy;

    private String sortDir = "ASC";

    public int getOffset() {
        return (page - 1) * size;
    }
}