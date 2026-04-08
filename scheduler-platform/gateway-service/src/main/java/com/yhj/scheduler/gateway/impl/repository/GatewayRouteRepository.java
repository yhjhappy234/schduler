package com.yhj.scheduler.gateway.impl.repository;

import com.yhj.scheduler.common.db.repository.BaseRepository;
import com.yhj.scheduler.gateway.impl.entity.GatewayRouteEntity;

import java.util.List;
import java.util.Optional;

/**
 * Gateway Route Repository
 */
public interface GatewayRouteRepository extends BaseRepository<GatewayRouteEntity, String> {

    /**
     * Find route by route ID
     */
    Optional<GatewayRouteEntity> findByRouteId(String routeId);

    /**
     * Find all enabled routes
     */
    List<GatewayRouteEntity> findByEnabled(Boolean enabled);

    /**
     * Find all routes ordered by priority
     */
    List<GatewayRouteEntity> findAllByOrderByPriorityAsc();

    /**
     * Check if route exists by route ID
     */
    boolean existsByRouteId(String routeId);
}