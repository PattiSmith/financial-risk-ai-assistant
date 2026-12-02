package com.gaohanna.risk.repository;

import com.gaohanna.risk.entity.RiskEvent;
import com.gaohanna.risk.entity.RiskEventStatus;
import com.gaohanna.risk.entity.RiskLevel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RiskEventRepository extends JpaRepository<RiskEvent, Long> {

    boolean existsByEventNo(String eventNo);

    Optional<RiskEvent> findByEventNo(String eventNo);

    Page<RiskEvent> findByRiskLevel(RiskLevel riskLevel, Pageable pageable);

    Page<RiskEvent> findByStatus(RiskEventStatus status, Pageable pageable);

    Page<RiskEvent> findByRiskLevelAndStatus(RiskLevel riskLevel, RiskEventStatus status, Pageable pageable);

    List<RiskEvent> id(Long id);
}
