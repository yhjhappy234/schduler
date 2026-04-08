package com.yhj.scheduler.gateway.impl.mapper;

import com.yhj.scheduler.gateway.impl.entity.GatewayRouteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Gateway Route Mapper
 */
@Mapper(componentModel = "spring")
public interface GatewayRouteMapper {

    /**
     * Convert entity to DTO
     */
    GatewayRouteEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(GatewayRouteEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<GatewayRouteEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget GatewayRouteEntity entity);
}