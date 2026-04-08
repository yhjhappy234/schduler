package com.yhj.scheduler.aggregator.impl.service;

import com.yhj.scheduler.aggregator.impl.entity.AggregatedMetricEntity;
import com.yhj.scheduler.aggregator.impl.mapper.AggregatedMetricMapper;
import com.yhj.scheduler.aggregator.impl.repository.AggregatedMetricRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Aggregated Metric Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AggregatedMetricServiceImpl {

    private final AggregatedMetricRepository aggregatedMetricRepository;
    private final AggregatedMetricMapper aggregatedMetricMapper;

    /**
     * Create a new aggregated metric
     */
    @Transactional
    public AggregatedMetricEntity create(AggregatedMetricEntity metric) {
        log.info("Creating aggregated metric: {} for zone: {}", metric.getMetricType(), metric.getZoneId());
        return aggregatedMetricRepository.save(metric);
    }

    /**
     * Find aggregated metric by ID
     */
    @Transactional(readOnly = true)
    public Optional<AggregatedMetricEntity> findById(String id) {
        log.debug("Finding aggregated metric by id: {}", id);
        return aggregatedMetricRepository.findById(id);
    }

    /**
     * Find all aggregated metrics
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findAll() {
        log.debug("Finding all aggregated metrics");
        return aggregatedMetricRepository.findAll();
    }

    /**
     * Find aggregated metrics with pagination
     */
    @Transactional(readOnly = true)
    public Page<AggregatedMetricEntity> findAll(Pageable pageable) {
        log.debug("Finding aggregated metrics with pagination: {}", pageable);
        return aggregatedMetricRepository.findAll(pageable);
    }

    /**
     * Find metrics by metric type
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findByMetricType(String metricType) {
        log.debug("Finding metrics by type: {}", metricType);
        return aggregatedMetricRepository.findByMetricType(metricType);
    }

    /**
     * Find metrics by zone ID
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findByZoneId(String zoneId) {
        log.debug("Finding metrics by zone id: {}", zoneId);
        return aggregatedMetricRepository.findByZoneId(zoneId);
    }

    /**
     * Find metrics by metric type and zone ID
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findByMetricTypeAndZoneId(String metricType, String zoneId) {
        log.debug("Finding metrics by type: {} and zone id: {}", metricType, zoneId);
        return aggregatedMetricRepository.findByMetricTypeAndZoneId(metricType, zoneId);
    }

    /**
     * Find metrics by timestamp range
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end) {
        log.debug("Finding metrics between {} and {}", start, end);
        return aggregatedMetricRepository.findByTimestampBetween(start, end);
    }

    /**
     * Find metrics by metric type and timestamp range
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findByMetricTypeAndTimestampBetween(
            String metricType, LocalDateTime start, LocalDateTime end) {
        log.debug("Finding metrics of type {} between {} and {}", metricType, start, end);
        return aggregatedMetricRepository.findByMetricTypeAndTimestampBetween(metricType, start, end);
    }

    /**
     * Find latest metrics by metric type
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findLatestByMetricType(String metricType, int limit) {
        log.debug("Finding latest {} metrics of type: {}", limit, metricType);
        return aggregatedMetricRepository.findLatestByMetricType(metricType, limit);
    }

    /**
     * Find latest metrics by metric type and zone ID
     */
    @Transactional(readOnly = true)
    public List<AggregatedMetricEntity> findLatestByMetricTypeAndZoneId(
            String metricType, String zoneId, int limit) {
        log.debug("Finding latest {} metrics of type: {} for zone: {}", limit, metricType, zoneId);
        return aggregatedMetricRepository.findLatestByMetricTypeAndZoneId(metricType, zoneId, limit);
    }

    /**
     * Update aggregated metric
     */
    @Transactional
    public AggregatedMetricEntity update(String id, AggregatedMetricEntity metric) {
        log.info("Updating aggregated metric with id: {}", id);
        return aggregatedMetricRepository.findById(id)
            .map(existing -> {
                aggregatedMetricMapper.updateEntityFromDto(metric, existing);
                return aggregatedMetricRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Aggregated metric not found: " + id));
    }

    /**
     * Delete aggregated metric by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting aggregated metric with id: {}", id);
        aggregatedMetricRepository.deleteById(id);
    }

    /**
     * Check if aggregated metric exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return aggregatedMetricRepository.existsById(id);
    }
}