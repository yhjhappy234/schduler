package com.yhj.scheduler.agent.impl.mapper;

import com.yhj.scheduler.agent.impl.entity.AgentHeartbeatEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Agent Heartbeat Mapper
 */
@Mapper(componentModel = "spring")
public interface AgentHeartbeatMapper {

    /**
     * Convert entity to DTO
     */
    AgentHeartbeatEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(AgentHeartbeatEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<AgentHeartbeatEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget AgentHeartbeatEntity entity);
}