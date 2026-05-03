package com.sogel.booz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.io.Serializable;
import java.time.Instant;

/**
 * Metadata about a document that has been certified on the blockchain.
 * Contains its hash, timestamps, and file description.
 */
public final class DocumentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private final String documentId;

    @NotBlank
    private final String fileName;

    @NotBlank
    private final String contentType;

    @PositiveOrZero
    private final long size;

    @NotNull
    private final Hash hash;

    @NotNull
    private final Instant createdAt;

    private DocumentInfo(Builder builder) {
        this.documentId = builder.documentId;
        this.fileName = builder.fileName;
        this.contentType = builder.contentType;
        this.size = builder.size;
        this.hash = builder.hash;
        this.createdAt = builder.createdAt;
    }

    // getters
    public String getDocumentId() { return documentId; }
    public String getFileName() { return fileName; }
    public String getContentType() { return contentType; }
    public long getSize() { return size; }
    public Hash getHash() { return hash; }  // immutable, safe to share
    public Instant getCreatedAt() { return createdAt; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String documentId;
        private String fileName;
        private String contentType;
        private long size;
        private Hash hash;
        private Instant createdAt = Instant.now();

        public Builder documentId(String documentId) { this.documentId = documentId; return this; }
        public Builder fileName(String fileName) { this.fileName = fileName; return this; }
        public Builder contentType(String contentType) { this.contentType = contentType; return this; }
        public Builder size(long size) { this.size = size; return this; }
        public Builder hash(Hash hash) { this.hash = hash; return this; }
        public Builder createdAt(Instant createdAt) { this.createdAt = createdAt; return this; }

        public DocumentInfo build() {
            if (documentId == null || documentId.isBlank()) throw new IllegalArgumentException("documentId is required");
            if (fileName == null || fileName.isBlank()) throw new IllegalArgumentException("fileName is required");
            if (contentType == null || contentType.isBlank()) throw new IllegalArgumentException("contentType is required");
            if (hash == null) throw new IllegalArgumentException("hash is required");
            return new DocumentInfo(this);
        }
    }
}