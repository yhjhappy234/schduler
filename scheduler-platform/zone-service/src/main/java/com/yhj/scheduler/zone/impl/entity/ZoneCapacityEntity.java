package com.yhj.scheduler.zone.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import com.yhj.scheduler.common.enums.ZoneStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Zone 容量实体
 */
@Entity
@Table(name = "zone_capacity")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZoneCapacityEntity extends BaseEntity {

    @Column(nullable = false, length = 32, unique = true)
    private String zoneId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private ZoneStatus status;

    // 总容量
    @Column(nullable = false)
    private Long totalCpu;

    @Column(nullable = false)
    private Long totalMem;

    @Column(nullable = false)
    private Long totalGpu;

    // 已分配
    @Column(nullable = false)
    private Long allocatedCpu;

    @Column(nullable = false)
    private Long allocatedMem;

    @Column(nullable = false)
    private Long allocatedGpu;

    // 可用
    @Column(nullable = false)
    private Long availableCpu;

    @Column(nullable = false)
    private Long availableMem;

    @Column(nullable = false)
    private Long availableGpu;

    // 超卖额度
    @Column(nullable = false)
    private Long oversellBudgetCpu;

    @Column(nullable = false)
    private Long oversellBudgetMem;

    // 已超卖
    @Column(nullable = false)
    private Long oversoldCpu;

    @Column(nullable = false)
    private Long oversoldMem;

    // 统计信息
    @Column(nullable = false)
    private Integer nodeCount;

    @Column(precision = 5, scale = 4)
    private BigDecimal utilization;

    @Column(precision = 10, scale = 4)
    private BigDecimal avgCostPerCpu;
}