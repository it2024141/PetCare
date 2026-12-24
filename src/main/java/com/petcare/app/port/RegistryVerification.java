package com.petcare.app.port;

import java.time.Instant;

public record RegistryVerification(
        String verificationId,
        String licenseNumber,
        Instant verifiedAt) {
}
