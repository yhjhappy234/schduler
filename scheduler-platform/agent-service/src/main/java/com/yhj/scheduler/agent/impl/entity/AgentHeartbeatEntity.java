package com.yhj.scheduler.agent.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Agent Heartbeat Entity
 */
@Entity
@Table(name = "agent_heartbeats", indexes = {
    @Index(name = "idx_node_id", columnList = "nodeId"),
    @Index(name = "idx_heartbeat_time", columnList = "heartbeatTime")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgentHeartbeatEntity extends BaseEntity {

    @Column(nullable = false, length = 36)
    private String nodeId;

    @Column(nullable = false, length = 32)
    private String zoneId;

    @Column(nullable = false)
    private LocalDateTime heartbeatTime;

    @Column(nullable = false)
    private Long freeCpu;

    @Column(nullable = false)
    private Long freeMem;

    @Column(nullable = false)
    private Long freeGpu;

    @Column(precision = 5, scale = 4)
    private BigDecimal cpuUtilization;

    @Column(precision = 5, scale = 4)
    private BigDecimal memUtilization;

    @Column(length = 16)
    private String agentVersion;

    @Column(length = 16)
    private String status;
}