package com.twilliosms.exception;

public class TwilioApiException extends RuntimeException {

    public TwilioApiException(String message) {
        super(message);
    }

    public TwilioApiException(String message, Throwable cause) {
        super(message, cause);
    }
}