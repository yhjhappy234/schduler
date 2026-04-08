package com.yhj.scheduler.scheduling.impl.mapper;

import com.yhj.scheduler.scheduling.impl.entity.BindingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Binding Mapper
 */
@Mapper(componentModel = "spring")
public interface BindingMapper {

    /**
     * Convert entity to DTO
     */
    BindingEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(BindingEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<BindingEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget BindingEntity entity);
}