package com.yhj.scheduler.node.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import com.yhj.scheduler.common.enums.NodeStatus;
import com.yhj.scheduler.common.enums.NodeType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 节点实体
 */
@Entity
@Table(name = "nodes", indexes = {
    @Index(name = "idx_zone_id", columnList = "zoneId"),
    @Index(name = "idx_status", columnList = "status")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NodeEntity extends BaseEntity {

    @Column(nullable = false, length = 32)
    private String zoneId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private NodeType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private NodeStatus status;

    // 容量
    @Column(nullable = false)
    private Long capacityCpu;       // millicores

    @Column(nullable = false)
    private Long capacityMem;       // bytes

    @Column(nullable = false)
    private Long capacityGpu;

    // 已分配
    @Column(nullable = false)
    private Long allocatedCpu;

    @Column(nullable = false)
    private Long allocatedMem;

    @Column(nullable = false)
    private Long allocatedGpu;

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

    // 成本
    @Column(precision = 10, scale = 4)
    private BigDecimal costPerCpu;

    // 标签 (JSON)
    @Column(columnDefinition = "JSON")
    @Builder.Default
    private Map<String, String> labels = new HashMap<>();

    // 污点 (JSON)
    @Column(columnDefinition = "JSON")
    @Builder.Default
    private Map<String, Object> taints = new HashMap<>();

    // 心跳时间
    @Column(nullable = false)
    private LocalDateTime lastHeartbeat;
}