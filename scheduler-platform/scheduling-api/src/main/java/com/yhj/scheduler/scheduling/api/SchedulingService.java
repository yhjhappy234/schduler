package com.yhj.scheduler.scheduling.api;

import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.scheduling.api.dto.BindingResponse;
import com.yhj.scheduler.scheduling.api.dto.ConfirmBindingRequest;
import com.yhj.scheduler.scheduling.api.dto.ReleaseBindingRequest;
import com.yhj.scheduler.scheduling.api.dto.ScheduleRequest;
import com.yhj.scheduler.scheduling.api.dto.ScheduleResponse;

/**
 * 调度服务接口
 */
public interface SchedulingService {

    /**
     * 执行调度
     *
     * @param request 调度请求
     * @return 调度响应
     */
    ScheduleResponse schedule(ScheduleRequest request);

    /**
     * 根据绑定ID查询绑定
     *
     * @param bindingId 绑定ID
     * @return 绑定响应
     */
    BindingResponse getBindingById(String bindingId);

    /**
     * 根据工作负载ID查询绑定
     *
     * @param workloadId 工作负载ID
     * @return 绑定响应
     */
    BindingResponse getBindingByWorkloadId(String workloadId);

    /**
     * 查询节点上的所有绑定
     *
     * @param nodeId 节点ID
     * @param page 页码
     * @param size 每页大小
     * @return 分页响应
     */
    PageResponse<BindingResponse> listBindingsByNode(String nodeId, int page, int size);

    /**
     * 查询Zone下的所有绑定
     *
     * @param zoneId Zone ID
     * @param page 页码
     * @param size 每页大小
     * @return 分页响应
     */
    PageResponse<BindingResponse> listBindingsByZone(String zoneId, int page, int size);

    /**
     * 分页查询绑定列表
     *
     * @param page 页码
     * @param size 每页大小
     * @param status 状态过滤(可选)
     * @return 分页响应
     */
    PageResponse<BindingResponse> listBindings(int page, int size, String status);

    /**
     * 确认绑定
     *
     * @param bindingId 绑定ID
     * @param request 确认请求
     * @return 绑定响应
     */
    BindingResponse confirmBinding(String bindingId, ConfirmBindingRequest request);

    /**
     * 释放绑定
     *
     * @param bindingId 绑定ID
     * @param request 释放请求
     * @return 绑定响应
     */
    BindingResponse releaseBinding(String bindingId, ReleaseBindingRequest request);

    /**
     * 标记绑定失败
     *
     * @param bindingId 绑定ID
     * @param reason 失败原因
     * @return 绑定响应
     */
    BindingResponse failBinding(String bindingId, String reason);
}