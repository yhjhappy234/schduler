package com.yhj.scheduler.agent.impl.controller;

import com.yhj.scheduler.agent.impl.entity.AgentHeartbeatEntity;
import com.yhj.scheduler.agent.impl.service.AgentHeartbeatServiceImpl;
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
 * Agent Heartbeat Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/agents")
@RequiredArgsConstructor
public class AgentHeartbeatController {

    private final AgentHeartbeatServiceImpl agentHeartbeatService;

    /**
     * Create a new heartbeat
     */
    @PostMapping("/heartbeats")
    public ResponseEntity<ApiResponse<AgentHeartbeatEntity>> createHeartbeat(@RequestBody AgentHeartbeatEntity heartbeat) {
        log.info("Received create heartbeat request for node: {}", heartbeat.getNodeId());
        AgentHeartbeatEntity created = agentHeartbeatService.create(heartbeat);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get heartbeat by ID
     */
    @GetMapping("/heartbeats/{id}")
    public ResponseEntity<ApiResponse<AgentHeartbeatEntity>> getById(@PathVariable String id) {
        log.info("Received get heartbeat request for id: {}", id);
        return agentHeartbeatService.findById(id)
            .map(h -> ResponseEntity.ok(ApiResponse.success(h)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get latest heartbeat by node ID
     */
    @GetMapping("/heartbeats/node/{nodeId}/latest")
    public ResponseEntity<ApiResponse<AgentHeartbeatEntity>> getLatestByNodeId(@PathVariable String nodeId) {
        log.info("Received get latest heartbeat request for node: {}", nodeId);
        return agentHeartbeatService.findLatestByNodeId(nodeId)
            .map(h -> ResponseEntity.ok(ApiResponse.success(h)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all heartbeats
     */
    @GetMapping("/heartbeats")
    public ResponseEntity<ApiResponse<List<AgentHeartbeatEntity>>> listAll() {
        log.info("Received list all heartbeats request");
        List<AgentHeartbeatEntity> heartbeats = agentHeartbeatService.findAll();
        return ResponseEntity.ok(ApiResponse.success(heartbeats));
    }

    /**
     * List heartbeats with pagination
     */
    @GetMapping("/heartbeats/page")
    public ResponseEntity<ApiResponse<Page<AgentHeartbeatEntity>>> listPage(Pageable pageable) {
        log.info("Received list heartbeats page request");
        Page<AgentHeartbeatEntity> heartbeats = agentHeartbeatService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(heartbeats));
    }

    /**
     * Find heartbeats by zone ID
     */
    @GetMapping("/heartbeats/zone/{zoneId}")
    public ResponseEntity<ApiResponse<List<AgentHeartbeatEntity>>> findByZoneId(@PathVariable String zoneId) {
        log.info("Received find heartbeats by zone id request: {}", zoneId);
        List<AgentHeartbeatEntity> heartbeats = agentHeartbeatService.findByZoneId(zoneId);
        return ResponseEntity.ok(ApiResponse.success(heartbeats));
    }

    /**
     * Find latest heartbeats by zone ID
     */
    @GetMapping("/heartbeats/zone/{zoneId}/latest")
    public ResponseEntity<ApiResponse<List<AgentHeartbeatEntity>>> findLatestByZoneId(@PathVariable String zoneId) {
        log.info("Received find latest heartbeats by zone id request: {}", zoneId);
        List<AgentHeartbeatEntity> heartbeats = agentHeartbeatService.findLatestByZoneId(zoneId);
        return ResponseEntity.ok(ApiResponse.success(heartbeats));
    }

    /**
     * Find stale heartbeats
     */
    @GetMapping("/heartbeats/stale")
    public ResponseEntity<ApiResponse<List<AgentHeartbeatEntity>>> findStaleHeartbeats(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime threshold) {
        log.info("Received find stale heartbeats request with threshold: {}", threshold);
        List<AgentHeartbeatEntity> heartbeats = agentHeartbeatService.findStaleHeartbeats(threshold);
        return ResponseEntity.ok(ApiResponse.success(heartbeats));
    }

    /**
     * Update heartbeat
     */
    @PutMapping("/heartbeats/{id}")
    public ResponseEntity<ApiResponse<AgentHeartbeatEntity>> update(
            @PathVariable String id,
            @RequestBody AgentHeartbeatEntity heartbeat) {
        log.info("Received update heartbeat request for id: {}", id);
        AgentHeartbeatEntity updated = agentHeartbeatService.update(id, heartbeat);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete heartbeat
     */
    @DeleteMapping("/heartbeats/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete heartbeat request for id: {}", id);
        agentHeartbeatService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}