package com.yhj.scheduler.admin.impl.service;

import com.yhj.scheduler.admin.impl.entity.ScoringWeightsEntity;
import com.yhj.scheduler.admin.impl.mapper.ScoringWeightsMapper;
import com.yhj.scheduler.admin.impl.repository.ScoringWeightsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Scoring Weights Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ScoringWeightsServiceImpl {

    private final ScoringWeightsRepository scoringWeightsRepository;
    private final ScoringWeightsMapper scoringWeightsMapper;

    /**
     * Create a new scoring weights configuration
     */
    @Transactional
    public ScoringWeightsEntity create(ScoringWeightsEntity weights) {
        log.info("Creating scoring weights: {}", weights.getName());
        return scoringWeightsRepository.save(weights);
    }

    /**
     * Find scoring weights by ID
     */
    @Transactional(readOnly = true)
    public Optional<ScoringWeightsEntity> findById(String id) {
        log.debug("Finding scoring weights by id: {}", id);
        return scoringWeightsRepository.findById(id);
    }

    /**
     * Find scoring weights by name
     */
    @Transactional(readOnly = true)
    public Optional<ScoringWeightsEntity> findByName(String name) {
        log.debug("Finding scoring weights by name: {}", name);
        return scoringWeightsRepository.findByName(name);
    }

    /**
     * Find all scoring weights
     */
    @Transactional(readOnly = true)
    public List<ScoringWeightsEntity> findAll() {
        log.debug("Finding all scoring weights");
        return scoringWeightsRepository.findAll();
    }

    /**
     * Find scoring weights with pagination
     */
    @Transactional(readOnly = true)
    public Page<ScoringWeightsEntity> findAll(Pageable pageable) {
        log.debug("Finding scoring weights with pagination: {}", pageable);
        return scoringWeightsRepository.findAll(pageable);
    }

    /**
     * Find all active scoring weights
     */
    @Transactional(readOnly = true)
    public List<ScoringWeightsEntity> findByIsActive(Boolean isActive) {
        log.debug("Finding scoring weights by isActive: {}", isActive);
        return scoringWeightsRepository.findByIsActive(isActive);
    }

    /**
     * Find active scoring weights by workload type
     */
    @Transactional(readOnly = true)
    public Optional<ScoringWeightsEntity> findActiveByWorkloadType(String workloadType) {
        log.debug("Finding active scoring weights for workload type: {}", workloadType);
        return scoringWeightsRepository.findByIsActiveAndWorkloadType(true, workloadType);
    }

    /**
     * Update scoring weights
     */
    @Transactional
    public ScoringWeightsEntity update(String id, ScoringWeightsEntity weights) {
        log.info("Updating scoring weights with id: {}", id);
        return scoringWeightsRepository.findById(id)
            .map(existing -> {
                scoringWeightsMapper.updateEntityFromDto(weights, existing);
                return scoringWeightsRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Scoring weights not found: " + id));
    }

    /**
     * Delete scoring weights by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting scoring weights with id: {}", id);
        scoringWeightsRepository.deleteById(id);
    }

    /**
     * Check if scoring weights exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return scoringWeightsRepository.existsById(id);
    }

    /**
     * Check if weights exists by name
     */
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return scoringWeightsRepository.existsByName(name);
    }
}