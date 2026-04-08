package com.yhj.scheduler.agent.impl.service;

import com.yhj.scheduler.agent.impl.entity.AgentHeartbeatEntity;
import com.yhj.scheduler.agent.impl.mapper.AgentHeartbeatMapper;
import com.yhj.scheduler.agent.impl.repository.AgentHeartbeatRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Agent Heartbeat Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AgentHeartbeatServiceImpl {

    private final AgentHeartbeatRepository agentHeartbeatRepository;
    private final AgentHeartbeatMapper agentHeartbeatMapper;

    /**
     * Create a new agent heartbeat
     */
    @Transactional
    public AgentHeartbeatEntity create(AgentHeartbeatEntity heartbeat) {
        log.info("Creating heartbeat for node: {} in zone: {}", heartbeat.getNodeId(), heartbeat.getZoneId());
        return agentHeartbeatRepository.save(heartbeat);
    }

    /**
     * Find heartbeat by ID
     */
    @Transactional(readOnly = true)
    public Optional<AgentHeartbeatEntity> findById(String id) {
        log.debug("Finding heartbeat by id: {}", id);
        return agentHeartbeatRepository.findById(id);
    }

    /**
     * Find heartbeat by node ID
     */
    @Transactional(readOnly = true)
    public Optional<AgentHeartbeatEntity> findByNodeId(String nodeId) {
        log.debug("Finding heartbeat by node id: {}", nodeId);
        return agentHeartbeatRepository.findByNodeId(nodeId);
    }

    /**
     * Find latest heartbeat by node ID
     */
    @Transactional(readOnly = true)
    public Optional<AgentHeartbeatEntity> findLatestByNodeId(String nodeId) {
        log.debug("Finding latest heartbeat by node id: {}", nodeId);
        return agentHeartbeatRepository.findLatestByNodeId(nodeId);
    }

    /**
     * Find all heartbeats
     */
    @Transactional(readOnly = true)
    public List<AgentHeartbeatEntity> findAll() {
        log.debug("Finding all heartbeats");
        return agentHeartbeatRepository.findAll();
    }

    /**
     * Find heartbeats with pagination
     */
    @Transactional(readOnly = true)
    public Page<AgentHeartbeatEntity> findAll(Pageable pageable) {
        log.debug("Finding heartbeats with pagination: {}", pageable);
        return agentHeartbeatRepository.findAll(pageable);
    }

    /**
     * Find heartbeats by zone ID
     */
    @Transactional(readOnly = true)
    public List<AgentHeartbeatEntity> findByZoneId(String zoneId) {
        log.debug("Finding heartbeats by zone id: {}", zoneId);
        return agentHeartbeatRepository.findByZoneId(zoneId);
    }

    /**
     * Find latest heartbeats by zone ID
     */
    @Transactional(readOnly = true)
    public List<AgentHeartbeatEntity> findLatestByZoneId(String zoneId) {
        log.debug("Finding latest heartbeats by zone id: {}", zoneId);
        return agentHeartbeatRepository.findLatestByZoneId(zoneId);
    }

    /**
     * Find heartbeats by heartbeat time range
     */
    @Transactional(readOnly = true)
    public List<AgentHeartbeatEntity> findByHeartbeatTimeBetween(LocalDateTime start, LocalDateTime end) {
        log.debug("Finding heartbeats between {} and {}", start, end);
        return agentHeartbeatRepository.findByHeartbeatTimeBetween(start, end);
    }

    /**
     * Find stale heartbeats
     */
    @Transactional(readOnly = true)
    public List<AgentHeartbeatEntity> findStaleHeartbeats(LocalDateTime threshold) {
        log.debug("Finding stale heartbeats older than {}", threshold);
        return agentHeartbeatRepository.findStaleHeartbeats(threshold);
    }

    /**
     * Update heartbeat
     */
    @Transactional
    public AgentHeartbeatEntity update(String id, AgentHeartbeatEntity heartbeat) {
        log.info("Updating heartbeat with id: {}", id);
        return agentHeartbeatRepository.findById(id)
            .map(existing -> {
                agentHeartbeatMapper.updateEntityFromDto(heartbeat, existing);
                return agentHeartbeatRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Heartbeat not found: " + id));
    }

    /**
     * Delete heartbeat by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting heartbeat with id: {}", id);
        agentHeartbeatRepository.deleteById(id);
    }

    /**
     * Delete old heartbeats
     */
    @Transactional
    public void deleteOldHeartbeats(LocalDateTime threshold) {
        log.info("Deleting heartbeats older than {}", threshold);
        agentHeartbeatRepository.deleteOldHeartbeats(threshold);
    }

    /**
     * Check if heartbeat exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return agentHeartbeatRepository.existsById(id);
    }
}