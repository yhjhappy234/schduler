package com.yhj.scheduler.common.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * 分页响应体
 */
@Data
@Builder
public class PageResponse<T> {

    private List<T> content;
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int pageSize;

    public static <T> PageResponse<T> of(List<T> content, long totalElements, int page, int size) {
        int totalPages = (int) Math.ceil((double) totalElements / size);
        return PageResponse.<T>builder()
            .content(content)
            .totalElements(totalElements)
            .totalPages(totalPages)
            .currentPage(page)
            .pageSize(size)
            .build();
    }
}