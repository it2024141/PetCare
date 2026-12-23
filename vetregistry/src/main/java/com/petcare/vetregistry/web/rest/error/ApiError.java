package com.petcare.vetregistry.web.rest.error;

import java.time.Instant;

// Δομημένο error response
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path) {
}
