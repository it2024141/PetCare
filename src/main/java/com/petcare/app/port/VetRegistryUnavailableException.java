package com.petcare.app.port;

public class VetRegistryUnavailableException extends RuntimeException {

    public VetRegistryUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
