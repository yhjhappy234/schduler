package com.yhj.scheduler.zone.impl.mapper;

import com.yhj.scheduler.zone.impl.entity.ZoneCapacityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Zone Capacity Mapper
 */
@Mapper(componentModel = "spring")
public interface ZoneCapacityMapper {

    /**
     * Convert entity to DTO
     */
    ZoneCapacityEntity toEntity(Object dto);

    /**
     * Convert DTO to entity
     */
    Object toDto(ZoneCapacityEntity entity);

    /**
     * Convert list of entities to list of DTOs
     */
    List<Object> toDtoList(List<ZoneCapacityEntity> entities);

    /**
     * Update entity from DTO
     */
    void updateEntityFromDto(Object dto, @MappingTarget ZoneCapacityEntity entity);
}