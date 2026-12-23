package com.petcare.vetregistry.core.service.exception;

// Exception όταν η άδεια δεν υπάρχει στο μητρώο -> 404 HTTP
public class LicenseNotFoundException extends RuntimeException {

    public LicenseNotFoundException(String licenseNumber) {
        super("License not found: " + licenseNumber);
    }
}
