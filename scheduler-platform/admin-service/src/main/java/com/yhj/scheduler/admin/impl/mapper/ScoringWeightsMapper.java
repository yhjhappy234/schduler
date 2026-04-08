package com.yhj.scheduler.admin.impl.mapper;

import com.yhj.scheduler.admin.impl.entity.ScoringWeightsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Scoring Weights Mapper
 */
@Mapper(componentModel = "spring")
public interface ScoringWeightsMapper {

    /**
     * Convert entity to DTO
     */
    ScoringWeightsEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(ScoringWeightsEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<ScoringWeightsEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget ScoringWeightsEntity entity);
}