package com.petcare.vetregistry.core.model;

public record License(
        String licenseNumber,
        String firstName,
        String lastName,
        LicenseStatus status) {

}
