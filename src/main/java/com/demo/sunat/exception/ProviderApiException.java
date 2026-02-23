package com.demo.sunat.exception;

public class ProviderApiException extends RuntimeException {
    private final int statusCode;

    public ProviderApiException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
