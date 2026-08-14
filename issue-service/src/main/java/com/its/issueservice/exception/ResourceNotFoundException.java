// filename: ResourceNotFoundException.java
package com.its.issueservice.exception;

/**
 * Custom exception thrown when an issue cannot be found.
 *
 * Example usage:
 *   throw new ResourceNotFoundException("Issue not found with ID: " + id);
 *
 * This gets caught by GlobalExceptionHandler and converted to:
 * {
 *   "status": 404,
 *   "message": "Issue not found with ID: 99"
 * }
 *
 * Extends RuntimeException → unchecked, no need to declare in throws clause
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
