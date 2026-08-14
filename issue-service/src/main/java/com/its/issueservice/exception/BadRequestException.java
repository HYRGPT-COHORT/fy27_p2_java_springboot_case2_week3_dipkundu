// filename: BadRequestException.java
package com.its.issueservice.exception;

/**
 * Custom exception thrown for invalid business rules.
 *
 * Examples:
 * - Assigning an issue to a non-existent user
 * - Setting status to an invalid transition
 * - Missing required fields not caught by @Valid
 *
 * Returns HTTP 400 Bad Request when thrown.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
