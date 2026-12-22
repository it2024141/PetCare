package com.petcare.vetregistry.core.service;

import com.petcare.vetregistry.core.model.License;

import java.util.Optional;

public interface LicenseService {

    Optional<License> findByLicenseNumber(String licenseNumber);
}
