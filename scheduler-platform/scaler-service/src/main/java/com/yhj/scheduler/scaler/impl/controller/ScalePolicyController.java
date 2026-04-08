package com.yhj.scheduler.scaler.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.scaler.impl.entity.ScalePolicyEntity;
import com.yhj.scheduler.scaler.impl.service.ScalePolicyServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Scale Policy Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/scaler/policies")
@RequiredArgsConstructor
public class ScalePolicyController {

    private final ScalePolicyServiceImpl scalePolicyService;

    /**
     * Create a new scale policy
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ScalePolicyEntity>> create(@RequestBody ScalePolicyEntity policy) {
        log.info("Received create scale policy request");
        ScalePolicyEntity created = scalePolicyService.create(policy);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get scale policy by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ScalePolicyEntity>> getById(@PathVariable String id) {
        log.info("Received get scale policy request for id: {}", id);
        return scalePolicyService.findById(id)
            .map(p -> ResponseEntity.ok(ApiResponse.success(p)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get scale policy by zone ID
     */
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<ApiResponse<ScalePolicyEntity>> getByZoneId(@PathVariable String zoneId) {
        log.info("Received get scale policy request for zone id: {}", zoneId);
        return scalePolicyService.findByZoneId(zoneId)
            .map(p -> ResponseEntity.ok(ApiResponse.success(p)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all scale policies
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ScalePolicyEntity>>> listAll() {
        log.info("Received list all scale policies request");
        List<ScalePolicyEntity> policies = scalePolicyService.findAll();
        return ResponseEntity.ok(ApiResponse.success(policies));
    }

    /**
     * List scale policies with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<ScalePolicyEntity>>> listPage(Pageable pageable) {
        log.info("Received list scale policies page request");
        Page<ScalePolicyEntity> policies = scalePolicyService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(policies));
    }

    /**
     * Find scale policies by enabled status
     */
    @GetMapping("/enabled/{enabled}")
    public ResponseEntity<ApiResponse<List<ScalePolicyEntity>>> findByEnabled(@PathVariable Boolean enabled) {
        log.info("Received find scale policies by enabled request: {}", enabled);
        List<ScalePolicyEntity> policies = scalePolicyService.findByEnabled(enabled);
        return ResponseEntity.ok(ApiResponse.success(policies));
    }

    /**
     * Update scale policy
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ScalePolicyEntity>> update(
            @PathVariable String id,
            @RequestBody ScalePolicyEntity policy) {
        log.info("Received update scale policy request for id: {}", id);
        ScalePolicyEntity updated = scalePolicyService.update(id, policy);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete scale policy
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete scale policy request for id: {}", id);
        scalePolicyService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}