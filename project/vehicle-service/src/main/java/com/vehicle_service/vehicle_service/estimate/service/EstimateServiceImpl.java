package com.vehicle_service.vehicle_service.estimate.service;

import com.vehicle_service.vehicle_service.estimate.dto.*;
import com.vehicle_service.vehicle_service.estimate.entity.Estimate;
import com.vehicle_service.vehicle_service.estimate.entity.EstimateItem;
import com.vehicle_service.vehicle_service.estimate.repository.EstimateRepository;
import com.vehicle_service.vehicle_service.exception.DuplicateEstimateException;
import com.vehicle_service.vehicle_service.exception.EstimateNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EstimateServiceImpl implements EstimateService {

    private final EstimateRepository estimateRepository;

    @Override
    public EstimateResponseDTO createEstimate(EstimateRequestDTO request) {

        if (estimateRepository.existsByJobCardId(request.getJobCardId())) {
            throw new DuplicateEstimateException(
                    "An estimate already exists for this job card");
        }

        Estimate estimate = new Estimate();
        estimate.setJobCardId(request.getJobCardId());
        estimate.setApprovalStatus("PENDING");

        calculateItems(estimate, request.getItems());

        return convertToResponse(estimateRepository.save(estimate));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EstimateResponseDTO> getAllEstimates(int page, int size) {

        Page<Estimate> estimates = estimateRepository.findAll(
                PageRequest.of(page, size, Sort.by("estimateId").descending()));

        return estimates.map(this::convertToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EstimateResponseDTO getEstimateById(Long estimateId) {

        Estimate estimate = getEstimate(estimateId);
        return convertToResponse(estimate);
    }

    @Override
    public EstimateResponseDTO updateEstimate(
            Long estimateId, EstimateRequestDTO request) {

        Estimate estimate = getEstimate(estimateId);

        if (!estimate.getJobCardId().equals(request.getJobCardId())
                && estimateRepository.existsByJobCardId(request.getJobCardId())) {
            throw new DuplicateEstimateException(
                    "An estimate already exists for this job card");
        }

        if ("APPROVED".equalsIgnoreCase(estimate.getApprovalStatus())) {
            throw new IllegalStateException(
                    "Approved estimates cannot be updated");
        }

        estimate.setJobCardId(request.getJobCardId());

        calculateItems(estimate, request.getItems());

        return convertToResponse(estimateRepository.save(estimate));
    }

    @Override
    public void deleteEstimate(Long estimateId) {

        Estimate estimate = getEstimate(estimateId);
        estimateRepository.delete(estimate);
    }

    @Override
    public EstimateResponseDTO approveEstimate(Long estimateId) {

        Estimate estimate = getEstimate(estimateId);

        if ("APPROVED".equalsIgnoreCase(estimate.getApprovalStatus())) {
            throw new IllegalStateException("Estimate is already approved");
        }

        estimate.setApprovalStatus("APPROVED");
        estimate.setApprovedAt(LocalDateTime.now());

        return convertToResponse(estimateRepository.save(estimate));
    }

    private Estimate getEstimate(Long estimateId) {

        return estimateRepository.findById(estimateId)
                .orElseThrow(() -> new EstimateNotFoundException(
                        "Estimate not found with ID: " + estimateId));
    }

    private void calculateItems(
            Estimate estimate, List<EstimateItemRequestDTO> requestItems) {

        estimate.getItems().clear();

        BigDecimal estimatedAmount = BigDecimal.ZERO;

        for (EstimateItemRequestDTO requestItem : requestItems) {

            BigDecimal totalPrice = requestItem.getUnitPrice()
                    .multiply(BigDecimal.valueOf(requestItem.getQuantity()));

            EstimateItem item = new EstimateItem();
            item.setEstimate(estimate);
            item.setItemType(requestItem.getItemType());
            item.setItemDescription(requestItem.getItemDescription());
            item.setQuantity(requestItem.getQuantity());
            item.setUnitPrice(requestItem.getUnitPrice());
            item.setTotalPrice(totalPrice);

            estimate.getItems().add(item);

            estimatedAmount = estimatedAmount.add(totalPrice);
        }

        estimate.setEstimatedAmount(estimatedAmount);
    }

    private EstimateResponseDTO convertToResponse(Estimate estimate) {

        List<EstimateItemResponseDTO> itemResponses = new ArrayList<>();

        for (EstimateItem item : estimate.getItems()) {

            itemResponses.add(new EstimateItemResponseDTO(
                    item.getEstimateItemId(),
                    item.getItemType(),
                    item.getItemDescription(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getTotalPrice()
            ));
        }

        return new EstimateResponseDTO(
                estimate.getEstimateId(),
                estimate.getJobCardId(),
                estimate.getEstimatedAmount(),
                estimate.getApprovalStatus(),
                estimate.getApprovedAt(),
                estimate.getCreatedAt(),
                itemResponses
        );
    }
}