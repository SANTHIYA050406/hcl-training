
package com.vehicle_service.vehicle_service.estimate.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EstimateRequestDTO {

    @NotNull(message = "Job card ID is required")
    @Min(value = 1, message = "Job card ID must be positive")
    private Long jobCardId;

    @NotEmpty(message = "At least one estimate item is required")
    @Valid
    private List<EstimateItemRequestDTO> items;
}
