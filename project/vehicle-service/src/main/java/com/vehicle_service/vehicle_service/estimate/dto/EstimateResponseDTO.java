
package com.vehicle_service.vehicle_service.estimate.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstimateResponseDTO {

    private Long estimateId;
    private Long jobCardId;
    private BigDecimal estimatedAmount;
    private String approvalStatus;
    private LocalDateTime approvedAt;
    private LocalDateTime createdAt;
    private List<EstimateItemResponseDTO> items;
}
