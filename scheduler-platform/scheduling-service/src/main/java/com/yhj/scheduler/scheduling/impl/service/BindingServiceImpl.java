package com.yhj.scheduler.scheduling.impl.service;

import com.yhj.scheduler.common.enums.BindingStatus;
import com.yhj.scheduler.scheduling.impl.entity.BindingEntity;
import com.yhj.scheduler.scheduling.impl.mapper.BindingMapper;
import com.yhj.scheduler.scheduling.impl.repository.BindingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Binding Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BindingServiceImpl {

    private final BindingRepository bindingRepository;
    private final BindingMapper bindingMapper;

    /**
     * Create a new binding
     */
    @Transactional
    public BindingEntity create(BindingEntity binding) {
        log.info("Creating binding for workload: {} on node: {}", binding.getWorkloadId(), binding.getNodeId());
        return bindingRepository.save(binding);
    }

    /**
     * Find binding by ID
     */
    @Transactional(readOnly = true)
    public Optional<BindingEntity> findById(String id) {
        log.debug("Finding binding by id: {}", id);
        return bindingRepository.findById(id);
    }

    /**
     * Find binding by workload ID
     */
    @Transactional(readOnly = true)
    public Optional<BindingEntity> findByWorkloadId(String workloadId) {
        log.debug("Finding binding by workload id: {}", workloadId);
        return bindingRepository.findByWorkloadId(workloadId);
    }

    /**
     * Find all bindings
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findAll() {
        log.debug("Finding all bindings");
        return bindingRepository.findAll();
    }

    /**
     * Find bindings with pagination
     */
    @Transactional(readOnly = true)
    public Page<BindingEntity> findAll(Pageable pageable) {
        log.debug("Finding bindings with pagination: {}", pageable);
        return bindingRepository.findAll(pageable);
    }

    /**
     * Find bindings by node ID
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findByNodeId(String nodeId) {
        log.debug("Finding bindings by node id: {}", nodeId);
        return bindingRepository.findByNodeId(nodeId);
    }

    /**
     * Find bindings by zone ID
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findByZoneId(String zoneId) {
        log.debug("Finding bindings by zone id: {}", zoneId);
        return bindingRepository.findByZoneId(zoneId);
    }

    /**
     * Find bindings by status
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findByStatus(BindingStatus status) {
        log.debug("Finding bindings by status: {}", status);
        return bindingRepository.findByStatus(status);
    }

    /**
     * Find bindings by node ID and status
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findByNodeIdAndStatus(String nodeId, BindingStatus status) {
        log.debug("Finding bindings by node id: {} and status: {}", nodeId, status);
        return bindingRepository.findByNodeIdAndStatus(nodeId, status);
    }

    /**
     * Find bindings by zone ID and status
     */
    @Transactional(readOnly = true)
    public List<BindingEntity> findByZoneIdAndStatus(String zoneId, BindingStatus status) {
        log.debug("Finding bindings by zone id: {} and status: {}", zoneId, status);
        return bindingRepository.findByZoneIdAndStatus(zoneId, status);
    }

    /**
     * Update binding
     */
    @Transactional
    public BindingEntity update(String id, BindingEntity binding) {
        log.info("Updating binding with id: {}", id);
        return bindingRepository.findById(id)
            .map(existing -> {
                bindingMapper.updateEntityFromDto(binding, existing);
                return bindingRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Binding not found: " + id));
    }

    /**
     * Delete binding by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting binding with id: {}", id);
        bindingRepository.deleteById(id);
    }

    /**
     * Check if binding exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return bindingRepository.existsById(id);
    }
}