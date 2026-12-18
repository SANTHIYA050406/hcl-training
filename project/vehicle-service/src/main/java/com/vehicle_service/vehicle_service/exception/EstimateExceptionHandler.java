package com.vehicle_service.vehicle_service.exception;

import com.vehicle_service.vehicle_service.estimate.controller.EstimateController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = EstimateController.class)
public class EstimateExceptionHandler {

    @ExceptionHandler(EstimateNotFoundException.class)
    public ResponseEntity<EstimateErrorResponse> handleNotFound(
            EstimateNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new EstimateErrorResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(DuplicateEstimateException.class)
    public ResponseEntity<EstimateErrorResponse> handleDuplicate(
            DuplicateEstimateException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new EstimateErrorResponse(409, ex.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<EstimateErrorResponse> handleInvalidState(
            IllegalStateException ex) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new EstimateErrorResponse(400, ex.getMessage()));
    }
}