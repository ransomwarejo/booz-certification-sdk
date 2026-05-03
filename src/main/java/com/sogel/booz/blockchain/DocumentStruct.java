package com.sogel.booz.blockchain;

import com.sogel.booz.model.Hash;

import java.math.BigInteger;

public final class DocumentStruct {
    private final Hash docHash;
    private final byte[] signature;
    private final BigInteger version;
    private final String documentId;
    private final BigInteger timestamp; // seconds since epoch
    private final Hash previousHash;
    private final String issuer;        // Ethereum address as String

    public DocumentStruct(Hash docHash, byte[] signature, BigInteger version, String documentId,
                          BigInteger timestamp, Hash previousHash, String issuer) {
        this.docHash = docHash;
        this.signature = signature;
        this.version = version;
        this.documentId = documentId;
        this.timestamp = timestamp;
        this.previousHash = previousHash;
        this.issuer = issuer;
    }

    // getters...
    public Hash getDocHash() { return docHash; }
    public byte[] getSignature() { return signature; }
    public BigInteger getVersion() { return version; }
    public String getDocumentId() { return documentId; }
    public BigInteger getTimestamp() { return timestamp; }
    public Hash getPreviousHash() { return previousHash; }
    public String getIssuer() { return issuer; }
}