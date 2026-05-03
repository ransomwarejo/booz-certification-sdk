package com.sogel.booz.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;
import java.util.Arrays;

/**
 * Request to certify a document on the blockchain.
 * All fields are mandatory and validated. The content is stored as raw bytes.
 */
public final class CertificationRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    private final String documentId;

    @NotNull
    @Size(min = 1)   // ensure at least 1 byte
    private final byte[] content;

    @NotBlank
    private final String fileName;

    @NotBlank
    private final String contentType;

    private CertificationRequest(Builder builder) {
        this.documentId = builder.documentId;
        this.content = builder.content.clone(); // defensive copy
        this.fileName = builder.fileName;
        this.contentType = builder.contentType;
    }

    // Getters
    public String getDocumentId() { return documentId; }
    public byte[] getContent() { return content.clone(); }
    public String getFileName() { return fileName; }
    public String getContentType() { return contentType; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String documentId;
        private byte[] content;
        private String fileName;
        private String contentType;

        public Builder documentId(String documentId) {
            this.documentId = documentId;
            return this;
        }
        public Builder content(byte[] content) {
            this.content = content;
            return this;
        }
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public CertificationRequest build() {
            // explicit null/empty checks for required fields (though Bean Validation will also kick in)
            if (documentId == null || documentId.isBlank()) throw new IllegalArgumentException("documentId is required");
            if (content == null || content.length == 0) throw new IllegalArgumentException("content must not be empty");
            if (fileName == null || fileName.isBlank()) throw new IllegalArgumentException("fileName is required");
            if (contentType == null || contentType.isBlank()) throw new IllegalArgumentException("contentType is required");
            return new CertificationRequest(this);
        }
    }
}