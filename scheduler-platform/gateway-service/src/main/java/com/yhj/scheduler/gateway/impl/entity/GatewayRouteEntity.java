package com.yhj.scheduler.gateway.impl.entity;

import com.yhj.scheduler.common.db.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * Gateway Route Entity
 */
@Entity
@Table(name = "gateway_routes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GatewayRouteEntity extends BaseEntity {

    @Column(nullable = false, length = 64, unique = true)
    private String routeId;

    @Column(nullable = false, length = 256)
    private String pathPattern;

    @Column(nullable = false, length = 256)
    private String targetUrl;

    @Column(nullable = false)
    private Boolean enabled;

    @Column(nullable = false)
    private Integer priority;

    @Column(length = 32)
    private String method;
}