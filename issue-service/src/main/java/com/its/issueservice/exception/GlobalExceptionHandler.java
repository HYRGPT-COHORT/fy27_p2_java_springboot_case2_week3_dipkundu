// filename: GlobalExceptionHandler.java
package com.its.issueservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler for ALL controllers in Issue Service.
 *
 * @RestControllerAdvice:
 * - Intercepts every exception thrown by any @RestController
 * - Converts exceptions to clean JSON error responses
 * - Prevents raw Java stack traces from reaching the client
 *
 * Without this, a missing issue would return a 500 error with a
 * full Java stack trace. With this, it returns a clean 404 JSON.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ── Handler 1: Issue not found ────────────────────────────────────────────

    /**
     * Triggered when: issueRepository.findById() returns empty
     * HTTP Response: 404 Not Found
     *
     * Example response:
     * {
     *   "timestamp": "2025-01-15T10:30:00",
     *   "status": 404,
     *   "error": "Not Found",
     *   "message": "Issue not found with ID: 99"
     * }
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(
            ResourceNotFoundException ex) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // ── Handler 2: Business rule violation ────────────────────────────────────

    /**
     * Triggered when: business logic detects invalid request
     * HTTP Response: 400 Bad Request
     */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(
            BadRequestException ex) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // ── Handler 3: @Valid annotation failures ─────────────────────────────────

    /**
     * Triggered when: @Valid fails on @RequestBody (missing required fields)
     * HTTP Response: 400 Bad Request with per-field error messages
     *
     * Example response:
     * {
     *   "status": 400,
     *   "message": "Validation failed",
     *   "errors": {
     *     "summary": "Summary is required",
     *     "projectId": "Project ID is required"
     *   }
     * }
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        // Collect each field's error message separately
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("message", "Validation failed — check 'errors' for details");
        body.put("errors", fieldErrors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // ── Handler 4: All other unexpected errors ────────────────────────────────

    /**
     * Triggered when: any unhandled exception occurs
     * HTTP Response: 500 Internal Server Error
     * Prevents full stack trace from leaking to clients
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {
        return buildErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred. Please contact support."
        );
    }

    // ── Helper: builds standard error response body ───────────────────────────

    /**
     * All error responses follow the same JSON structure.
     * Consistent format makes it easy for frontend to handle errors.
     */
    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status, String message) {

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase()); // e.g., "Not Found"
        body.put("message", message);

        return ResponseEntity.status(status).body(body);
    }
}
