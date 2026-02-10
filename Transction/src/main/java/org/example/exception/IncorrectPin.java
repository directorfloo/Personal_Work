package org.example.exception;

public class IncorrectPin extends RuntimeException {
    public IncorrectPin(String message) {
        super(message);
    }
}
