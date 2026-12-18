package com.vehicle_service.vehicle_service.billing.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class InvoiceItemRequestDTO {

    @NotBlank(message = "Description is required")
    @Size(max = 255)
    private String itemDescription;

    @NotNull
    @Min(1)
    private Integer quantity;

    @NotNull
    @DecimalMin("0.01")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal unitPrice;
}