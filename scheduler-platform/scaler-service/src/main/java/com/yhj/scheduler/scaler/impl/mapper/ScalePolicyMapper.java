package com.yhj.scheduler.scaler.impl.mapper;

import com.yhj.scheduler.scaler.impl.entity.ScalePolicyEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Scale Policy Mapper
 */
@Mapper(componentModel = "spring")
public interface ScalePolicyMapper {

    /**
     * Convert entity to DTO
     */
    ScalePolicyEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(ScalePolicyEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<ScalePolicyEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget ScalePolicyEntity entity);
}