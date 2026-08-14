// filename: ResourceNotFoundException.java
package com.its.projectservice.exception;

/**
 * Thrown when a requested project does not exist in the database.
 * Example: GET /api/projects/999 → project 999 not found
 *
 * Extends RuntimeException so it doesn't need to be declared
 * in method signatures (unchecked exception).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
