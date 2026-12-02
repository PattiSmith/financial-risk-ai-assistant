package com.gaohanna.risk.controller;

import com.gaohanna.risk.common.response.ApiResponse;
import com.gaohanna.risk.dto.request.CreateRiskEventRequest;
import com.gaohanna.risk.dto.request.UpdateRiskEventStatusRequest;
import com.gaohanna.risk.dto.response.RiskEventResponse;
import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;
import com.gaohanna.risk.service.RiskEventService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/risk-events")
public class RiskEventController {

    private final RiskEventService service;

    public RiskEventController(RiskEventService service){
        this.service = service;
    }

    @PostMapping
    public ApiResponse<RiskEventResponse> create (
            @Valid @RequestBody CreateRiskEventRequest request){

        return ApiResponse.success(service.create(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<RiskEventResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<Page<RiskEventResponse>> query(
            @RequestParam(required = false) RiskLevel riskLevel,
            @RequestParam(required = false) RiskEventStatus status,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable
            ) {

        return ApiResponse.success(service.query(riskLevel, status, pageable));

    }

    @PatchMapping("/{id}/status")
    public ApiResponse<RiskEventResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRiskEventStatusRequest request
            ) {
        return ApiResponse.success(service.updateStatus(id, request.status()));
    }
}
