package com.yhj.scheduler.workload.api.client;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.workload.api.dto.CreateWorkloadRequest;
import com.yhj.scheduler.workload.api.dto.UpdateWorkloadRequest;
import com.yhj.scheduler.workload.api.dto.WorkloadResponse;

/**
 * 工作负载服务远程调用客户端接口
 */
public interface WorkloadServiceClient {

    /**
     * 创建工作负载
     *
     * @param request 创建请求
     * @return API响应
     */
    ApiResponse<WorkloadResponse> createWorkload(CreateWorkloadRequest request);

    /**
     * 根据ID查询工作负载
     *
     * @param workloadId 工作负载ID
     * @return API响应
     */
    ApiResponse<WorkloadResponse> getWorkloadById(String workloadId);

    /**
     * 分页查询工作负载列表
     *
     * @param page 页码
     * @param size 每页大小
     * @param status 状态过滤(可选)
     * @return API响应
     */
    ApiResponse<PageResponse<WorkloadResponse>> listWorkloads(int page, int size, String status);

    /**
     * 更新工作负载
     *
     * @param workloadId 工作负载ID
     * @param request 更新请求
     * @return API响应
     */
    ApiResponse<WorkloadResponse> updateWorkload(String workloadId, UpdateWorkloadRequest request);

    /**
     * 删除工作负载
     *
     * @param workloadId 工作负载ID
     * @return API响应
     */
    ApiResponse<Void> deleteWorkload(String workloadId);

    /**
     * 更新工作负载状态
     *
     * @param workloadId 工作负载ID
     * @param status 新状态
     * @return API响应
     */
    ApiResponse<Void> updateStatus(String workloadId, String status);
}