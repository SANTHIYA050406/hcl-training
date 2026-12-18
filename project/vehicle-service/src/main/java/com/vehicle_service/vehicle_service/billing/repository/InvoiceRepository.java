package com.vehicle_service.vehicle_service.billing.repository;

import com.vehicle_service.vehicle_service.billing.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    boolean existsByJobCardId(Long jobCardId);

    Optional<Invoice> findByJobCardId(Long jobCardId);
}