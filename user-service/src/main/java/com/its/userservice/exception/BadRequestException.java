// filename: BadRequestException.java
package com.its.userservice.exception;

/** Thrown for invalid input, duplicate data, or violated business rules */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
