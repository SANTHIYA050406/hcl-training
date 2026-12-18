package com.vehicle_service.vehicle_service.exception;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class InvoiceErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String message;

    public InvoiceErrorResponse(int status, String message) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
    }
}