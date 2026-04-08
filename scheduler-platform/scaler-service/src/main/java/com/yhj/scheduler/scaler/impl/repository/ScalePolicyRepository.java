package com.yhj.scheduler.scaler.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.scaler.impl.entity.ScalePolicyEntity;

import java.util.List;
import java.util.Optional;

/**
 * Scale Policy Repository
 */
public interface ScalePolicyRepository extends BaseRepository<ScalePolicyEntity, String> {

    /**
     * Find scale policy by zone ID
     */
    Optional<ScalePolicyEntity> findByZoneId(String zoneId);

    /**
     * Find all enabled scale policies
     */
    List<ScalePolicyEntity> findByEnabled(Boolean enabled);

    /**
     * Check if policy exists by zone ID
     */
    boolean existsByZoneId(String zoneId);
}