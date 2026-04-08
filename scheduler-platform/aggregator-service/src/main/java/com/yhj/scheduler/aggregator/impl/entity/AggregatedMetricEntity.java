package com.yhj.scheduler.aggregator.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Aggregated Metric Entity
 */
@Entity
@Table(name = "aggregated_metrics", indexes = {
    @Index(name = "idx_metric_type", columnList = "metricType"),
    @Index(name = "idx_zone_id", columnList = "zoneId"),
    @Index(name = "idx_timestamp", columnList = "timestamp")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AggregatedMetricEntity extends BaseEntity {

    @Column(nullable = false, length = 32)
    private String metricType;

    @Column(length = 32)
    private String zoneId;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(precision = 12, scale = 4)
    private BigDecimal value;

    @Column(length = 16)
    private String unit;

    @Column(nullable = false)
    private Integer sampleCount;
}