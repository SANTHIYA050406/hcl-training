package com.vehicle_service.vehicle_service.estimate.service;

import com.vehicle_service.vehicle_service.estimate.dto.EstimateRequestDTO;
import com.vehicle_service.vehicle_service.estimate.dto.EstimateResponseDTO;
import org.springframework.data.domain.Page;

public interface EstimateService {

    EstimateResponseDTO createEstimate(EstimateRequestDTO request);

    Page<EstimateResponseDTO> getAllEstimates(int page, int size);

    EstimateResponseDTO getEstimateById(Long estimateId);

    EstimateResponseDTO updateEstimate(Long estimateId, EstimateRequestDTO request);

    void deleteEstimate(Long estimateId);

    EstimateResponseDTO approveEstimate(Long estimateId);
}