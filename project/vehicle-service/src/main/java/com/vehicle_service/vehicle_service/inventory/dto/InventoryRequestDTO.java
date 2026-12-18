
package com.vehicle_service.vehicle_service.inventory.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InventoryRequestDTO {

    @NotBlank(message = "Part name is required")
    @Size(max = 100, message = "Part name cannot exceed 100 characters")
    private String partName;

    @NotBlank(message = "Part number is required")
    @Size(max = 50, message = "Part number cannot exceed 50 characters")
    private String partNumber;

    @NotNull(message = "Stock quantity is required")
    @PositiveOrZero(message = "Stock quantity cannot be negative")
    private Integer stockQuantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.01", message = "Unit price must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Invalid unit price")
    private BigDecimal unitPrice;

    @NotNull(message = "Reorder level is required")
    @PositiveOrZero(message = "Reorder level cannot be negative")
    private Integer reorderLevel;
}
