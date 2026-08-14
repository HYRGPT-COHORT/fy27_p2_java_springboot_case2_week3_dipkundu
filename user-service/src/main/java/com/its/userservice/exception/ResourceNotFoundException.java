// filename: ResourceNotFoundException.java
package com.its.userservice.exception;

/** Thrown when a requested resource (user, project, issue) does not exist */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
