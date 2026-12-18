
package com.vehicle_service.vehicle_service.inventory.service;

import com.vehicle_service.vehicle_service.inventory.dto.InventoryRequestDTO;
import com.vehicle_service.vehicle_service.inventory.dto.InventoryResponseDTO;
import com.vehicle_service.vehicle_service.inventory.entity.InventoryPart;
import com.vehicle_service.vehicle_service.inventory.repository.InventoryRepository;
import com.vehicle_service.vehicle_service.exception.InventoryNotFoundException;
import com.vehicle_service.vehicle_service.exception.DuplicatePartNumberException;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    // Entity to Response DTO
    private InventoryResponseDTO mapToDTO(InventoryPart part) {

        return new InventoryResponseDTO(
                part.getPartId(),
                part.getPartName(),
                part.getPartNumber(),
                part.getStockQuantity(),
                part.getUnitPrice(),
                part.getReorderLevel()
        );
    }

    // Request DTO to Entity
    private InventoryPart mapToEntity(InventoryRequestDTO dto) {

        InventoryPart part = new InventoryPart();

        part.setPartName(dto.getPartName().trim());
        part.setPartNumber(dto.getPartNumber().trim());
        part.setStockQuantity(dto.getStockQuantity());
        part.setUnitPrice(dto.getUnitPrice());
        part.setReorderLevel(dto.getReorderLevel());

        return part;
    }

    // Add part
    @Override
    public InventoryResponseDTO addPart(InventoryRequestDTO dto) {

        String partNumber = dto.getPartNumber().trim();

        if (inventoryRepository.existsByPartNumber(partNumber)) {
            throw new DuplicatePartNumberException(
                    "Part number already exists: " + partNumber);
        }

        InventoryPart part = mapToEntity(dto);

        InventoryPart savedPart = inventoryRepository.save(part);

        return mapToDTO(savedPart);
    }

    // Get all parts with pagination
    @Override
    @Transactional(readOnly = true)
    public Page<InventoryResponseDTO> getAllParts(Pageable pageable) {

        return inventoryRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    // Get part by ID
    @Override
    @Transactional(readOnly = true)
    public InventoryResponseDTO getPartById(Long partId) {

        InventoryPart part = inventoryRepository.findById(partId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Inventory part not found with ID: " + partId));

        return mapToDTO(part);
    }

    // Update part
    @Override
    public InventoryResponseDTO updatePart(
            Long partId, InventoryRequestDTO dto) {

        InventoryPart existingPart = inventoryRepository.findById(partId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Inventory part not found with ID: " + partId));

        String partNumber = dto.getPartNumber().trim();

        if (inventoryRepository.existsByPartNumberAndPartIdNot(
                partNumber, partId)) {

            throw new DuplicatePartNumberException(
                    "Part number already exists: " + partNumber);
        }

        existingPart.setPartName(dto.getPartName().trim());
        existingPart.setPartNumber(partNumber);
        existingPart.setStockQuantity(dto.getStockQuantity());
        existingPart.setUnitPrice(dto.getUnitPrice());
        existingPart.setReorderLevel(dto.getReorderLevel());

        InventoryPart updatedPart =
                inventoryRepository.save(existingPart);

        return mapToDTO(updatedPart);
    }

    // Delete part
    @Override
    public void deletePart(Long partId) {

        InventoryPart part = inventoryRepository.findById(partId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Inventory part not found with ID: " + partId));

        inventoryRepository.delete(part);
    }

    // Search parts
    @Override
    @Transactional(readOnly = true)
    public Page<InventoryResponseDTO> searchParts(
            String partName, Pageable pageable) {

        return inventoryRepository
                .findByPartNameContainingIgnoreCase(partName, pageable)
                .map(this::mapToDTO);
    }

    // Get low-stock parts
    @Override
    @Transactional(readOnly = true)
    public Page<InventoryResponseDTO> getLowStockParts(
            Pageable pageable) {

        return inventoryRepository.findLowStockParts(pageable)
                .map(this::mapToDTO);
    }
}
