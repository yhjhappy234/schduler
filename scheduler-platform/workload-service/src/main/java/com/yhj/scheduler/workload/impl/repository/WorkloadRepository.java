package com.yhj.scheduler.workload.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.common.enums.WorkloadStatus;
import com.yhj.scheduler.workload.impl.entity.WorkloadEntity;

import java.util.List;

/**
 * Workload Repository
 */
public interface WorkloadRepository extends BaseRepository<WorkloadEntity, String> {

    /**
     * Find all workloads by status
     */
    List<WorkloadEntity> findByStatus(WorkloadStatus status);

    /**
     * Find all workloads by status in
     */
    List<WorkloadEntity> findByStatusIn(List<WorkloadStatus> statuses);
}