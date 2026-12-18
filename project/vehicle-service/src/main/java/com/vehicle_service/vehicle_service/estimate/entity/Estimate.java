
package com.vehicle_service.vehicle_service.estimate.entity;

import com.vehicle_service.vehicle_service.estimate.entity.EstimateItem;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "estimates")
@Getter
@Setter
@NoArgsConstructor
public class Estimate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "estimate_id")
    private Long estimateId;

    @Column(name = "job_card_id", nullable = false, unique = true)
    private Long jobCardId;

    @Column(name = "estimated_amount", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal estimatedAmount;

    @Column(name = "approval_status", nullable = false, length = 30)
    private String approvalStatus = "PENDING";

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "created_at",
            insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "estimate",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<EstimateItem> items = new ArrayList<>();
}
