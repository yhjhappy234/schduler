package com.yhj.scheduler.node.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.common.enums.NodeStatus;
import com.yhj.scheduler.node.impl.entity.NodeEntity;

import java.util.List;

/**
 * Node Repository
 */
public interface NodeRepository extends BaseRepository<NodeEntity, String> {

    /**
     * Find all nodes by zone ID
     */
    List<NodeEntity> findByZoneId(String zoneId);

    /**
     * Find all nodes by status
     */
    List<NodeEntity> findByStatus(NodeStatus status);

    /**
     * Find all nodes by zone ID and status
     */
    List<NodeEntity> findByZoneIdAndStatus(String zoneId, NodeStatus status);

    /**
     * Find all nodes by status in
     */
    List<NodeEntity> findByStatusIn(List<NodeStatus> statuses);
}