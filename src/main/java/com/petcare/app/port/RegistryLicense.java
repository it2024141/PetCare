package com.petcare.app.port;

public record RegistryLicense(
        String licenseNumber,
        String firstName,
        String lastName,
        RegistryLicenseStatus status) {
}