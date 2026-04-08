package com.yhj.scheduler.workload.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.enums.WorkloadStatus;
import com.yhj.scheduler.workload.impl.entity.WorkloadEntity;
import com.yhj.scheduler.workload.impl.service.WorkloadServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Workload Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/workloads")
@RequiredArgsConstructor
public class WorkloadController {

    private final WorkloadServiceImpl workloadService;

    /**
     * Create a new workload
     */
    @PostMapping
    public ResponseEntity<ApiResponse<WorkloadEntity>> create(@RequestBody WorkloadEntity workload) {
        log.info("Received create workload request");
        WorkloadEntity created = workloadService.create(workload);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get workload by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkloadEntity>> getById(@PathVariable String id) {
        log.info("Received get workload request for id: {}", id);
        return workloadService.findById(id)
            .map(w -> ResponseEntity.ok(ApiResponse.success(w)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all workloads
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkloadEntity>>> listAll() {
        log.info("Received list all workloads request");
        List<WorkloadEntity> workloads = workloadService.findAll();
        return ResponseEntity.ok(ApiResponse.success(workloads));
    }

    /**
     * List workloads with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<WorkloadEntity>>> listPage(Pageable pageable) {
        log.info("Received list workloads page request");
        Page<WorkloadEntity> workloads = workloadService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(workloads));
    }

    /**
     * Find workloads by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<WorkloadEntity>>> findByStatus(@PathVariable WorkloadStatus status) {
        log.info("Received find workloads by status request: {}", status);
        List<WorkloadEntity> workloads = workloadService.findByStatus(status);
        return ResponseEntity.ok(ApiResponse.success(workloads));
    }

    /**
     * Update workload
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkloadEntity>> update(
            @PathVariable String id,
            @RequestBody WorkloadEntity workload) {
        log.info("Received update workload request for id: {}", id);
        WorkloadEntity updated = workloadService.update(id, workload);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete workload
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete workload request for id: {}", id);
        workloadService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}