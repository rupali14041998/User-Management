package com.petworld.exception;

public class UnauthorisedException extends RuntimeException {

    private String message;

    public UnauthorisedException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
