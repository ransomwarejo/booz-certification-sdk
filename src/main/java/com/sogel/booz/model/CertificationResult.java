package com.sogel.booz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigInteger;
import java.time.Instant;

/**
 * Result of a document certification transaction.
 * Contains blockchain reference, success status and timestamp.
 */
public final class CertificationResult implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private final String documentId;

    @NotBlank
    private final String transactionHash;

    @NotNull
    private final BigInteger blockNumber;

    private final boolean success;

    @NotBlank
    private final String message;

    @NotNull
    private final Instant timestamp;

    private CertificationResult(Builder builder) {
        this.documentId = builder.documentId;
        this.transactionHash = builder.transactionHash;
        this.blockNumber = builder.blockNumber;
        this.success = builder.success;
        this.message = builder.message;
        this.timestamp = builder.timestamp;
    }

    // getters
    public String getDocumentId() { return documentId; }
    public String getTransactionHash() { return transactionHash; }
    public BigInteger getBlockNumber() { return blockNumber; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }

    public static Builder success(String documentId, String txHash, BigInteger blockNumber) {
        return new Builder(documentId, txHash, blockNumber, true);
    }

    public static Builder failure(String documentId, String message) {
        return new Builder(documentId, null, null, false).message(message);
    }

    public static class Builder {
        private final String documentId;
        private final String transactionHash;
        private final BigInteger blockNumber;
        private final boolean success;
        private String message;
        private Instant timestamp = Instant.now();

        private Builder(String documentId, String transactionHash, BigInteger blockNumber, boolean success) {
            this.documentId = documentId;
            this.transactionHash = transactionHash;
            this.blockNumber = blockNumber;
            this.success = success;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder timestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public CertificationResult build() {
            if (documentId == null || documentId.isBlank()) throw new IllegalArgumentException("documentId is required");
            if (message == null && !success) message = "Unknown error";
            if (message == null && success) message = "Certification successful";
            return new CertificationResult(this);
        }
    }
}