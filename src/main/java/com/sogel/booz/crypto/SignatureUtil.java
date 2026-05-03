package com.sogel.booz.crypto;

import org.web3j.crypto.Credentials;
import org.web3j.crypto.ECKeyPair;
import org.web3j.crypto.Keys;
import org.web3j.crypto.Sign;
import org.web3j.utils.Numeric;

import java.math.BigInteger;
import java.security.SignatureException;

/**
 * Utility for signing messages and verifying ECDSA signatures
 * compatible with Ethereum's secp256k1 curve.
 */
public final class SignatureUtil {

    private SignatureUtil() {}

    /**
     * Signs a pre‑hashed message (32 bytes) with the provided credentials.
     * The message must already be hashed with Keccak‑256 (see {@link HashUtil#keccak256(byte[])}).
     *
     * @param messageHash 32‑byte hash of the document / message
     * @param credentials Web3j credentials wrapping the private key
     * @return a {@link Signature} containing r, s, v (v already adjusted to Ethereum convention: 27/28)
     */
    public static Signature sign(byte[] messageHash, Credentials credentials) {
        ECKeyPair keyPair = credentials.getEcKeyPair();
        Sign.SignatureData sigData = Sign.signMessage(messageHash, keyPair, false);
        byte[] vArray = sigData.getV();
        byte v = vArray[0];
        return new Signature(
                Numeric.toBigInt(sigData.getR()),
                Numeric.toBigInt(sigData.getS()),
                v
        );
    }

    /**
     * Recovers the Ethereum address (hex, 0x‑prefixed) that produced the signature.
     *
     * @param messageHash the original 32‑byte message hash
     * @param signature   the signature object containing v, r, s
     * @return the address as a lowercase hex string with "0x" prefix
     */
    public static String recoverAddress(byte[] messageHash, Signature signature) {
        byte v = signature.getV();
        BigInteger r = signature.getR();
        BigInteger s = signature.getS();
        byte[] rBytes = Numeric.toBytesPadded(r, 32);
        byte[] sBytes = Numeric.toBytesPadded(s, 32);
        Sign.SignatureData sigData = new Sign.SignatureData(v, rBytes, sBytes);
        BigInteger publicKey;
        try {
            publicKey = Sign.signedMessageHashToKey(messageHash, sigData);
        } catch (SignatureException e) {
            throw new RuntimeException("Failed to recover public key from signature", e);
        }
        return "0x" + Keys.getAddress(publicKey);
    }

    /**
     * Verifies that the signature is valid for a given message hash and matches the expected Ethereum address.
     *
     * @param messageHash     the 32‑byte message hash
     * @param signature       the signature (v, r, s)
     * @param expectedAddress the expected signer address (with or without 0x prefix, case ignored)
     * @return true if the signature is valid and belongs to the address
     */
    public static boolean verify(byte[] messageHash, Signature signature, String expectedAddress) {
        String recovered = recoverAddress(messageHash, signature);
        // Normalize addresses for comparison
        String normRecovered = recovered.toLowerCase();
        String normExpected = expectedAddress.toLowerCase();
        // Remove possible 0x prefix for flexible matching
        if (normExpected.startsWith("0x")) {
            normExpected = normExpected.substring(2);
        }
        if (normRecovered.startsWith("0x")) {
            normRecovered = normRecovered.substring(2);
        }
        return normRecovered.equals(normExpected);
    }
}