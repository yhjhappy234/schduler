package com.yhj.scheduler.node.impl.controller;

import com.yhj.scheduler.common.dto.ApiResponse;
import com.yhj.scheduler.common.enums.NodeStatus;
import com.yhj.scheduler.node.impl.entity.NodeEntity;
import com.yhj.scheduler.node.impl.service.NodeServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Node Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/nodes")
@RequiredArgsConstructor
public class NodeController {

    private final NodeServiceImpl nodeService;

    /**
     * Create a new node
     */
    @PostMapping
    public ResponseEntity<ApiResponse<NodeEntity>> create(@RequestBody NodeEntity node) {
        log.info("Received create node request");
        NodeEntity created = nodeService.create(node);
        return ResponseEntity.ok(ApiResponse.success(created));
    }

    /**
     * Get node by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NodeEntity>> getById(@PathVariable String id) {
        log.info("Received get node request for id: {}", id);
        return nodeService.findById(id)
            .map(n -> ResponseEntity.ok(ApiResponse.success(n)))
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * List all nodes
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<NodeEntity>>> listAll() {
        log.info("Received list all nodes request");
        List<NodeEntity> nodes = nodeService.findAll();
        return ResponseEntity.ok(ApiResponse.success(nodes));
    }

    /**
     * List nodes with pagination
     */
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<NodeEntity>>> listPage(Pageable pageable) {
        log.info("Received list nodes page request");
        Page<NodeEntity> nodes = nodeService.findAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(nodes));
    }

    /**
     * Find nodes by zone ID
     */
    @GetMapping("/zone/{zoneId}")
    public ResponseEntity<ApiResponse<List<NodeEntity>>> findByZoneId(@PathVariable String zoneId) {
        log.info("Received find nodes by zone id request: {}", zoneId);
        List<NodeEntity> nodes = nodeService.findByZoneId(zoneId);
        return ResponseEntity.ok(ApiResponse.success(nodes));
    }

    /**
     * Find nodes by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<NodeEntity>>> findByStatus(@PathVariable NodeStatus status) {
        log.info("Received find nodes by status request: {}", status);
        List<NodeEntity> nodes = nodeService.findByStatus(status);
        return ResponseEntity.ok(ApiResponse.success(nodes));
    }

    /**
     * Update node
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NodeEntity>> update(
            @PathVariable String id,
            @RequestBody NodeEntity node) {
        log.info("Received update node request for id: {}", id);
        NodeEntity updated = nodeService.update(id, node);
        return ResponseEntity.ok(ApiResponse.success(updated));
    }

    /**
     * Delete node
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        log.info("Received delete node request for id: {}", id);
        nodeService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success());
    }
}