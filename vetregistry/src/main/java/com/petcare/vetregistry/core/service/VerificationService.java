package com.petcare.vetregistry.core.service;

import com.petcare.vetregistry.core.model.VerificationResult;
import com.petcare.vetregistry.core.service.model.VerificationRequest;

public interface VerificationService {

    VerificationResult verify(String idempotencyKey, VerificationRequest request);
}
