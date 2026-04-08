package com.yhj.scheduler.node.impl.mapper;

import com.yhj.scheduler.node.impl.entity.NodeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Node Mapper
 */
@Mapper(componentModel = "spring")
public interface NodeMapper {

    /**
     * Convert entity to DTO
     */
    NodeEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(NodeEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<NodeEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget NodeEntity entity);
}