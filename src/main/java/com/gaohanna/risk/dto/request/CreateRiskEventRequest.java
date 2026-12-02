package com.gaohanna.risk.dto.request;

import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateRiskEventRequest(

        @NotBlank(message = "风险事件编号不能为空")
        @Size(max = 64)
        String eventNo,

        @NotBlank(message = "客户编号不能为空")
        @Size(max = 64)
        String customerId,

        @NotNull(message = "风险等级不能为空")
        RiskLevel riskLevel,

        @NotBlank(message = "事件描述不能为空")
        @Size(max = 1000)
        String description


) {
}
