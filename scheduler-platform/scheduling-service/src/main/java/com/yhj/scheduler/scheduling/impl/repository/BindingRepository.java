package com.yhj.scheduler.scheduling.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.common.enums.BindingStatus;
import com.yhj.scheduler.scheduling.impl.entity.BindingEntity;

import java.util.List;
import java.util.Optional;

/**
 * Binding Repository
 */
public interface BindingRepository extends BaseRepository<BindingEntity, String> {

    /**
     * Find binding by workload ID
     */
    Optional<BindingEntity> findByWorkloadId(String workloadId);

    /**
     * Find all bindings by node ID
     */
    List<BindingEntity> findByNodeId(String nodeId);

    /**
     * Find all bindings by zone ID
     */
    List<BindingEntity> findByZoneId(String zoneId);

    /**
     * Find all bindings by status
     */
    List<BindingEntity> findByStatus(BindingStatus status);

    /**
     * Find all bindings by node ID and status
     */
    List<BindingEntity> findByNodeIdAndStatus(String nodeId, BindingStatus status);

    /**
     * Find all bindings by zone ID and status
     */
    List<BindingEntity> findByZoneIdAndStatus(String zoneId, BindingStatus status);
}