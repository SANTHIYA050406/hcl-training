package com.vehicle_service.vehicle_service.billing.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponseDTO {

    private Long invoiceId;
    private Long jobCardId;
    private LocalDateTime invoiceDate;
    private BigDecimal labourAmount;
    private BigDecimal partsAmount;
    private BigDecimal taxAmount;
    private BigDecimal grandTotal;
    private String paymentStatus;
    private List<InvoiceItemResponseDTO> items;
}