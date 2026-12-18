
package com.vehicle_service.vehicle_service.exception;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class InventoryErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
}
