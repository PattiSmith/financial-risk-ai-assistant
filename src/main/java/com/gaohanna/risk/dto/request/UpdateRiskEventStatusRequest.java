package com.gaohanna.risk.dto.request;

import com.gaohanna.risk.entity.RiskEventStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateRiskEventStatusRequest(

        @NotNull(message = "事件状态不能为空")
        RiskEventStatus status
) {
}
