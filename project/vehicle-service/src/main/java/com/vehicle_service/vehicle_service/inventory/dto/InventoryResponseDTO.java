
package com.vehicle_service.vehicle_service.inventory.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventoryResponseDTO {

    private Long partId;
    private String partName;
    private String partNumber;
    private Integer stockQuantity;
    private BigDecimal unitPrice;
    private Integer reorderLevel;
}
