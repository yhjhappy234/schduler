package com.yhj.scheduler.aggregator.impl.repository;

import com.yhj.scheduler.aggregator.impl.entity.AggregatedMetricEntity;
import com.yhj.scheduler.common.db.repository.BaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Aggregated Metric Repository
 */
public interface AggregatedMetricRepository extends BaseRepository<AggregatedMetricEntity, String> {

    /**
     * Find metrics by metric type
     */
    List<AggregatedMetricEntity> findByMetricType(String metricType);

    /**
     * Find metrics by zone ID
     */
    List<AggregatedMetricEntity> findByZoneId(String zoneId);

    /**
     * Find metrics by metric type and zone ID
     */
    List<AggregatedMetricEntity> findByMetricTypeAndZoneId(String metricType, String zoneId);

    /**
     * Find metrics by timestamp range
     */
    List<AggregatedMetricEntity> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Find metrics by metric type and timestamp range
     */
    List<AggregatedMetricEntity> findByMetricTypeAndTimestampBetween(
            String metricType, LocalDateTime start, LocalDateTime end);

    /**
     * Find latest metrics by metric type
     */
    @Query("SELECT m FROM AggregatedMetricEntity m WHERE m.metricType = :metricType " +
           "ORDER BY m.timestamp DESC LIMIT :limit")
    List<AggregatedMetricEntity> findLatestByMetricType(
            @Param("metricType") String metricType, @Param("limit") int limit);

    /**
     * Find latest metrics by metric type and zone ID
     */
    @Query("SELECT m FROM AggregatedMetricEntity m WHERE m.metricType = :metricType " +
           "AND m.zoneId = :zoneId ORDER BY m.timestamp DESC LIMIT :limit")
    List<AggregatedMetricEntity> findLatestByMetricTypeAndZoneId(
            @Param("metricType") String metricType, @Param("zoneId") String zoneId, @Param("limit") int limit);
}