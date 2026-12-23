package com.petcare.vetregistry.core.service.impl;

import com.petcare.vetregistry.core.model.License;
import com.petcare.vetregistry.core.model.LicenseStatus;
import com.petcare.vetregistry.core.model.VerificationResult;
import com.petcare.vetregistry.core.model.Verification;
import com.petcare.vetregistry.core.service.LicenseService;
import com.petcare.vetregistry.core.service.VerificationService;
import com.petcare.vetregistry.core.service.exception.LicenseNotFoundException;
import com.petcare.vetregistry.core.service.exception.VerificationConflictException;
import com.petcare.vetregistry.core.service.exception.VerificationRejectedException;
import com.petcare.vetregistry.core.service.model.VerificationRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

@Service
public class VerificationServiceImpl implements VerificationService {

    // το αίτημα μετά την "κανονικοποίηση" (χωρίς κενά, με πεζά)
    private record Normalized(String licenseNumber, String firstName, String lastName) {
    }

    // τι αποθηκεύτηκε για ένα Idempotency-Key
    private record Entry(Normalized request, Verification verification) {
    }

    private final LicenseService licenseService;

    // Idempotency-Key -> τι έγινε με αυτό το key
    private final Map<String, Entry> byKey = new HashMap<>();

    // αριθμός άδειας -> id της επαλήθευσης που ήδη έγινε
    private final Map<String, String> verificationByLicense = new HashMap<>();

    public VerificationServiceImpl(LicenseService licenseService) {
        this.licenseService = licenseService;
    }

    @Override
    public synchronized VerificationResult verify(String idempotencyKey, VerificationRequest request) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new IllegalArgumentException("Idempotency-Key must not be blank");
        }
        String key = idempotencyKey.trim();
        Normalized normalized = normalize(request);

        // 1. Ξανάρθε ίδιο key;
        Entry existing = byKey.get(key);
        if (existing != null) {
            if (existing.request().equals(normalized)) {
                return new VerificationResult(existing.verification(), false); // ίδιο αίτημα: ίδια απάντηση
            }
            throw new VerificationConflictException(
                    "Idempotency-Key was already used with a different request");
        }

        // 2. Υπάρχει η άδεια;
        License license = licenseService.findByLicenseNumber(normalized.licenseNumber())
                .orElseThrow(() -> new LicenseNotFoundException(normalized.licenseNumber()));

        // 3. Είναι ενεργή και ταιριάζουν τα ονόματα;
        if (license.status() != LicenseStatus.ACTIVE) {
            throw new VerificationRejectedException("License is not active");
        }
        if (!normalized.firstName().equals(clean(license.firstName()))
                || !normalized.lastName().equals(clean(license.lastName()))) {
            throw new VerificationRejectedException("Name does not match the registry record");
        }

        // 4. Έχει ήδη επαληθευτεί με άλλο αίτημα;
        if (verificationByLicense.containsKey(license.licenseNumber())) {
            throw new VerificationConflictException("License has already been verified");
        }

        // 5. Όλα καλά: δημιουργία και αποθήκευση
        Verification verification = new Verification(
                "ver-" + UUID.randomUUID().toString().substring(0, 8),
                license.licenseNumber(),
                license.firstName(),
                license.lastName(),
                Instant.now());

        byKey.put(key, new Entry(normalized, verification));
        verificationByLicense.put(license.licenseNumber(), verification.verificationId());
        return new VerificationResult(verification, true);
    }

    private Normalized normalize(VerificationRequest request) {
        return new Normalized(
                request.licenseNumber().trim().toUpperCase(Locale.ROOT),
                clean(request.firstName()),
                clean(request.lastName()));
    }

    private String clean(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }
}
