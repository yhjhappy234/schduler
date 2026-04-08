package com.yhj.scheduler.aggregator.impl.mapper;

import com.yhj.scheduler.aggregator.impl.entity.AggregatedMetricEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Aggregated Metric Mapper
 */
@Mapper(componentModel = "spring")
public interface AggregatedMetricMapper {

    /**
     * Convert entity to DTO
     */
    AggregatedMetricEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(AggregatedMetricEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<AggregatedMetricEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget AggregatedMetricEntity entity);
}