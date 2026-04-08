package com.yhj.scheduler.zone.api;

import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.zone.api.dto.CreateZoneRequest;
import com.yhj.scheduler.zone.api.dto.ZoneCapacityResponse;
import com.yhj.scheduler.zone.api.dto.ZoneResponse;
import com.yhj.scheduler.zone.api.dto.ZoneUtilizationResponse;

/**
 * Zone服务接口
 */
public interface ZoneService {

    /**
     * 创建Zone
     *
     * @param request 创建请求
     * @return Zone响应
     */
    ZoneResponse createZone(CreateZoneRequest request);

    /**
     * 根据ID查询Zone
     *
     * @param zoneId Zone ID
     * @return Zone响应
     */
    ZoneResponse getZoneById(String zoneId);

    /**
     * 查询Zone容量详情
     *
     * @param zoneId Zone ID
     * @return Zone容量响应
     */
    ZoneCapacityResponse getZoneCapacity(String zoneId);

    /**
     * 查询Zone利用率
     *
     * @param zoneId Zone ID
     * @return Zone利用率响应
     */
    ZoneUtilizationResponse getZoneUtilization(String zoneId);

    /**
     * 分页查询Zone列表
     *
     * @param page 页码
     * @param size 每页大小
     * @param status 状态过滤(可选)
     * @return 分页响应
     */
    PageResponse<ZoneResponse> listZones(int page, int size, String status);

    /**
     * 查询所有Zone容量
     *
     * @return Zone容量列表
     */
    PageResponse<ZoneCapacityResponse> listAllZoneCapacity();

    /**
     * 触发Zone排水
     *
     * @param zoneId Zone ID
     * @return Zone响应
     */
    ZoneResponse drainZone(String zoneId);

    /**
     * 恢复Zone状态
     *
     * @param zoneId Zone ID
     * @return Zone响应
     */
    ZoneResponse restoreZone(String zoneId);

    /**
     * 删除Zone
     *
     * @param zoneId Zone ID
     */
    void deleteZone(String zoneId);
}