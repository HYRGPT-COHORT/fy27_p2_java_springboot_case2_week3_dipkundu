// filename: BadRequestException.java
package com.its.projectservice.exception;

/**
 * Thrown when the request contains invalid data or
 * violates a business rule.
 *
 * Examples:
 * - End date is before start date
 * - Project name already exists
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
