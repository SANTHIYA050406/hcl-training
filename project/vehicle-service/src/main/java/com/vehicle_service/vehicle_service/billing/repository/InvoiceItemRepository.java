package com.vehicle_service.vehicle_service.billing.repository;

import com.vehicle_service.vehicle_service.billing.entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {
}