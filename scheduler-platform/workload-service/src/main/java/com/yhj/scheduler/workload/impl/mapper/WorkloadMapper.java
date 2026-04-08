package com.yhj.scheduler.workload.impl.mapper;

import com.yhj.scheduler.workload.impl.entity.WorkloadEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Workload Mapper
 */
@Mapper(componentModel = "spring")
public interface WorkloadMapper {

    /**
     * Convert entity to DTO
     */
    WorkloadEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(WorkloadEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<WorkloadEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget WorkloadEntity entity);
}