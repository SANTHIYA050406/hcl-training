package com.vehicle_service.vehicle_service.exception;

import com.vehicle_service.vehicle_service.billing.controller.InvoiceController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice(assignableTypes = InvoiceController.class)
public class InvoiceExceptionHandler {

    @ExceptionHandler(InvoiceNotFoundException.class)
    public ResponseEntity<InvoiceErrorResponse> handleNotFound(
            InvoiceNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new InvoiceErrorResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(DuplicateInvoiceException.class)
    public ResponseEntity<InvoiceErrorResponse> handleDuplicate(
            DuplicateInvoiceException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new InvoiceErrorResponse(409, ex.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<InvoiceErrorResponse> handleInvalidState(
            IllegalStateException ex) {

        return ResponseEntity.badRequest()
                .body(new InvoiceErrorResponse(400, ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<InvoiceErrorResponse> handleInvalidArgument(
            IllegalArgumentException ex) {

        return ResponseEntity.badRequest()
                .body(new InvoiceErrorResponse(400, ex.getMessage()));
    }
}