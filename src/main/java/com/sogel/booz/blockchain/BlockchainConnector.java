package com.sogel.booz.blockchain;

import com.sogel.booz.crypto.Signature;
import com.sogel.booz.model.Hash;

import java.math.BigInteger;
import java.util.List;

/**
 * Abstracts all direct interactions with the DocumentCertification smart contract.
 */
public interface BlockchainConnector {

    /**
     * Certify a document on-chain.
     * @param docHash 32‑byte hash of the document content
     * @param signature ECDSA signature of the hash (by an authorized issuer)
     * @param documentId unique identifier of the document
     * @param version version number (0 for new, >0 for update)
     * @param previousHash hash of previous version (0x00…00 for first version)
     * @return transaction hash
     */
    String certifyDocument(Hash docHash, Signature signature, String documentId, BigInteger version, Hash previousHash);

    /**
     * Check whether a given hash belongs to a certified document.
     */
    boolean isAuthentic(Hash docHash);

    /**
     * Get the full struct stored for a given document hash.
     */
    DocumentStruct getDocument(Hash docHash);

    /**
     * Get all hashes for a given document ID, ordered by version (oldest first).
     */
    List<Hash> getDocumentHistory(String documentId);

    /**
     * Get the latest version number for a document ID.
     */
    BigInteger latestVersion(String documentId);

    /**
     * Get the hash stored for a specific (documentId, version) pair.
     */
    Hash versionHash(String documentId, BigInteger version);
}