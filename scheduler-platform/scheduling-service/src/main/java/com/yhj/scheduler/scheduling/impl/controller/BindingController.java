package com.yhj.scheduler.scheduling.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.enums.BindingStatus;
import com.yhj.scheduler.scheduling.impl.entity.BindingEntity;
import com.yhj.scheduler.scheduling.impl.service.BindingServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Binding Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/bindings")
@RequiredArgsConstructor
public class BindingController {

    private final BindingServiceImpl bindingService;

    /**
     * Create a new binding
     */
    @PostMapping
    public ResponseEntity<ApiResponse<BindingEntity>> create(@RequestBody BindingEntity binding) {
        log.info("Received create binding request");
        BindingEntity created = bindingService.create(binding);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get binding by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BindingEntity>> getById(@PathVariable String id) {
        log.info("Received get binding request for id: {}", id);
        return bindingService.findById(id)
            .map(b -> ResponseEntity.ok(ApiResponse.success(b)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get binding by workload ID
     */
    @GetMapping("/workload/{workloadId}")
    public ResponseEntity<ApiResponse<BindingEntity>> getByWorkloadId(@PathVariable String workloadId) {
        log.info("Received get binding request for workload id: {}", workloadId);
        return bindingService.findByWorkloadId(workloadId)
            .map(b -> ResponseEntity.ok(ApiResponse.success(b)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all bindings
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<BindingEntity>>> listAll() {
        log.info("Received list all bindings request");
        List<BindingEntity> bindings = bindingService.findAll();
        return ResponseEntity.ok(ApiResponse.success(bindings));
    }

    /**
     * List bindings with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<BindingEntity>>> listPage(Pageable pageable) {
        log.info("Received list bindings page request");
        Page<BindingEntity> bindings = bindingService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(bindings));
    }

    /**
     * Find bindings by node ID
     */
    @GetMapping("/node/{nodeId}")
    public ResponseEntity<ApiResponse<List<BindingEntity>>> findByNodeId(@PathVariable String nodeId) {
        log.info("Received find bindings by node id request: {}", nodeId);
        List<BindingEntity> bindings = bindingService.findByNodeId(nodeId);
        return ResponseEntity.ok(ApiResponse.success(bindings));
    }

    /**
     * Find bindings by zone ID
     */
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<ApiResponse<List<BindingEntity>>> findByZoneId(@PathVariable String zoneId) {
        log.info("Received find bindings by zone id request: {}", zoneId);
        List<BindingEntity> bindings = bindingService.findByZoneId(zoneId);
        return ResponseEntity.ok(ApiResponse.success(bindings));
    }

    /**
     * Find bindings by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<BindingEntity>>> findByStatus(@PathVariable BindingStatus status) {
        log.info("Received find bindings by status request: {}", status);
        List<BindingEntity> bindings = bindingService.findByStatus(status);
        return ResponseEntity.ok(ApiResponse.success(bindings));
    }

    /**
     * Update binding
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BindingEntity>> update(
            @PathVariable String id,
            @RequestBody BindingEntity binding) {
        log.info("Received update binding request for id: {}", id);
        BindingEntity updated = bindingService.update(id, binding);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete binding
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete binding request for id: {}", id);
        bindingService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}