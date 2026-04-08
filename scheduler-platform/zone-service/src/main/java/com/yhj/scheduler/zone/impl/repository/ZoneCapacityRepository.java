package com.yhj.scheduler.zone.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.common.enums.ZoneStatus;
import com.yhj.scheduler.zone.impl.entity.ZoneCapacityEntity;

import java.util.List;
import java.util.Optional;

/**
 * Zone Capacity Repository
 */
public interface ZoneCapacityRepository extends BaseRepository<ZoneCapacityEntity, String> {

    /**
     * Find zone capacity by zone ID
     */
    Optional<ZoneCapacityEntity> findByZoneId(String zoneId);

    /**
     * Find all zones by status
     */
    List<ZoneCapacityEntity> findByStatus(ZoneStatus status);

    /**
     * Check if zone exists by zone ID
     */
    boolean existsByZoneId(String zoneId);
}