package com.yhj.scheduler.gateway.api;

import com.yhj.scheduler.gateway.api.dto.SubmitWorkloadRequest;
import com.yhj.scheduler.gateway.api.dto.SubmitWorkloadResponse;
import com.yhj.scheduler.gateway.api.dto.ZoneCapacityQueryResponse;

import java.util.List;

/**
 * Gateway服务接口
 */
public interface GatewayService {

    /**
     * 提交工作负载调度请求
     *
     * @param request 提交请求
     * @return 提交响应
     */
    SubmitWorkloadResponse submitWorkload(SubmitWorkloadRequest request);

    /**
     * 查询所有Zone容量
     *
     * @return Zone容量列表
     */
    List<ZoneCapacityQueryResponse> queryAllZoneCapacity();

    /**
     * 查询指定Zone容量
     *
     * @param zoneId Zone ID
     * @return Zone容量响应
     */
    ZoneCapacityQueryResponse queryZoneCapacity(String zoneId);

    /**
     * 检查调度健康状态
     *
     * @return 是否健康
     */
    boolean checkHealth();
}