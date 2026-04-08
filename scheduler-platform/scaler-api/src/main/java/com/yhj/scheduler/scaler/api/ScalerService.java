package com.yhj.scheduler.scaler.api;

import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.scaler.api.dto.CreateScalePolicyRequest;
import com.yhj.scheduler.scaler.api.dto.ScalePolicyResponse;
import com.yhj.scheduler.scaler.api.dto.ScaleEventResponse;
import com.yhj.scheduler.scaler.api.dto.ScaleUpRequest;
import com.yhj.scheduler.scaler.api.dto.ScaleDownRequest;
import com.yhj.scheduler.scaler.api.dto.ScaleOperationResponse;

/**
 * 扩缩容服务接口
 */
public interface ScalerService {

    /**
     * 创建扩缩容策略
     *
     * @param request 创建请求
     * @return 扩缩容策略响应
     */
    ScalePolicyResponse createScalePolicy(CreateScalePolicyRequest request);

    /**
     * 根据Zone ID查询扩缩容策略
     *
     * @param zoneId Zone ID
     * @return 扩缩容策略响应
     */
    ScalePolicyResponse getScalePolicyByZoneId(String zoneId);

    /**
     * 分页查询扩缩容策略列表
     *
     * @param page 页码
     * @param size 每页大小
     * @return 分页响应
     */
    PageResponse<ScalePolicyResponse> listScalePolicies(int page, int size);

    /**
     * 更新扩缩容策略
     *
     * @param zoneId Zone ID
     * @param request 创建请求(用于更新)
     * @return 扩缩容策略响应
     */
    ScalePolicyResponse updateScalePolicy(String zoneId, CreateScalePolicyRequest request);

    /**
     * 启用/禁用扩缩容策略
     *
     * @param zoneId Zone ID
     * @param enabled 是否启用
     * @return 扩缩容策略响应
     */
    ScalePolicyResponse setScalePolicyEnabled(String zoneId, boolean enabled);

    /**
     * 删除扩缩容策略
     *
     * @param zoneId Zone ID
     */
    void deleteScalePolicy(String zoneId);

    /**
     * 手动触发扩容
     *
     * @param zoneId Zone ID
     * @param request 扩容请求
     * @return 扩缩容操作响应
     */
    ScaleOperationResponse manualScaleUp(String zoneId, ScaleUpRequest request);

    /**
     * 手动触发缩容
     *
     * @param zoneId Zone ID
     * @param request 缩容请求
     * @return 扩缩容操作响应
     */
    ScaleOperationResponse manualScaleDown(String zoneId, ScaleDownRequest request);

    /**
     * 查询Zone的扩缩容事件历史
     *
     * @param zoneId Zone ID
     * @param page 页码
     * @param size 每页大小
     * @return 分页响应
     */
    PageResponse<ScaleEventResponse> listScaleEvents(String zoneId, int page, int size);

    /**
     * 检查Zone压力并触发自动扩容
     *
     * @param zoneId Zone ID
     * @return 是否触发了扩容
     */
    boolean checkAndTriggerAutoScale(String zoneId);
}