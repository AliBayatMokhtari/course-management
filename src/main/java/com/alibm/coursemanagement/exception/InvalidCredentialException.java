package com.alibm.coursemanagement.exception;

public class InvalidCredentialException extends RuntimeException {
    public InvalidCredentialException() {
        super("Invalid email or password");
    }
}
