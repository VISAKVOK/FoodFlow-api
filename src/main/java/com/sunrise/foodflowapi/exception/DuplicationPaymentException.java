package com.sunrise.foodflowapi.exception;

public class DuplicationPaymentException extends RuntimeException {
    public DuplicationPaymentException(String message) {
        super(message);
    }
}
