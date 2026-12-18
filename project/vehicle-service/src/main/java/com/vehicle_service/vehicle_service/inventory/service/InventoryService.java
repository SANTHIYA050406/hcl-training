
package com.vehicle_service.vehicle_service.inventory.service;

import com.vehicle_service.vehicle_service.inventory.dto.InventoryRequestDTO;
import com.vehicle_service.vehicle_service.inventory.dto.InventoryResponseDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InventoryService {

    InventoryResponseDTO addPart(InventoryRequestDTO dto);

    Page<InventoryResponseDTO> getAllParts(Pageable pageable);

    InventoryResponseDTO getPartById(Long partId);

    InventoryResponseDTO updatePart(
            Long partId, InventoryRequestDTO dto);

    void deletePart(Long partId);

    Page<InventoryResponseDTO> searchParts(
            String partName, Pageable pageable);

    Page<InventoryResponseDTO> getLowStockParts(Pageable pageable);
}
