
package com.vehicle_service.vehicle_service.billing.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_id")
    private Long invoiceId;

    @Column(name = "job_card_id", nullable = false, unique = true)
    private Long jobCardId;

    @Column(name = "invoice_date",
            nullable = false,
            insertable = false,
            updatable = false)
    private LocalDateTime invoiceDate;

    @Column(name = "labour_amount", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal labourAmount = BigDecimal.ZERO;

    @Column(name = "parts_amount", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal partsAmount = BigDecimal.ZERO;

    @Column(name = "tax_amount", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal taxAmount = BigDecimal.ZERO;

    @Column(name = "grand_total", nullable = false,
            precision = 10, scale = 2)
    private BigDecimal grandTotal = BigDecimal.ZERO;

    @Column(name = "payment_status", nullable = false, length = 30)
    private String paymentStatus = "UNPAID";

    @OneToMany(mappedBy = "invoice",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<InvoiceItem> items = new ArrayList<>();
}
