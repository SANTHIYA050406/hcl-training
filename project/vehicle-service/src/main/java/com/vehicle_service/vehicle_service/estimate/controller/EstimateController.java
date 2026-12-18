package com.vehicle_service.vehicle_service.estimate.controller;

import com.vehicle_service.vehicle_service.estimate.dto.EstimateRequestDTO;
import com.vehicle_service.vehicle_service.estimate.dto.EstimateResponseDTO;
import com.vehicle_service.vehicle_service.estimate.service.EstimateService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estimates")
@RequiredArgsConstructor
@Validated
public class EstimateController {

    private final EstimateService estimateService;

    // Create estimate
    @PostMapping
    public ResponseEntity<EstimateResponseDTO> createEstimate(
            @Valid @RequestBody EstimateRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(estimateService.createEstimate(request));
    }

    // Get all estimates with pagination
    @GetMapping
    public ResponseEntity<Page<EstimateResponseDTO>> getAllEstimates(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {

        if (size > 100) {
            throw new IllegalArgumentException("Page size cannot exceed 100");
        }

        return ResponseEntity.ok(
                estimateService.getAllEstimates(page, size));
    }

    // Get estimate by ID
    @GetMapping("/{estimateId}")
    public ResponseEntity<EstimateResponseDTO> getEstimateById(
            @PathVariable @Min(1) Long estimateId) {

        return ResponseEntity.ok(
                estimateService.getEstimateById(estimateId));
    }

    // Update estimate
    @PutMapping("/{estimateId}")
    public ResponseEntity<EstimateResponseDTO> updateEstimate(
            @PathVariable @Min(1) Long estimateId,
            @Valid @RequestBody EstimateRequestDTO request) {

        return ResponseEntity.ok(
                estimateService.updateEstimate(estimateId, request));
    }

    // Delete estimate
    @DeleteMapping("/{estimateId}")
    public ResponseEntity<Void> deleteEstimate(
            @PathVariable @Min(1) Long estimateId) {

        estimateService.deleteEstimate(estimateId);
        return ResponseEntity.noContent().build();
    }

    // Approve estimate
    @PatchMapping("/{estimateId}/approve")
    public ResponseEntity<EstimateResponseDTO> approveEstimate(
            @PathVariable @Min(1) Long estimateId) {

        return ResponseEntity.ok(
                estimateService.approveEstimate(estimateId));
    }
}