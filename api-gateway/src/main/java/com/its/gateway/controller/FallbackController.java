// filename: FallbackController.java
package com.its.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Fallback controller invoked when a downstream service is unavailable.
 * Provides graceful degradation instead of raw errors.
 */
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/users")
    public ResponseEntity<Map<String, String>> usersFallback() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(Map.of(
                "status", "503",
                "message", "User Service is currently unavailable. Please try again later."
            ));
    }

    @GetMapping("/projects")
    public ResponseEntity<Map<String, String>> projectsFallback() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(Map.of(
                "status", "503",
                "message", "Project Service is currently unavailable. Please try again later."
            ));
    }

    @GetMapping("/issues")
    public ResponseEntity<Map<String, String>> issuesFallback() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(Map.of(
                "status", "503",
                "message", "Issue Service is currently unavailable. Please try again later."
            ));
    }
}
