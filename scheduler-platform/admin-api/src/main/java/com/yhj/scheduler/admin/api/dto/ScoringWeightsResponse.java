package com.yhj.scheduler.admin.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Scoring Weights Response DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoringWeightsResponse {

    private String id;
    private String name;

    private BigDecimal cpuWeight;
    private BigDecimal memWeight;
    private BigDecimal costWeight;
    private BigDecimal affinityWeight;
    private BigDecimal antiAffinityWeight;

    private String workloadType;
    private Boolean isActive;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Get total weight sum
     */
    public BigDecimal getTotalWeight() {
        return cpuWeight.add(memWeight).add(costWeight)
                .add(affinityWeight).add(antiAffinityWeight);
    }
}
