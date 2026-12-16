package com.example.clashroyaledraft.controller;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/** Maps errors from the upstream Clash Royale API to meaningful HTTP statuses. */
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, String>> handleFeign(FeignException e) {
        HttpStatus status;
        String message;
        switch (e.status()) {
            case 404 -> {
                status = HttpStatus.NOT_FOUND;
                message = "Player not found";
            }
            case 403, 401 -> {
                status = HttpStatus.BAD_GATEWAY;
                message = "Upstream rejected the API token (invalid token or IP not allowed)";
            }
            case 429 -> {
                status = HttpStatus.TOO_MANY_REQUESTS;
                message = "Upstream rate limit exceeded";
            }
            default -> {
                status = HttpStatus.BAD_GATEWAY;
                message = "Upstream Clash Royale API error";
            }
        }
        return ResponseEntity.status(status).body(Map.of("error", message));
    }
}
