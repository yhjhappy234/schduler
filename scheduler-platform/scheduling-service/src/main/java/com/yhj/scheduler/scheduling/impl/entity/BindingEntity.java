package com.yhj.scheduler.scheduling.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import com.yhj.scheduler.common.enums.BindingStatus;
import com.yhj.scheduler.common.enums.WorkloadType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 绑定实体
 */
@Entity
@Table(name = "bindings", indexes = {
    @Index(name = "idx_workload_id", columnList = "workloadId"),
    @Index(name = "idx_node_id", columnList = "nodeId"),
    @Index(name = "idx_zone_id", columnList = "zoneId"),
    @Index(name = "idx_status_created", columnList = "status, createdAt")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BindingEntity extends BaseEntity {

    @Column(nullable = false, length = 36)
    private String workloadId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 8)
    private WorkloadType workloadType;

    @Column(nullable = false, length = 36)
    private String nodeId;

    @Column(nullable = false, length = 32)
    private String zoneId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private BindingStatus status;

    // 资源分配
    @Column(nullable = false)
    private Long requestCpu;

    @Column(nullable = false)
    private Long requestMem;

    @Column(nullable = false)
    private Long requestGpu;

    // 限制 (用于超卖判断)
    private Long limitCpu;
    private Long limitMem;

    // 优先级
    @Column(nullable = false)
    private Integer priority;

    @Column(nullable = false)
    private Boolean preemptible;

    // 时间戳
    private LocalDateTime confirmedAt;
    private LocalDateTime completedAt;
}