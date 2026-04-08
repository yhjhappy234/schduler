package com.yhj.scheduler.gateway.impl.service;

import com.yhj.scheduler.gateway.impl.entity.GatewayRouteEntity;
import com.yhj.scheduler.gateway.impl.mapper.GatewayRouteMapper;
import com.yhj.scheduler.gateway.impl.repository.GatewayRouteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Gateway Route Service Implementation
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GatewayRouteServiceImpl {

    private final GatewayRouteRepository gatewayRouteRepository;
    private final GatewayRouteMapper gatewayRouteMapper;

    /**
     * Create a new gateway route
     */
    @Transactional
    public GatewayRouteEntity create(GatewayRouteEntity route) {
        log.info("Creating gateway route: {}", route.getRouteId());
        return gatewayRouteRepository.save(route);
    }

    /**
     * Find gateway route by ID
     */
    @Transactional(readOnly = true)
    public Optional<GatewayRouteEntity> findById(String id) {
        log.debug("Finding gateway route by id: {}", id);
        return gatewayRouteRepository.findById(id);
    }

    /**
     * Find gateway route by route ID
     */
    @Transactional(readOnly = true)
    public Optional<GatewayRouteEntity> findByRouteId(String routeId) {
        log.debug("Finding gateway route by route id: {}", routeId);
        return gatewayRouteRepository.findByRouteId(routeId);
    }

    /**
     * Find all gateway routes
     */
    @Transactional(readOnly = true)
    public List<GatewayRouteEntity> findAll() {
        log.debug("Finding all gateway routes");
        return gatewayRouteRepository.findAll();
    }

    /**
     * Find all gateway routes ordered by priority
     */
    @Transactional(readOnly = true)
    public List<GatewayRouteEntity> findAllOrderedByPriority() {
        log.debug("Finding all gateway routes ordered by priority");
        return gatewayRouteRepository.findAllByOrderByPriorityAsc();
    }

    /**
     * Find gateway routes with pagination
     */
    @Transactional(readOnly = true)
    public Page<GatewayRouteEntity> findAll(Pageable pageable) {
        log.debug("Finding gateway routes with pagination: {}", pageable);
        return gatewayRouteRepository.findAll(pageable);
    }

    /**
     * Find all enabled gateway routes
     */
    @Transactional(readOnly = true)
    public List<GatewayRouteEntity> findByEnabled(Boolean enabled) {
        log.debug("Finding gateway routes by enabled: {}", enabled);
        return gatewayRouteRepository.findByEnabled(enabled);
    }

    /**
     * Update gateway route
     */
    @Transactional
    public GatewayRouteEntity update(String id, GatewayRouteEntity route) {
        log.info("Updating gateway route with id: {}", id);
        return gatewayRouteRepository.findById(id)
            .map(existing -> {
                gatewayRouteMapper.updateEntityFromDto(route, existing);
                return gatewayRouteRepository.save(existing);
            })
            .orElseThrow(() -> new RuntimeException("Gateway route not found: " + id));
    }

    /**
     * Delete gateway route by ID
     */
    @Transactional
    public void deleteById(String id) {
        log.info("Deleting gateway route with id: {}", id);
        gatewayRouteRepository.deleteById(id);
    }

    /**
     * Check if gateway route exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(String id) {
        return gatewayRouteRepository.existsById(id);
    }

    /**
     * Check if route exists by route ID
     */
    @Transactional(readOnly = true)
    public boolean existsByRouteId(String routeId) {
        return gatewayRouteRepository.existsByRouteId(routeId);
    }
}