
package com.vehicle_service.vehicle_service.inventory.controller;

import com.vehicle_service.vehicle_service.inventory.dto.InventoryRequestDTO;
import com.vehicle_service.vehicle_service.inventory.dto.InventoryResponseDTO;
import com.vehicle_service.vehicle_service.inventory.service.InventoryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Validated
public class InventoryController {

    private final InventoryService inventoryService;

    // Add part
    @PostMapping
    public ResponseEntity<InventoryResponseDTO> addPart(
            @Valid @RequestBody InventoryRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inventoryService.addPart(dto));
    }

    // Get all parts with pagination and sorting
    @GetMapping
    public ResponseEntity<Page<InventoryResponseDTO>> getAllParts(

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page cannot be negative")
            int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Size must be at least 1")
            int size,

            @RequestParam(defaultValue = "partId")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction) {

        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100");
        }

        Set<String> allowedSortFields = Set.of(
                "partId", "partName", "partNumber",
                "stockQuantity", "unitPrice", "reorderLevel"
        );

        if (!allowedSortFields.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field");
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new IllegalArgumentException(
                    "Direction must be either asc or desc");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                inventoryService.getAllParts(pageable));
    }

    // Get part by ID
    @GetMapping("/{partId}")
    public ResponseEntity<InventoryResponseDTO> getPartById(
            @PathVariable @Min(1) Long partId) {

        return ResponseEntity.ok(
                inventoryService.getPartById(partId));
    }

    // Update part
    @PutMapping("/{partId}")
    public ResponseEntity<InventoryResponseDTO> updatePart(
            @PathVariable @Min(1) Long partId,
            @Valid @RequestBody InventoryRequestDTO dto) {

        return ResponseEntity.ok(
                inventoryService.updatePart(partId, dto));
    }

    // Delete part
    @DeleteMapping("/{partId}")
    public ResponseEntity<Void> deletePart(
            @PathVariable @Min(1) Long partId) {

        inventoryService.deletePart(partId);

        return ResponseEntity.noContent().build();
    }

    // Search parts by name
    @GetMapping("/search")
    public ResponseEntity<Page<InventoryResponseDTO>> searchParts(

            @RequestParam
            @NotBlank(message = "Part name is required")
            String partName,

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page cannot be negative")
            int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Size must be at least 1")
            int size) {

        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100");
        }

        Pageable pageable = PageRequest.of(
                page, size, Sort.by("partName").ascending());

        return ResponseEntity.ok(
                inventoryService.searchParts(partName, pageable));
    }

    // Get low-stock parts
    @GetMapping("/low-stock")
    public ResponseEntity<Page<InventoryResponseDTO>> getLowStockParts(

            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page cannot be negative")
            int page,

            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Size must be at least 1")
            int size) {

        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100");
        }

        Pageable pageable = PageRequest.of(
                page, size, Sort.by("partName").ascending());

        return ResponseEntity.ok(
                inventoryService.getLowStockParts(pageable));
    }
}
