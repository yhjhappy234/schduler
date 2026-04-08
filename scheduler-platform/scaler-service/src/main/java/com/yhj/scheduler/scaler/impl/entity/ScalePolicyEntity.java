package com.yhj.scheduler.scaler.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * 扩缩容策略实体
 */
@Entity
@Table(name = "scale_policies")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScalePolicyEntity extends BaseEntity {

    @Column(nullable = false, length = 32, unique = true)
    private String zoneId;

    @Column(nullable = false)
    private Boolean enabled;

    @Column(nullable = false)
    private Integer criticalScaleCount;

    @Column(nullable = false)
    private Integer pressureScaleCount;

    @Column(nullable = false)
    private Integer pressureThresholdMinutes;

    @Column(nullable = false)
    private Integer maxNodes;

    @Column(nullable = false)
    private Long nodeSpecCpu;

    @Column(nullable = false)
    private Long nodeSpecMem;

    @Column(nullable = false)
    private Long nodeSpecGpu;

    @Column(nullable = false)
    private Integer cooldownMinutes;
}