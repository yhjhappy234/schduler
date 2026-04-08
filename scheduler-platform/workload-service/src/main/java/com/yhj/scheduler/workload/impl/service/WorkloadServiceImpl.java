package com.yhj.scheduler.workload.impl.service;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.enums.WorkloadStatus;
import com.yhj.scheduler.workload.impl.entity.WorkloadEntity;
import com.yhj.scheduler.workload.impl.mapper.WorkloadMapper;
import com.yhj.scheduler.workload.impl.repository.WorkloadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Workload Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WorkloadServiceImpl {

    private final WorkloadRepository workloadRepository;
    private final WorkloadMapper workloadMapper;

    /**
     * Create a new workload
     */
    @Transactional
    public WorkloadEntity create(WorkloadEntity workload) {
        log.info("Creating workload with type: {}", workload.getType());
        return workloadRepository.save(workload);
    }

    /**
     * Find workload by ID
     */
    @Transactional(readOnly = true)
    public Optional<WorkloadEntity> findById(String id) {
        log.debug("Finding workload by id: {}", id);
        return workloadRepository.findById(id);
    }

    /**
     * Find all workloads
     */
    @Transactional(readOnly = true)
    public List<WorkloadEntity> findAll() {
        log.debug("Finding all workloads");
        return workloadRepository.findAll();
    }

    /**
     * Find workloads with pagination
     */
    @Transactional(readOnly = true)
    public Page<WorkloadEntity> findAll(Pageable pageable) {
        log.debug("Finding workloads with pagination: {}", pageable);
        return workloadRepository.findAll(pageable);
    }

    /**
     * Find workloads by status
     */
    @Transactional(readOnly = true)
    public List<WorkloadEntity> findByStatus(WorkloadStatus status) {
        log.debug("Finding workloads by status: {}", status);
        return workloadRepository.findByStatus(status);
    }

    /**
     * Update workload
     */
    @Transactional
    public WorkloadEntity update(String id, WorkloadEntity workload) {
        log.info("Updating workload with id: {}", id);
        return workloadRepository.findById(id)
            .map(existing -> {
                workloadMapper.updateEntityFromDto(workload, existing);
                return workloadRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Workload not found: " + id));
    }

    /**
     * Delete workload by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting workload with id: {}", id);
        workloadRepository.deleteById(id);
    }

    /**
     * Check if workload exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return workloadRepository.existsById(id);
    }
}