package com.petcare.vetregistry.core.service.impl;

import com.petcare.vetregistry.core.model.License;
import com.petcare.vetregistry.core.model.LicenseStatus;
import com.petcare.vetregistry.core.service.LicenseService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LicenseServiceImpl implements LicenseService {

    // αριθμός άδειας -> εγγραφή του μητρώου
    /* Concurrent Hash Map γιατί αντέχει πολλά αιτήματα ταυτόχρονα,
    και ο server εξυπηρετεί πολλούς clients παράλληλα. */
    private final Map<String, License> licenses = new ConcurrentHashMap<>();

    public LicenseServiceImpl() {
        add(new License("VET-1001", "Nikos", "Georgiou", LicenseStatus.ACTIVE));
        add(new License("VET-1002", "Eleni", "Nikolaou", LicenseStatus.ACTIVE));
        add(new License("VET-1003", "Petros", "Alexiou", LicenseStatus.SUSPENDED));
    }

    private void add(License license) {
        licenses.put(license.licenseNumber(), license);
    }

    @Override
    public Optional<License> findByLicenseNumber(String licenseNumber) {
        if (licenseNumber == null) {
            return Optional.empty();
        }
        // ο αριθμός άδειας συγκρίνεται χωρίς κενά και χωρίς διάκριση κεφαλαίων
        return Optional.ofNullable(licenses.get(licenseNumber.trim().toUpperCase()));
    }
}
