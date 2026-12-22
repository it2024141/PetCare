package com.petcare.vetregistry.web.rest;

import com.petcare.vetregistry.core.service.LicenseService;
import com.petcare.vetregistry.core.service.model.LicenseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/licenses")
public class LicenseResource {

    private final LicenseService licenseService;

    public LicenseResource(LicenseService licenseService) {
        this.licenseService = licenseService;
    }

    @GetMapping("/{licenseNumber}")
    public ResponseEntity<LicenseResponse> getLicense(@PathVariable String licenseNumber) {
        return licenseService.findByLicenseNumber(licenseNumber)
                .map(LicenseResponse::from)
                .map(ResponseEntity::ok) // βρέθηκε: 200
                .orElseGet(() -> ResponseEntity.notFound().build()); // δεν βρέθηκε: 404
    }
}