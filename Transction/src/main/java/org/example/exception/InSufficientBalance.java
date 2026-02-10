package org.example.exception;

public class InSufficientBalance extends RuntimeException {
    public InSufficientBalance(String message) {
        super(message);
    }
}
