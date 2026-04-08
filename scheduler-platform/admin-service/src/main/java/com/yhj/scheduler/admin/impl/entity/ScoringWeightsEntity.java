package com.yhj.scheduler.admin.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import com.yhj.scheduler.common.enums.WorkloadType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * 打分权重配置实体
 */
@Entity
@Table(name = "scoring_weights")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoringWeightsEntity extends BaseEntity {

    @Column(nullable = false, length = 32)
    private String name;

    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal cpuWeight;

    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal memWeight;

    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal costWeight;

    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal affinityWeight;

    @Column(precision = 3, scale = 2, nullable = false)
    private BigDecimal antiAffinityWeight;

    @Enumerated(EnumType.STRING)
    @Column(length = 8)
    private WorkloadType workloadType;

    @Column(nullable = false)
    private Boolean isActive;
}