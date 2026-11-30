package com.farmervoiceai.farmervoiceai.service;

public class GeminiServiceUnavailableException extends RuntimeException {

    public GeminiServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}