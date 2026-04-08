package com.yhj.scheduler.scaler.impl.service;

import com.yhj.scheduler.scaler.impl.entity.ScalePolicyEntity;
import com.yhj.scheduler.scaler.impl.mapper.ScalePolicyMapper;
import com.yhj.scheduler.scaler.impl.repository.ScalePolicyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Scale Policy Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ScalePolicyServiceImpl {

    private final ScalePolicyRepository scalePolicyRepository;
    private final ScalePolicyMapper scalePolicyMapper;

    /**
     * Create a new scale policy
     */
    @Transactional
    public ScalePolicyEntity create(ScalePolicyEntity policy) {
        log.info("Creating scale policy for zone: {}", policy.getZoneId());
        return scalePolicyRepository.save(policy);
    }

    /**
     * Find scale policy by ID
     */
    @Transactional(readOnly = true)
    public Optional<ScalePolicyEntity> findById(String id) {
        log.debug("Finding scale policy by id: {}", id);
        return scalePolicyRepository.findById(id);
    }

    /**
     * Find scale policy by zone ID
     */
    @Transactional(readOnly = true)
    public Optional<ScalePolicyEntity> findByZoneId(String zoneId) {
        log.debug("Finding scale policy by zone id: {}", zoneId);
        return scalePolicyRepository.findByZoneId(zoneId);
    }

    /**
     * Find all scale policies
     */
    @Transactional(readOnly = true)
    public List<ScalePolicyEntity> findAll() {
        log.debug("Finding all scale policies");
        return scalePolicyRepository.findAll();
    }

    /**
     * Find scale policies with pagination
     */
    @Transactional(readOnly = true)
    public Page<ScalePolicyEntity> findAll(Pageable pageable) {
        log.debug("Finding scale policies with pagination: {}", pageable);
        return scalePolicyRepository.findAll(pageable);
    }

    /**
     * Find all enabled scale policies
     */
    @Transactional(readOnly = true)
    public List<ScalePolicyEntity> findByEnabled(Boolean enabled) {
        log.debug("Finding scale policies by enabled: {}", enabled);
        return scalePolicyRepository.findByEnabled(enabled);
    }

    /**
     * Update scale policy
     */
    @Transactional
    public ScalePolicyEntity update(String id, ScalePolicyEntity policy) {
        log.info("Updating scale policy with id: {}", id);
        return scalePolicyRepository.findById(id)
            .map(existing -> {
                scalePolicyMapper.updateEntityFromDto(policy, existing);
                return scalePolicyRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Scale policy not found: " + id));
    }

    /**
     * Delete scale policy by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting scale policy with id: {}", id);
        scalePolicyRepository.deleteById(id);
    }

    /**
     * Check if scale policy exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return scalePolicyRepository.existsById(id);
    }

    /**
     * Check if policy exists by zone ID
     */
    @Transactional(readOnly = true)
    public boolean existsByZoneId(String zoneId) {
        return scalePolicyRepository.existsByZoneId(zoneId);
    }
}