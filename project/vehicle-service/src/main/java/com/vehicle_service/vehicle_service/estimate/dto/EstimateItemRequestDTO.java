
package com.vehicle_service.vehicle_service.estimate.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EstimateItemRequestDTO {

    @NotBlank(message = "Item type is required")
    @Size(max = 20, message = "Item type cannot exceed 20 characters")
    private String itemType;

    @NotBlank(message = "Item description is required")
    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String itemDescription;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.01", message = "Unit price must be greater than zero")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal unitPrice;
}
