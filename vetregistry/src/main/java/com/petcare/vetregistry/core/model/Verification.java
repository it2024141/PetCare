package com.petcare.vetregistry.core.model;

import java.time.Instant;

// Κρατάει το registry μετά από κάθε επιτυχή επαλήθευση
public record Verification(
        String verificationId,
        String licenseNumber,
        String firstName,
        String lastName,
        Instant verifiedAt) {
}
