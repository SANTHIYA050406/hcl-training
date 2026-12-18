
package com.vehicle_service.vehicle_service.billing.service;

import com.vehicle_service.vehicle_service.billing.dto.*;
import com.vehicle_service.vehicle_service.billing.entity.*;
import com.vehicle_service.vehicle_service.billing.repository.InvoiceRepository;
import com.vehicle_service.vehicle_service.exception.InvoiceNotFoundException;
import com.vehicle_service.vehicle_service.exception.DuplicateInvoiceException;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;

    @Override
    public InvoiceResponseDTO createInvoice(InvoiceRequestDTO request) {

        if (invoiceRepository.existsByJobCardId(request.getJobCardId())) {
            throw new DuplicateInvoiceException(
                    "Invoice already exists for this job card");
        }

        Invoice invoice = new Invoice();

        invoice.setJobCardId(request.getJobCardId());
        invoice.setLabourAmount(request.getLabourAmount());
        invoice.setTaxAmount(request.getTaxAmount());
        invoice.setPaymentStatus("UNPAID");

        calculateItems(invoice, request.getItems());

        return convertToResponse(invoiceRepository.save(invoice));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<InvoiceResponseDTO> getAllInvoices(int page, int size) {

        return invoiceRepository.findAll(
                        PageRequest.of(page, size,
                                Sort.by("invoiceId").descending()))
                .map(this::convertToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponseDTO getInvoiceById(Long invoiceId) {

        return convertToResponse(getInvoice(invoiceId));
    }

    @Override
    public InvoiceResponseDTO updateInvoice(
            Long invoiceId, InvoiceRequestDTO request) {

        Invoice invoice = getInvoice(invoiceId);

        if ("PAID".equalsIgnoreCase(invoice.getPaymentStatus())) {
            throw new IllegalStateException(
                    "Paid invoices cannot be updated");
        }

        if (!invoice.getJobCardId().equals(request.getJobCardId())
                && invoiceRepository.existsByJobCardId(request.getJobCardId())) {

            throw new DuplicateInvoiceException(
                    "Invoice already exists for this job card");
        }

        invoice.setJobCardId(request.getJobCardId());
        invoice.setLabourAmount(request.getLabourAmount());
        invoice.setTaxAmount(request.getTaxAmount());

        calculateItems(invoice, request.getItems());

        return convertToResponse(invoiceRepository.save(invoice));
    }

    @Override
    public void deleteInvoice(Long invoiceId) {

        Invoice invoice = getInvoice(invoiceId);
        invoiceRepository.delete(invoice);
    }

    @Override
    public InvoiceResponseDTO updatePaymentStatus(
            Long invoiceId, String status) {

        Invoice invoice = getInvoice(invoiceId);

        if (status == null || !List.of("PAID", "UNPAID", "PARTIAL")
                .contains(status.toUpperCase())) {

            throw new IllegalArgumentException(
                    "Invalid payment status. Use PAID, UNPAID or PARTIAL");
        }

        invoice.setPaymentStatus(status.toUpperCase());

        return convertToResponse(invoiceRepository.save(invoice));
    }

    private Invoice getInvoice(Long invoiceId) {

        return invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new InvoiceNotFoundException(
                        "Invoice not found with ID: " + invoiceId));
    }

    private void calculateItems(
            Invoice invoice, List<InvoiceItemRequestDTO> requestItems) {

        invoice.getItems().clear();

        BigDecimal partsAmount = BigDecimal.ZERO;

        for (InvoiceItemRequestDTO requestItem : requestItems) {

            BigDecimal totalPrice = requestItem.getUnitPrice()
                    .multiply(BigDecimal.valueOf(requestItem.getQuantity()));

            InvoiceItem item = new InvoiceItem();

            item.setInvoice(invoice);
            item.setItemDescription(requestItem.getItemDescription());
            item.setQuantity(requestItem.getQuantity());
            item.setUnitPrice(requestItem.getUnitPrice());
            item.setTotalPrice(totalPrice);

            invoice.getItems().add(item);

            partsAmount = partsAmount.add(totalPrice);
        }

        invoice.setPartsAmount(partsAmount);

        BigDecimal grandTotal = invoice.getLabourAmount()
                .add(partsAmount)
                .add(invoice.getTaxAmount());

        invoice.setGrandTotal(grandTotal);
    }

    private InvoiceResponseDTO convertToResponse(Invoice invoice) {

        List<InvoiceItemResponseDTO> items = new ArrayList<>();

        for (InvoiceItem item : invoice.getItems()) {

            items.add(new InvoiceItemResponseDTO(
                    item.getInvoiceItemId(),
                    item.getItemDescription(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getTotalPrice()
            ));
        }

        return new InvoiceResponseDTO(
                invoice.getInvoiceId(),
                invoice.getJobCardId(),
                invoice.getInvoiceDate(),
                invoice.getLabourAmount(),
                invoice.getPartsAmount(),
                invoice.getTaxAmount(),
                invoice.getGrandTotal(),
                invoice.getPaymentStatus(),
                items
        );
    }
}
