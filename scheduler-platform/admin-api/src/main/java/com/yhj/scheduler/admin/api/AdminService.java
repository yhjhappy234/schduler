package com.yhj.scheduler.admin.api;

import com.yhj.scheduler.admin.api.dto.CreateScoringWeightsRequest;
import com.yhj.scheduler.admin.api.dto.ScoringWeightsResponse;
import com.yhj.scheduler.admin.api.dto.UpdateScoringWeightsRequest;
import com.yhj.scheduler.common.dto.ApiResponse;

import java.util.List;

/**
 * Admin Service API Interface
 * Provides scoring weights configuration management
 */
public interface AdminService {

    /**
     * Create scoring weights configuration
     */
    ApiResponse<ScoringWeightsResponse> createWeights(CreateScoringWeightsRequest request);

    /**
     * Update scoring weights configuration
     */
    ApiResponse<ScoringWeightsResponse> updateWeights(String id, UpdateScoringWeightsRequest request);

    /**
     * Get scoring weights by ID
     */
    ApiResponse<ScoringWeightsResponse> getWeights(String id);

    /**
     * Get all scoring weights
     */
    ApiResponse<List<ScoringWeightsResponse>> listWeights();

    /**
     * Get active scoring weights
     */
    ApiResponse<ScoringWeightsResponse> getActiveWeights();

    /**
     * Set weights as active
     */
    ApiResponse<ScoringWeightsResponse> activateWeights(String id);

    /**
     * Delete scoring weights
     */
    ApiResponse<Void> deleteWeights(String id);
}
