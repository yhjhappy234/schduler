package com.yhj.scheduler.workload.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import com.yhj.scheduler.common.enums.WorkloadStatus;
import com.yhj.scheduler.common.enums.WorkloadType;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 工作负载实体
 */
@Entity
@Table(name = "workloads")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkloadEntity extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 8)
    private WorkloadType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private WorkloadStatus status;

    // 资源请求
    @Column(nullable = false)
    private Long requestCpu;        // millicores

    @Column(nullable = false)
    private Long requestMem;        // bytes

    @Column(nullable = false)
    private Long requestGpu;

    // 资源限制 (用于超卖判断)
    private Long limitCpu;
    private Long limitMem;

    // 优先级
    @Column(nullable = false)
    private Integer priority;

    @Column(nullable = false)
    private Boolean preemptible;

    // 调度约束 (JSON)
    @Column(columnDefinition = "JSON")
    @Builder.Default
    private Map<String, Object> constraints = new HashMap<>();

    // 时间戳
    private LocalDateTime scheduledAt;
}