package com.vehicle_service.vehicle_service.billing.service;

import com.vehicle_service.vehicle_service.billing.dto.InvoiceRequestDTO;
import com.vehicle_service.vehicle_service.billing.dto.InvoiceResponseDTO;
import org.springframework.data.domain.Page;

public interface InvoiceService {

    InvoiceResponseDTO createInvoice(InvoiceRequestDTO request);

    Page<InvoiceResponseDTO> getAllInvoices(int page, int size);

    InvoiceResponseDTO getInvoiceById(Long invoiceId);

    InvoiceResponseDTO updateInvoice(Long invoiceId, InvoiceRequestDTO request);

    void deleteInvoice(Long invoiceId);

    InvoiceResponseDTO updatePaymentStatus(Long invoiceId, String status);
}