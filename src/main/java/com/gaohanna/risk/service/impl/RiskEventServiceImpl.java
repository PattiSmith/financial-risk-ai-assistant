package com.gaohanna.risk.service.impl;

import com.gaohanna.risk.common.exception.BusinessException;
import com.gaohanna.risk.dto.request.CreateRiskEventRequest;
import com.gaohanna.risk.dto.response.RiskEventResponse;
import com.gaohanna.risk.entity.RiskEvent;
import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;
import com.gaohanna.risk.repository.RiskEventRepository;
import com.gaohanna.risk.service.RiskEventService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class RiskEventServiceImpl implements RiskEventService {

    private final RiskEventRepository repository;

    public RiskEventServiceImpl(RiskEventRepository repository){
        this.repository = repository;
    }

    @Override
    @Transactional
    public RiskEventResponse create(CreateRiskEventRequest request) {

        if (repository.existsByEventNo(request.eventNo())) {
            throw new BusinessException("风险事件编号已经存在");
        }

        RiskEvent event = new RiskEvent();
        event.setEventNo(request.eventNo());
        event.setCustomerId(request.customerId());
        event.setRiskLevel(request.riskLevel());
        event.setDescription(request.description());
        event.setStatus(RiskEventStatus.PENDING);

        RiskEvent saved = repository.save(event);

        return RiskEventResponse.from(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public RiskEventResponse getById(Long id) {

       RiskEvent event = repository.findById(id)
               .orElseThrow(() -> new BusinessException("风险事件不存在"));

        return RiskEventResponse.from(event);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RiskEventResponse> query(RiskLevel riskLevel, RiskEventStatus status, Pageable pageable) {

        Page<RiskEvent> page;

        if (riskLevel != null && status != null) {
            page = repository.findByRiskLevelAndStatus(riskLevel, status, pageable);
        } else if (riskLevel != null) {
            page = repository.findByRiskLevel(riskLevel, pageable);
        } else if (status != null) {
            page = repository.findByStatus(status, pageable);
        } else {
            page = repository.findAll(pageable);
        }

        return page.map(RiskEventResponse::from);
    }

    @Override
    @Transactional
    public RiskEventResponse updateStatus(Long id, RiskEventStatus status) {

        RiskEvent event = repository.findById(id)
                .orElseThrow(() -> new BusinessException("风险事件不存在"));

        event.setStatus(status);

        return RiskEventResponse.from(repository.save(event));
    }
}
