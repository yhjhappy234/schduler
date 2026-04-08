package com.yhj.scheduler.gateway.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.gateway.impl.entity.GatewayRouteEntity;
import com.yhj.scheduler.gateway.impl.service.GatewayRouteServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Gateway Route Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/gateway/routes")
@RequiredArgsConstructor
public class GatewayRouteController {

    private final GatewayRouteServiceImpl gatewayRouteService;

    /**
     * Create a new gateway route
     */
    @PostMapping
    public ResponseEntity<ApiResponse<GatewayRouteEntity>> create(@RequestBody GatewayRouteEntity route) {
        log.info("Received create gateway route request");
        GatewayRouteEntity created = gatewayRouteService.create(route);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get gateway route by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GatewayRouteEntity>> getById(@PathVariable String id) {
        log.info("Received get gateway route request for id: {}", id);
        return gatewayRouteService.findById(id)
            .map(r -> ResponseEntity.ok(ApiResponse.success(r)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get gateway route by route ID
     */
    @GetMapping("/route/{routeId}")
    public ResponseEntity<ApiResponse<GatewayRouteEntity>> getByRouteId(@PathVariable String routeId) {
        log.info("Received get gateway route request for route id: {}", routeId);
        return gatewayRouteService.findByRouteId(routeId)
            .map(r -> ResponseEntity.ok(ApiResponse.success(r)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all gateway routes
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<GatewayRouteEntity>>> listAll() {
        log.info("Received list all gateway routes request");
        List<GatewayRouteEntity> routes = gatewayRouteService.findAll();
        return ResponseEntity.ok(ApiResponse.success(routes));
    }

    /**
     * List gateway routes ordered by priority
     */
    @GetMapping("/ordered")
    public ResponseEntity<ApiResponse<List<GatewayRouteEntity>>> listOrderedByPriority() {
        log.info("Received list gateway routes ordered by priority request");
        List<GatewayRouteEntity> routes = gatewayRouteService.findAllOrderedByPriority();
        return ResponseEntity.ok(ApiResponse.success(routes));
    }

    /**
     * List gateway routes with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<GatewayRouteEntity>>> listPage(Pageable pageable) {
        log.info("Received list gateway routes page request");
        Page<GatewayRouteEntity> routes = gatewayRouteService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(routes));
    }

    /**
     * Find gateway routes by enabled status
     */
    @GetMapping("/enabled/{enabled}")
    public ResponseEntity<ApiResponse<List<GatewayRouteEntity>>> findByEnabled(@PathVariable Boolean enabled) {
        log.info("Received find gateway routes by enabled request: {}", enabled);
        List<GatewayRouteEntity> routes = gatewayRouteService.findByEnabled(enabled);
        return ResponseEntity.ok(ApiResponse.success(routes));
    }

    /**
     * Update gateway route
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GatewayRouteEntity>> update(
            @PathVariable String id,
            @RequestBody GatewayRouteEntity route) {
        log.info("Received update gateway route request for id: {}", id);
        GatewayRouteEntity updated = gatewayRouteService.update(id, route);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete gateway route
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete gateway route request for id: {}", id);
        gatewayRouteService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}