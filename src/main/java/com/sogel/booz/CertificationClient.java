package com.sogel.booz;

import com.sogel.booz.blockchain.CertificationBlockchainService;
import com.sogel.booz.config.CertificationConfig;
import com.sogel.booz.license.LicenseValidator;
import com.sogel.booz.model.*;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;

/**
 * Primary SDK entry point.
 * Automatically configured by Spring Boot when the SDK is on the classpath.
 * To use it, simply autowire this class in your application.
 *
 * <pre>
 * {@code
 * @Autowired
 * private CertificationClient client;
 *
 * CertificationResult result = client.certify(request, credentials);
 * }
 * </pre>
 */
@Service
public class CertificationClient {

    private final CertificationBlockchainService blockchainService;
    private final CertificationConfig config;

    public CertificationClient(CertificationBlockchainService blockchainService,
                               CertificationConfig config,
                               LicenseValidator licenseValidator) {
        // LicenseValidator is injected to enforce license at startup;
        // we don't need to keep the reference.
        this.blockchainService = blockchainService;
        this.config = config;
    }

    /**
     * Certify a document on the blockchain.
     *
     * @param request     the document data and metadata
     * @param credentials Web3j credentials (private key) of an authorized issuer
     * @return certification result containing tx hash and block number
     */
    public CertificationResult certify(CertificationRequest request, Credentials credentials) {
        return blockchainService.certify(request, credentials);
    }

    /**
     * Verify whether the given content matches the certified hash on‑chain.
     * The document is identified by its unique documentId.
     *
     * @param content    raw file content
     * @param documentId the document identifier used during certification
     * @return verification result with authenticity flag and hash details
     */
    public VerificationResult verify(byte[] content, String documentId) {
        return blockchainService.verify(content, documentId);
    }

    /**
     * Retrieve stored metadata for the latest version of a document.
     *
     * @param documentId the document identifier
     * @return document info (hash, timestamp, file metadata)
     */
    public DocumentInfo getDocumentInfo(String documentId) {
        return blockchainService.getDocumentInfo(documentId);
    }

    // Additional helper methods could be exposed here (e.g., registerIssuer)
}