package com.yhj.scheduler.zone.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.enums.ZoneStatus;
import com.yhj.scheduler.zone.impl.entity.ZoneCapacityEntity;
import com.yhj.scheduler.zone.impl.service.ZoneCapacityServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Zone Capacity Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/zones")
@RequiredArgsConstructor
public class ZoneCapacityController {

    private final ZoneCapacityServiceImpl zoneCapacityService;

    /**
     * Create a new zone capacity
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ZoneCapacityEntity>> create(@RequestBody ZoneCapacityEntity zoneCapacity) {
        log.info("Received create zone capacity request");
        ZoneCapacityEntity created = zoneCapacityService.create(zoneCapacity);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get zone capacity by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ZoneCapacityEntity>> getById(@PathVariable String id) {
        log.info("Received get zone capacity request for id: {}", id);
        return zoneCapacityService.findById(id)
            .map(z -> ResponseEntity.ok(ApiResponse.success(z)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get zone capacity by zone ID
     */
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<ApiResponse<ZoneCapacityEntity>> getByZoneId(@PathVariable String zoneId) {
        log.info("Received get zone capacity request for zone id: {}", zoneId);
        return zoneCapacityService.findByZoneId(zoneId)
            .map(z -> ResponseEntity.ok(ApiResponse.success(z)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all zone capacities
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ZoneCapacityEntity>>> listAll() {
        log.info("Received list all zone capacities request");
        List<ZoneCapacityEntity> zones = zoneCapacityService.findAll();
        return ResponseEntity.ok(ApiResponse.success(zones));
    }

    /**
     * List zone capacities with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<ZoneCapacityEntity>>> listPage(Pageable pageable) {
        log.info("Received list zone capacities page request");
        Page<ZoneCapacityEntity> zones = zoneCapacityService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(zones));
    }

    /**
     * Find zone capacities by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<ZoneCapacityEntity>>> findByStatus(@PathVariable ZoneStatus status) {
        log.info("Received find zone capacities by status request: {}", status);
        List<ZoneCapacityEntity> zones = zoneCapacityService.findByStatus(status);
        return ResponseEntity.ok(ApiResponse.success(zones));
    }

    /**
     * Update zone capacity
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ZoneCapacityEntity>> update(
            @PathVariable String id,
            @RequestBody ZoneCapacityEntity zoneCapacity) {
        log.info("Received update zone capacity request for id: {}", id);
        ZoneCapacityEntity updated = zoneCapacityService.update(id, zoneCapacity);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete zone capacity
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete zone capacity request for id: {}", id);
        zoneCapacityService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}