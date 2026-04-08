package com.yhj.scheduler.gateway.api.client;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.gateway.api.dto.SubmitWorkloadRequest;
import com.yhj.scheduler.gateway.api.dto.SubmitWorkloadResponse;
import com.yhj.scheduler.gateway.api.dto.ZoneCapacityQueryResponse;

import java.util.List;

/**
 * Gateway服务远程调用客户端接口
 */
public interface GatewayServiceClient {

    /**
     * 提交工作负载调度请求
     *
     * @param request 提交请求
     * @return API响应
     */
    ApiResponse<SubmitWorkloadResponse> submitWorkload(SubmitWorkloadRequest request);

    /**
     * 查询所有Zone容量
     *
     * @return API响应
     */
    ApiResponse<List<ZoneCapacityQueryResponse>> queryAllZoneCapacity();

    /**
     * 查询指定Zone容量
     *
     * @param zoneId Zone ID
     * @return API响应
     */
    ApiResponse<ZoneCapacityQueryResponse> queryZoneCapacity(String zoneId);

    /**
     * 检查调度健康状态
     *
     * @return API响应
     */
    ApiResponse<Boolean> checkHealth();
}