package com.petcare.vetregistry.core.service.model;

import com.petcare.vetregistry.core.model.Verification;

import java.time.Instant;

public record VerificationResponse(
        String verificationId,
        String licenseNumber,
        Instant verifiedAt) {

    public static VerificationResponse from(Verification verification) {
        return new VerificationResponse(
                verification.verificationId(),
                verification.licenseNumber(),
                verification.verifiedAt());
    }
}