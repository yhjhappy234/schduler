package com.yhj.scheduler.workload.api;

import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.workload.api.dto.CreateWorkloadRequest;
import com.yhj.scheduler.workload.api.dto.UpdateWorkloadRequest;
import com.yhj.scheduler.workload.api.dto.WorkloadResponse;

/**
 * 工作负载服务接口
 */
public interface WorkloadService {

    /**
     * 创建工作负载
     *
     * @param request 创建请求
     * @return 工作负载响应
     */
    WorkloadResponse createWorkload(CreateWorkloadRequest request);

    /**
     * 根据ID查询工作负载
     *
     * @param workloadId 工作负载ID
     * @return 工作负载响应
     */
    WorkloadResponse getWorkloadById(String workloadId);

    /**
     * 分页查询工作负载列表
     *
     * @param page 页码
     * @param size 每页大小
     * @param status 状态过滤(可选)
     * @return 分页响应
     */
    PageResponse<WorkloadResponse> listWorkloads(int page, int size, String status);

    /**
     * 更新工作负载
     *
     * @param workloadId 工作负载ID
     * @param request 更新请求
     * @return 工作负载响应
     */
    WorkloadResponse updateWorkload(String workloadId, UpdateWorkloadRequest request);

    /**
     * 删除工作负载
     *
     * @param workloadId 工作负载ID
     */
    void deleteWorkload(String workloadId);

    /**
     * 更新工作负载状态
     *
     * @param workloadId 工作负载ID
     * @param status 新状态
     */
    void updateStatus(String workloadId, String status);
}