package com.petcare.vetregistry.web.rest;

import com.petcare.vetregistry.core.model.VerificationResult;
import com.petcare.vetregistry.core.service.VerificationService;
import com.petcare.vetregistry.core.service.model.VerificationRequest;
import com.petcare.vetregistry.core.service.model.VerificationResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vet-verifications")
public class VerificationResource {

    private final VerificationService verificationService;

    public VerificationResource(VerificationService verificationService) {
        this.verificationService = verificationService;
    }

    @PostMapping
    public ResponseEntity<VerificationResponse> verify(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody VerificationRequest request) {

        VerificationResult result = verificationService.verify(idempotencyKey, request);
        VerificationResponse body = VerificationResponse.from(result.verification());

        if (result.created()) {
            return ResponseEntity.status(201).body(body); // νέα επαλήθευση
        }
        return ResponseEntity.ok(body); // επανάληψη του ίδιου αιτήματος
    }
}
