package com.yhj.scheduler.admin.impl.repository;

import com.yhj.scheduler.admin.impl.entity.ScoringWeightsEntity;
import com.yhj.scheduler.common.db.repository.BaseRepository;

import java.util.List;
import java.util.Optional;

/**
 * Scoring Weights Repository
 */
public interface ScoringWeightsRepository extends BaseRepository<ScoringWeightsEntity, String> {

    /**
     * Find scoring weights by name
     */
    Optional<ScoringWeightsEntity> findByName(String name);

    /**
     * Find all active scoring weights
     */
    List<ScoringWeightsEntity> findByIsActive(Boolean isActive);

    /**
     * Find active scoring weights by workload type
     */
    Optional<ScoringWeightsEntity> findByIsActiveAndWorkloadType(Boolean isActive, String workloadType);

    /**
     * Check if weights exists by name
     */
    boolean existsByName(String name);
}