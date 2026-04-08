package com.yhj.scheduler.aggregator.impl.controller;

import com.yhj.scheduler.aggregator.impl.entity.AggregatedMetricEntity;
import com.yhj.scheduler.aggregator.impl.service.AggregatedMetricServiceImpl;
import com.yhj.scheduler.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Aggregated Metric Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/metrics")
@RequiredArgsConstructor
public class AggregatedMetricController {

    private final AggregatedMetricServiceImpl aggregatedMetricService;

    /**
     * Create a new aggregated metric
     */
    @PostMapping
    public ResponseEntity<ApiResponse<AggregatedMetricEntity>> create(@RequestBody AggregatedMetricEntity metric) {
        log.info("Received create aggregated metric request");
        AggregatedMetricEntity created = aggregatedMetricService.create(metric);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get aggregated metric by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AggregatedMetricEntity>> getById(@PathVariable String id) {
        log.info("Received get aggregated metric request for id: {}", id);
        return aggregatedMetricService.findById(id)
            .map(m -> ResponseEntity.ok(ApiResponse.success(m)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all aggregated metrics
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> listAll() {
        log.info("Received list all aggregated metrics request");
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findAll();
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * List aggregated metrics with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<AggregatedMetricEntity>>> listPage(Pageable pageable) {
        log.info("Received list aggregated metrics page request");
        Page<AggregatedMetricEntity> metrics = aggregatedMetricService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Find metrics by metric type
     */
    @GetMapping("/type/{metricType}")
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> findByMetricType(@PathVariable String metricType) {
        log.info("Received find metrics by type request: {}", metricType);
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findByMetricType(metricType);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Find metrics by zone ID
     */
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> findByZoneId(@PathVariable String zoneId) {
        log.info("Received find metrics by zone id request: {}", zoneId);
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findByZoneId(zoneId);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Find metrics by metric type and zone ID
     */
    @GetMapping("/type/{metricType}/zone/{zoneId}")
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> findByMetricTypeAndZoneId(
            @PathVariable String metricType, @PathVariable String zoneId) {
        log.info("Received find metrics by type: {} and zone: {}", metricType, zoneId);
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findByMetricTypeAndZoneId(metricType, zoneId);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Find metrics by timestamp range
     */
    @GetMapping("/range")
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> findByTimestampRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        log.info("Received find metrics by timestamp range request: {} to {}", start, end);
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findByTimestampBetween(start, end);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Find latest metrics by metric type
     */
    @GetMapping("/latest/{metricType}")
    public ResponseEntity<ApiResponse<List<AggregatedMetricEntity>>> findLatestByMetricType(
            @PathVariable String metricType, @RequestParam(defaultValue = "10") int limit) {
        log.info("Received find latest metrics request for type: {} with limit: {}", metricType, limit);
        List<AggregatedMetricEntity> metrics = aggregatedMetricService.findLatestByMetricType(metricType, limit);
        return ResponseEntity.ok(ApiResponse.success(metrics));
    }

    /**
     * Update aggregated metric
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AggregatedMetricEntity>> update(
            @PathVariable String id,
            @RequestBody AggregatedMetricEntity metric) {
        log.info("Received update aggregated metric request for id: {}", id);
        AggregatedMetricEntity updated = aggregatedMetricService.update(id, metric);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete aggregated metric
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete aggregated metric request for id: {}", id);
        aggregatedMetricService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}