package com.yhj.scheduler.scaler.api.client;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.scaler.api.dto.CreateScalePolicyRequest;
import com.yhj.scheduler.scaler.api.dto.ScalePolicyResponse;
import com.yhj.scheduler.scaler.api.dto.ScaleEventResponse;
import com.yhj.scheduler.scaler.api.dto.ScaleUpRequest;
import com.yhj.scheduler.scaler.api.dto.ScaleDownRequest;
import com.yhj.scheduler.scaler.api.dto.ScaleOperationResponse;

/**
 * 扩缩容服务远程调用客户端接口
 */
public interface ScalerServiceClient {

    /**
     * 创建扩缩容策略
     *
     * @param request 创建请求
     * @return API响应
     */
    ApiResponse<ScalePolicyResponse> createScalePolicy(CreateScalePolicyRequest request);

    /**
     * 根据Zone ID查询扩缩容策略
     *
     * @param zoneId Zone ID
     * @return API响应
     */
    ApiResponse<ScalePolicyResponse> getScalePolicyByZoneId(String zoneId);

    /**
     * 分页查询扩缩容策略列表
     *
     * @param page 页码
     * @param size 每页大小
     * @return API响应
     */
    ApiResponse<PageResponse<ScalePolicyResponse>> listScalePolicies(int page, int size);

    /**
     * 更新扩缩容策略
     *
     * @param zoneId Zone ID
     * @param request 创建请求(用于更新)
     * @return API响应
     */
    ApiResponse<ScalePolicyResponse> updateScalePolicy(String zoneId, CreateScalePolicyRequest request);

    /**
     * 启用/禁用扩缩容策略
     *
     * @param zoneId Zone ID
     * @param enabled 是否启用
     * @return API响应
     */
    ApiResponse<ScalePolicyResponse> setScalePolicyEnabled(String zoneId, boolean enabled);

    /**
     * 删除扩缩容策略
     *
     * @param zoneId Zone ID
     * @return API响应
     */
    ApiResponse<Void> deleteScalePolicy(String zoneId);

    /**
     * 手动触发扩容
     *
     * @param zoneId Zone ID
     * @param request 扩容请求
     * @return API响应
     */
    ApiResponse<ScaleOperationResponse> manualScaleUp(String zoneId, ScaleUpRequest request);

    /**
     * 手动触发缩容
     *
     * @param zoneId Zone ID
     * @param request 缩容请求
     * @return API响应
     */
    ApiResponse<ScaleOperationResponse> manualScaleDown(String zoneId, ScaleDownRequest request);

    /**
     * 查询Zone的扩缩容事件历史
     *
     * @param zoneId Zone ID
     * @param page 页码
     * @param size 每页大小
     * @return API响应
     */
    ApiResponse<PageResponse<ScaleEventResponse>> listScaleEvents(String zoneId, int page, int size);

    /**
     * 检查Zone压力并触发自动扩容
     *
     * @param zoneId Zone ID
     * @return API响应
     */
    ApiResponse<Boolean> checkAndTriggerAutoScale(String zoneId);
}