// filename: UnauthorizedException.java
package com.its.userservice.exception;

/** Thrown when login credentials are invalid */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
