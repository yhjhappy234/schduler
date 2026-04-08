package com.yhj.scheduler.admin.api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Update Scoring Weights Request DTO
 */
@Data
public class UpdateScoringWeightsRequest {

    @DecimalMin(value = "0.0", message = "CPU weight must be >= 0")
    @DecimalMax(value = "1.0", message = "CPU weight must be <= 1")
    private BigDecimal cpuWeight;

    @DecimalMin(value = "0.0", message = "Memory weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Memory weight must be <= 1")
    private BigDecimal memWeight;

    @DecimalMin(value = "0.0", message = "Cost weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Cost weight must be <= 1")
    private BigDecimal costWeight;

    @DecimalMin(value = "0.0", message = "Affinity weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Affinity weight must be <= 1")
    private BigDecimal affinityWeight;

    @DecimalMin(value = "0.0", message = "Anti-affinity weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Anti-affinity weight must be <= 1")
    private BigDecimal antiAffinityWeight;

    private String workloadType;
}