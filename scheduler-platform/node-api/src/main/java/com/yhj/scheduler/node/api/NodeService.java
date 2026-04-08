package com.yhj.scheduler.node.api;

import com.yhj.scheduler.common.dto.PageResponse;
import com.yhj.scheduler.node.api.dto.CreateNodeRequest;
import com.yhj.scheduler.node.api.dto.NodeResponse;
import com.yhj.scheduler.node.api.dto.NodeResourceResponse;
import com.yhj.scheduler.node.api.dto.UpdateNodeLabelsRequest;

/**
 * 节点服务接口
 */
public interface NodeService {

    /**
     * 注册节点
     *
     * @param request 注册请求
     * @return 节点响应
     */
    NodeResponse registerNode(CreateNodeRequest request);

    /**
     * 根据ID查询节点
     *
     * @param nodeId 节点ID
     * @return 节点响应
     */
    NodeResponse getNodeById(String nodeId);

    /**
     * 查询节点资源详情
     *
     * @param nodeId 节点ID
     * @return 节点资源响应
     */
    NodeResourceResponse getNodeResources(String nodeId);

    /**
     * 查询Zone下的所有节点
     *
     * @param zoneId Zone ID
     * @param page 页码
     * @param size 每页大小
     * @return 分页响应
     */
    PageResponse<NodeResponse> listNodesByZone(String zoneId, int page, int size);

    /**
     * 分页查询节点列表
     *
     * @param page 页码
     * @param size 每页大小
     * @param status 状态过滤(可选)
     * @return 分页响应
     */
    PageResponse<NodeResponse> listNodes(int page, int size, String status);

    /**
     * 更新节点标签
     *
     * @param nodeId 节点ID
     * @param request 更新请求
     * @return 节点响应
     */
    NodeResponse updateNodeLabels(String nodeId, UpdateNodeLabelsRequest request);

    /**
     * 触发节点排水
     *
     * @param nodeId 节点ID
     * @return 节点响应
     */
    NodeResponse drainNode(String nodeId);

    /**
     * 设置节点维护状态
     *
     * @param nodeId 节点ID
     * @param maintenance 是否维护
     * @return 节点响应
     */
    NodeResponse setMaintenance(String nodeId, boolean maintenance);

    /**
     * 删除节点
     *
     * @param nodeId 节点ID
     */
    void deleteNode(String nodeId);
}