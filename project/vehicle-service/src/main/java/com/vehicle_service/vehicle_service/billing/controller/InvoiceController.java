
package com.vehicle_service.vehicle_service.billing.controller;

import com.vehicle_service.vehicle_service.billing.dto.InvoiceRequestDTO;
import com.vehicle_service.vehicle_service.billing.dto.InvoiceResponseDTO;
import com.vehicle_service.vehicle_service.billing.service.InvoiceService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
@Validated
public class InvoiceController {

    private final InvoiceService invoiceService;

    // Create invoice
    @PostMapping
    public ResponseEntity<InvoiceResponseDTO> createInvoice(
            @Valid @RequestBody InvoiceRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(invoiceService.createInvoice(request));
    }

    // Get all invoices with pagination
    @GetMapping
    public ResponseEntity<Page<InvoiceResponseDTO>> getAllInvoices(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) int size) {

        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size cannot exceed 100");
        }

        return ResponseEntity.ok(
                invoiceService.getAllInvoices(page, size));
    }

    // Get invoice by ID
    @GetMapping("/{invoiceId}")
    public ResponseEntity<InvoiceResponseDTO> getInvoiceById(
            @PathVariable @Min(1) Long invoiceId) {

        return ResponseEntity.ok(
                invoiceService.getInvoiceById(invoiceId));
    }

    // Update invoice
    @PutMapping("/{invoiceId}")
    public ResponseEntity<InvoiceResponseDTO> updateInvoice(
            @PathVariable @Min(1) Long invoiceId,
            @Valid @RequestBody InvoiceRequestDTO request) {

        return ResponseEntity.ok(
                invoiceService.updateInvoice(invoiceId, request));
    }

    // Delete invoice
    @DeleteMapping("/{invoiceId}")
    public ResponseEntity<Void> deleteInvoice(
            @PathVariable @Min(1) Long invoiceId) {

        invoiceService.deleteInvoice(invoiceId);
        return ResponseEntity.noContent().build();
    }

    // Update payment status
    @PatchMapping("/{invoiceId}/payment-status")
    public ResponseEntity<InvoiceResponseDTO> updatePaymentStatus(
            @PathVariable @Min(1) Long invoiceId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                invoiceService.updatePaymentStatus(invoiceId, status));
    }
}
