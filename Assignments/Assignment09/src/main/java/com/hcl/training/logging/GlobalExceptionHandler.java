package com.hcl.training.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        String fields = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField())
                .distinct()
                .collect(Collectors.joining(","));
        log.warn("Request validation failed fields={} requestId={}", fields, MDC.get("requestId"));
        return ResponseEntity.badRequest().body(Map.of(
                "error", "Validation failed",
                "fields", fields,
                "requestId", safeRequestId()
        ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleServiceFailure(Exception ex) {
        log.error("Request processing failed requestId={} exceptionType={}",
                safeRequestId(), ex.getClass().getSimpleName());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "An internal error occurred", "requestId", safeRequestId()));
    }

    private String safeRequestId() {
        String requestId = MDC.get("requestId");
        return requestId == null ? "unavailable" : requestId;
    }
}