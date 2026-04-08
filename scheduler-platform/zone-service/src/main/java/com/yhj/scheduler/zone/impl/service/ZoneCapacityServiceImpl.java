package com.yhj.scheduler.zone.impl.service;

import com.yhj.scheduler.common.enums.ZoneStatus;
import com.yhj.scheduler.zone.impl.entity.ZoneCapacityEntity;
import com.yhj.scheduler.zone.impl.mapper.ZoneCapacityMapper;
import com.yhj.scheduler.zone.impl.repository.ZoneCapacityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Zone Capacity Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ZoneCapacityServiceImpl {

    private final ZoneCapacityRepository zoneCapacityRepository;
    private final ZoneCapacityMapper zoneCapacityMapper;

    /**
     * Create a new zone capacity
     */
    @Transactional
    public ZoneCapacityEntity create(ZoneCapacityEntity zoneCapacity) {
        log.info("Creating zone capacity for zone: {}", zoneCapacity.getZoneId());
        return zoneCapacityRepository.save(zoneCapacity);
    }

    /**
     * Find zone capacity by ID
     */
    @Transactional(readOnly = true)
    public Optional<ZoneCapacityEntity> findById(String id) {
        log.debug("Finding zone capacity by id: {}", id);
        return zoneCapacityRepository.findById(id);
    }

    /**
     * Find zone capacity by zone ID
     */
    @Transactional(readOnly = true)
    public Optional<ZoneCapacityEntity> findByZoneId(String zoneId) {
        log.debug("Finding zone capacity by zone id: {}", zoneId);
        return zoneCapacityRepository.findByZoneId(zoneId);
    }

    /**
     * Find all zone capacities
     */
    @Transactional(readOnly = true)
    public List<ZoneCapacityEntity> findAll() {
        log.debug("Finding all zone capacities");
        return zoneCapacityRepository.findAll();
    }

    /**
     * Find zone capacities with pagination
     */
    @Transactional(readOnly = true)
    public Page<ZoneCapacityEntity> findAll(Pageable pageable) {
        log.debug("Finding zone capacities with pagination: {}", pageable);
        return zoneCapacityRepository.findAll(pageable);
    }

    /**
     * Find zone capacities by status
     */
    @Transactional(readOnly = true)
    public List<ZoneCapacityEntity> findByStatus(ZoneStatus status) {
        log.debug("Finding zone capacities by status: {}", status);
        return zoneCapacityRepository.findByStatus(status);
    }

    /**
     * Update zone capacity
     */
    @Transactional
    public ZoneCapacityEntity update(String id, ZoneCapacityEntity zoneCapacity) {
        log.info("Updating zone capacity with id: {}", id);
        return zoneCapacityRepository.findById(id)
            .map(existing -> {
                zoneCapacityMapper.updateEntityFromDto(zoneCapacity, existing);
                return zoneCapacityRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Zone capacity not found: " + id));
    }

    /**
     * Delete zone capacity by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting zone capacity with id: {}", id);
        zoneCapacityRepository.deleteById(id);
    }

    /**
     * Check if zone capacity exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return zoneCapacityRepository.existsById(id);
    }

    /**
     * Check if zone exists by zone ID
     */
    @Transactional(readOnly = true)
    public boolean existsByZoneId(String zoneId) {
        return zoneCapacityRepository.existsByZoneId(zoneId);
    }
}