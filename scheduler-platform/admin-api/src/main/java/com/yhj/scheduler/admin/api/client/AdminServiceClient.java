package com.yhj.scheduler.admin.api.client;

import com.yhj.scheduler.admin.api.AdminService;
import com.yhj.scheduler.admin.api.dto.CreateScoringWeightsRequest;
import com.yhj.scheduler.admin.api.dto.ScoringWeightsResponse;
import com.yhj.scheduler.admin.api.dto.UpdateScoringWeightsRequest;
import com.yhj.scheduler.common.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Feign client for Admin Service
 */
@FeignClient(name = "admin-service", url = "${admin.service.url}")
public interface AdminServiceClient extends AdminService {

    @Override
    @PostMapping("/api/v1/admin/scoring-weights")
    ApiResponse<ScoringWeightsResponse> createWeights(@RequestBody CreateScoringWeightsRequest request);

    @Override
    @PutMapping("/api/v1/admin/scoring-weights/{id}")
    ApiResponse<ScoringWeightsResponse> updateWeights(@PathVariable("id") String id,
                                                       @RequestBody UpdateScoringWeightsRequest request);

    @Override
    @GetMapping("/api/v1/admin/scoring-weights/{id}")
    ApiResponse<ScoringWeightsResponse> getWeights(@PathVariable("id") String id);

    @Override
    @GetMapping("/api/v1/admin/scoring-weights")
    ApiResponse<List<ScoringWeightsResponse>> listWeights();

    @Override
    @GetMapping("/api/v1/admin/scoring-weights/active")
    ApiResponse<ScoringWeightsResponse> getActiveWeights();

    @Override
    @PutMapping("/api/v1/admin/scoring-weights/{id}/activate")
    ApiResponse<ScoringWeightsResponse> activateWeights(@PathVariable("id") String id);

    @Override
    @DeleteMapping("/api/v1/admin/scoring-weights/{id}")
    ApiResponse<Void> deleteWeights(@PathVariable("id") String id);
}
