package com.vehicle_service.vehicle_service.billing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class InvoiceRequestDTO {

    @NotNull(message = "Job card ID is required")
    @Min(1)
    private Long jobCardId;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal labourAmount;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal taxAmount;

    @NotEmpty(message = "At least one invoice item is required")
    @Valid
    private List<InvoiceItemRequestDTO> items;
}