package com.yhj.scheduler.admin.impl.controller;

import com.yhj.scheduler.admin.impl.entity.ScoringWeightsEntity;
import com.yhj.scheduler.admin.impl.service.ScoringWeightsServiceImpl;
import com.yhj.scheduler.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Scoring Weights Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/admin/scoring-weights")
@RequiredArgsConstructor
public class ScoringWeightsController {

    private final ScoringWeightsServiceImpl scoringWeightsService;

    /**
     * Create a new scoring weights configuration
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ScoringWeightsEntity>> create(@RequestBody ScoringWeightsEntity weights) {
        log.info("Received create scoring weights request");
        ScoringWeightsEntity created = scoringWeightsService.create(weights);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get scoring weights by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ScoringWeightsEntity>> getById(@PathVariable String id) {
        log.info("Received get scoring weights request for id: {}", id);
        return scoringWeightsService.findById(id)
            .map(w -> ResponseEntity.ok(ApiResponse.success(w)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get scoring weights by name
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<ScoringWeightsEntity>> getByName(@PathVariable String name) {
        log.info("Received get scoring weights request for name: {}", name);
        return scoringWeightsService.findByName(name)
            .map(w -> ResponseEntity.ok(ApiResponse.success(w)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all scoring weights
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ScoringWeightsEntity>>> listAll() {
        log.info("Received list all scoring weights request");
        List<ScoringWeightsEntity> weights = scoringWeightsService.findAll();
        return ResponseEntity.ok(ApiResponse.success(weights));
    }

    /**
     * List scoring weights with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<ScoringWeightsEntity>>> listPage(Pageable pageable) {
        log.info("Received list scoring weights page request");
        Page<ScoringWeightsEntity> weights = scoringWeightsService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(weights));
    }

    /**
     * Find scoring weights by active status
     */
    @GetMapping("/active/{isActive}")
    public ResponseEntity<ApiResponse<List<ScoringWeightsEntity>>> findByIsActive(@PathVariable Boolean isActive) {
        log.info("Received find scoring weights by active request: {}", isActive);
        List<ScoringWeightsEntity> weights = scoringWeightsService.findByIsActive(isActive);
        return ResponseEntity.ok(ApiResponse.success(weights));
    }

    /**
     * Find active scoring weights by workload type
     */
    @GetMapping("/active/workload-type/{workloadType}")
    public ResponseEntity<ApiResponse<ScoringWeightsEntity>> findActiveByWorkloadType(@PathVariable String workloadType) {
        log.info("Received find active scoring weights for workload type request: {}", workloadType);
        return scoringWeightsService.findActiveByWorkloadType(workloadType)
            .map(w -> ResponseEntity.ok(ApiResponse.success(w)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Update scoring weights
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ScoringWeightsEntity>> update(
            @PathVariable String id,
            @RequestBody ScoringWeightsEntity weights) {
        log.info("Received update scoring weights request for id: {}", id);
        ScoringWeightsEntity updated = scoringWeightsService.update(id, weights);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete scoring weights
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete scoring weights request for id: {}", id);
        scoringWeightsService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}