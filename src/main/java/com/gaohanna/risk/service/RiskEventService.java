package com.gaohanna.risk.service;

import com.gaohanna.risk.dto.request.CreateRiskEventRequest;
import com.gaohanna.risk.dto.response.RiskEventResponse;
import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RiskEventService {

    RiskEventResponse create(CreateRiskEventRequest request);

    RiskEventResponse getById(Long id);

    Page<RiskEventResponse> query(
           RiskLevel riskLevel,
           RiskEventStatus status,
           Pageable pageable
    );

    RiskEventResponse updateStatus(Long id, RiskEventStatus status);
}


