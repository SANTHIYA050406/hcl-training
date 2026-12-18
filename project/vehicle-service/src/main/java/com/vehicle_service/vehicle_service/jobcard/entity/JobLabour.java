
package com.vehicle_service.vehicle_service.jobcard.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "job_labour")
@Getter
@Setter
@NoArgsConstructor
public class JobLabour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "labour_id")
    private Long labourId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_card_id", nullable = false)
    private JobCard jobCard;

    @Column(name = "labour_description", nullable = false, length = 255)
    private String labourDescription;

    @Column(name = "hours_worked", nullable = false, precision = 5, scale = 2)
    private BigDecimal hoursWorked;

    @Column(name = "labour_rate", nullable = false, precision = 10, scale = 2)
    private BigDecimal labourRate;

    @Column(name = "labour_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal labourAmount;
}
