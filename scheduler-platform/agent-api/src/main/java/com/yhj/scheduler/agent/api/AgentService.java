package com.yhj.scheduler.agent.api;

import com.yhj.scheduler.agent.api.dto.HeartbeatRequest;
import com.yhj.scheduler.agent.api.dto.NodeStatusPushRequest;
import com.yhj.scheduler.agent.api.dto.ResourceUpdateRequest;
import com.yhj.scheduler.agent.api.dto.AgentResponse;

/**
 * Agent服务接口
 */
public interface AgentService {

    /**
     * 处理心跳
     *
     * @param nodeId 节点ID
     * @param request 心跳请求
     * @return Agent响应
     */
    AgentResponse handleHeartbeat(String nodeId, HeartbeatRequest request);

    /**
     * 处理节点状态推送
     *
     * @param nodeId 节点ID
     * @param request 状态推送请求
     * @return Agent响应
     */
    AgentResponse handleStatusPush(String nodeId, NodeStatusPushRequest request);

    /**
     * 处理资源更新推送
     *
     * @param nodeId 节点ID
     * @param request 资源更新请求
     * @return Agent响应
     */
    AgentResponse handleResourceUpdate(String nodeId, ResourceUpdateRequest request);

    /**
     * 处理Agent重连
     *
     * @param nodeId 节点ID
     * @return Agent响应
     */
    AgentResponse handleReconnect(String nodeId);

    /**
     * 检查节点心跳超时
     *
     * @param nodeId 节点ID
     * @return 是否超时
     */
    boolean checkHeartbeatTimeout(String nodeId);
}