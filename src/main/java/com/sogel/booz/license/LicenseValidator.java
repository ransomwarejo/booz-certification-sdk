package com.sogel.booz.license;

import com.sogel.booz.config.CertificationConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class LicenseValidator {

    private static final Logger log = LoggerFactory.getLogger(LicenseValidator.class);

    private final CertificationConfig config;

    public LicenseValidator(CertificationConfig config) {
        this.config = config;
    }

    @PostConstruct
    public void validate() {
        String licenseKey = config.getLicenseKey();
        if (licenseKey == null || licenseKey.isBlank()) {
            throw new IllegalStateException("Missing certification.licenseKey. A valid license is required.");
        }

        // Example: license key must be a specific hash (you can replace this logic)
        if (!isValidLicense(licenseKey)) {
            throw new IllegalStateException("Invalid license key");
        }
        log.info("License validated successfully");
    }

    private boolean isValidLicense(String key) {
        // For demonstration, accept any non-empty key.
        // In production, verify against a list, a signature, or a remote server.
        return true; // placeholder
    }
}