package com.sogel.booz.crypto;

import com.sogel.booz.model.Hash;
import org.bouncycastle.crypto.digests.KeccakDigest;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Provides cryptographic hash functions.
 * Every method returns a {@link Hash} – an immutable 32-byte container.
 */
public final class HashUtil {

    private HashUtil() {
        // utility class
    }

    /**
     * SHA‑256 hash.
     *
     * @param data input bytes (must not be null)
     * @return the hash
     */
    public static Hash sha256(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return new Hash(md.digest(data));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available in current JVM", e);
        }
    }

    /**
     * Keccak‑256 hash (Ethereum’s native hash function).
     * This uses the Bouncy Castle implementation because standard JCE doesn't expose Keccak.
     *
     * @param data input bytes (must not be null)
     * @return the hash
     */
    public static Hash keccak256(byte[] data) {
        KeccakDigest digest = new KeccakDigest(256);
        byte[] out = new byte[32];
        digest.update(data, 0, data.length);
        digest.doFinal(out, 0);
        return new Hash(out);
    }

    /**
     * Default hash for the SDK (Keccak‑256). Use this when interacting with the Ethereum contract.
     */
    public static Hash hash(byte[] data) {
        return keccak256(data);
    }
}