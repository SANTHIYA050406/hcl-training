
package com.vehicle_service.vehicle_service.inventory.repository;

import com.vehicle_service.vehicle_service.inventory.entity.InventoryPart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface InventoryRepository
        extends JpaRepository<InventoryPart, Long> {

    boolean existsByPartNumber(String partNumber);

    boolean existsByPartNumberAndPartIdNot(
            String partNumber, Long partId);

    Page<InventoryPart> findByPartNameContainingIgnoreCase(
            String partName, Pageable pageable);

    @Query("SELECT p FROM InventoryPart p WHERE p.stockQuantity <= p.reorderLevel")
    Page<InventoryPart> findLowStockParts(Pageable pageable);
}
