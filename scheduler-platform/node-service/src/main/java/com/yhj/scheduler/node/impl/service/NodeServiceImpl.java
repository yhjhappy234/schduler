package com.yhj.scheduler.node.impl.service;

import com.yhj.scheduler.common.enums.NodeStatus;
import com.yhj.scheduler.node.impl.entity.NodeEntity;
import com.yhj.scheduler.node.impl.mapper.NodeMapper;
import com.yhj.scheduler.node.impl.repository.NodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Node Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NodeServiceImpl {

    private final NodeRepository nodeRepository;
    private final NodeMapper nodeMapper;

    /**
     * Create a new node
     */
    @Transactional
    public NodeEntity create(NodeEntity node) {
        log.info("Creating node for zone: {}", node.getZoneId());
        return nodeRepository.save(node);
    }

    /**
     * Find node by ID
     */
    @Transactional(readOnly = true)
    public Optional<NodeEntity> findById(String id) {
        log.debug("Finding node by id: {}", id);
        return nodeRepository.findById(id);
    }

    /**
     * Find all nodes
     */
    @Transactional(readOnly = true)
    public List<NodeEntity> findAll() {
        log.debug("Finding all nodes");
        return nodeRepository.findAll();
    }

    /**
     * Find nodes with pagination
     */
    @Transactional(readOnly = true)
    public Page<NodeEntity> findAll(Pageable pageable) {
        log.debug("Finding nodes with pagination: {}", pageable);
        return nodeRepository.findAll(pageable);
    }

    /**
     * Find nodes by zone ID
     */
    @Transactional(readOnly = true)
    public List<NodeEntity> findByZoneId(String zoneId) {
        log.debug("Finding nodes by zone id: {}", zoneId);
        return nodeRepository.findByZoneId(zoneId);
    }

    /**
     * Find nodes by status
     */
    @Transactional(readOnly = true)
    public List<NodeEntity> findByStatus(NodeStatus status) {
        log.debug("Finding nodes by status: {}", status);
        return nodeRepository.findByStatus(status);
    }

    /**
     * Find nodes by zone ID and status
     */
    @Transactional(readOnly = true)
    public List<NodeEntity> findByZoneIdAndStatus(String zoneId, NodeStatus status) {
        log.debug("Finding nodes by zone id: {} and status: {}", zoneId, status);
        return nodeRepository.findByZoneIdAndStatus(zoneId, status);
    }

    /**
     * Update node
     */
    @Transactional
    public NodeEntity update(String id, NodeEntity node) {
        log.info("Updating node with id: {}", id);
        return nodeRepository.findById(id)
            .map(existing -> {
                nodeMapper.updateEntityFromDto(node, existing);
                return nodeRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Node not found: " + id));
    }

    /**
     * Delete node by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting node with id: {}", id);
        nodeRepository.deleteById(id);
    }

    /**
     * Check if node exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return nodeRepository.existsById(id);
    }
}