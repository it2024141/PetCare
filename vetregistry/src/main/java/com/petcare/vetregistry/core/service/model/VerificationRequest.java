package com.petcare.vetregistry.core.service.model;

import jakarta.validation.constraints.NotBlank;

public record VerificationRequest(
        @NotBlank String licenseNumber,
        @NotBlank String firstName,
        @NotBlank String lastName) {
}