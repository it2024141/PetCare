package com.petcare.vetregistry.core.service.model;

import com.petcare.vetregistry.core.model.License;
import com.petcare.vetregistry.core.model.LicenseStatus;

public record LicenseResponse(
        String licenseNumber,
        String firstName,
        String lastName,
        LicenseStatus status) {

    public static LicenseResponse from(License license) {
        return new LicenseResponse(
                license.licenseNumber(),
                license.firstName(),
                license.lastName(),
                license.status());
    }
}