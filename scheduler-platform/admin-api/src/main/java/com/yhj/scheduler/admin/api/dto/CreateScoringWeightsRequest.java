package com.yhj.scheduler.admin.api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Create Scoring Weights Request DTO
 */
@Data
public class CreateScoringWeightsRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "CPU weight is required")
    @DecimalMin(value = "0.0", message = "CPU weight must be >= 0")
    @DecimalMax(value = "1.0", message = "CPU weight must be <= 1")
    private BigDecimal cpuWeight;

    @NotNull(message = "Memory weight is required")
    @DecimalMin(value = "0.0", message = "Memory weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Memory weight must be <= 1")
    private BigDecimal memWeight;

    @NotNull(message = "Cost weight is required")
    @DecimalMin(value = "0.0", message = "Cost weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Cost weight must be <= 1")
    private BigDecimal costWeight;

    @NotNull(message = "Affinity weight is required")
    @DecimalMin(value = "0.0", message = "Affinity weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Affinity weight must be <= 1")
    private BigDecimal affinityWeight;

    @NotNull(message = "Anti-affinity weight is required")
    @DecimalMin(value = "0.0", message = "Anti-affinity weight must be >= 0")
    @DecimalMax(value = "1.0", message = "Anti-affinity weight must be <= 1")
    private BigDecimal antiAffinityWeight;

    private String workloadType;

    /**
     * Validate that weights sum to approximately 1.0
     */
    public boolean isValidSum() {
        BigDecimal sum = cpuWeight.add(memWeight).add(costWeight)
                .add(affinityWeight).add(antiAffinityWeight);
        return sum.compareTo(new BigDecimal("0.95")) >= 0
                && sum.compareTo(new BigDecimal("1.05")) <= 0;
    }
}
