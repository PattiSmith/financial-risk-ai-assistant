package com.gaohanna.risk.entity;

import jakarta.persistence.*;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "risk_event",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_risk_event_no",
                        columnNames = "event_no"
                )
        },
        indexes = {
                @Index(name = "idx_customer_id", columnList = "customer_id"),
                @Index(name = "idx_risk_level", columnList = "risk_level"),
                @Index(name = "idx_created_at", columnList = "created_at")
        }
)
public class RiskEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(name = "event_no", nullable = false, length = 64)
    private String eventNo;

    @Setter
    @Column(name = "customer_id", nullable = false, length = 64)
    private String customerId;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level", nullable = false, length = 20)
    private RiskLevel riskLevel;

    @Setter
    @Column(nullable = false, length = 1000)
    private String description;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "risl_event_status", nullable = false, length = 20)
    private RiskEventStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;

        if (this.status == null) {
            this.status = RiskEventStatus.PENDING;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getEventNo() {
        return eventNo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public String getDescription() {
        return description;
    }

    public RiskEventStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

}
