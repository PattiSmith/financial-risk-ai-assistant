package com.gaohanna.risk.dto.response;

import com.gaohanna.risk.entity.RiskEvent;
import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;

import java.time.LocalDateTime;

public record RiskEventResponse(

        Long id,

        String eventNo,

        String customerId,

        RiskLevel riskLevel,

        RiskEventStatus status,

        LocalDateTime createAt,

        LocalDateTime updateAt
) {

    public static RiskEventResponse from (RiskEvent event) {

        return new RiskEventResponse(
                event.getId(),
                event.getEventNo(),
                event.getCustomerId(),
                event.getRiskLevel(),
                event.getStatus(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }
}
