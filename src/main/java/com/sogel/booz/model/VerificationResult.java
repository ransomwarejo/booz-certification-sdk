package com.sogel.booz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.Instant;

public final class VerificationResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private final boolean authentic;
    @NotBlank
    private final String documentId;
    private final Hash storedHash;
    private final Hash computedHash;
    @NotBlank
    private final String message;
    @NotNull
    private final Instant timestamp;

    private VerificationResult(Builder builder) {
        this.authentic = builder.authentic;
        this.documentId = builder.documentId;
        this.storedHash = builder.storedHash;
        this.computedHash = builder.computedHash;
        this.message = builder.message;
        this.timestamp = builder.timestamp;
    }

    public boolean isAuthentic() { return authentic; }
    public String getDocumentId() { return documentId; }
    public Hash getStoredHash() { return storedHash; }
    public Hash getComputedHash() { return computedHash; }
    public String getMessage() { return message; }
    public Instant getTimestamp() { return timestamp; }

    // Méthodes statiques de construction rapide
    public static Builder authentic(String documentId, Hash storedHash, Hash computedHash) {
        return new Builder(documentId, true)
                .storedHash(storedHash)
                .computedHash(computedHash)
                .message("Document is authentic");
    }

    public static Builder forged(String documentId, Hash computedHash) {
        return new Builder(documentId, false)
                .computedHash(computedHash)
                .message("Document does not match blockchain record");
    }

    public static Builder notFound(String documentId) {
        return new Builder(documentId, false)
                .message("Document not found on the blockchain");
    }

    // Builder public
    public static class Builder {
        private final String documentId;
        private final boolean authentic;
        private Hash storedHash;
        private Hash computedHash;
        private String message;
        private Instant timestamp = Instant.now();

        private Builder(String documentId, boolean authentic) {
            this.documentId = documentId;
            this.authentic = authentic;
        }

        public Builder storedHash(Hash storedHash) { this.storedHash = storedHash; return this; }
        public Builder computedHash(Hash computedHash) { this.computedHash = computedHash; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder timestamp(Instant timestamp) { this.timestamp = timestamp; return this; }

        public VerificationResult build() {
            if (documentId == null || documentId.isBlank()) throw new IllegalArgumentException("documentId required");
            if (message == null) message = authentic ? "Document is authentic" : "Document verification failed";
            return new VerificationResult(this);
        }
    }
}