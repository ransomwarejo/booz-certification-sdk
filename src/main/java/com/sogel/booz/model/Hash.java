package com.sogel.booz.model;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/**
 * Represents an immutable 32‑byte hash, typically used for document integrity (SHA‑256, Keccak‑256).
 * Provides conversion utilities to/from hexadecimal strings.
 */
public final class Hash implements Serializable {

    private static final long serialVersionUID = 1L;

    private final byte[] bytes;

    /**
     * The zero hash (32 bytes all set to 0x00). Used to represent "no previous version".
     */
    public static final Hash ZERO = new Hash(new byte[32]);

    /**
     * Creates a Hash from raw bytes. The array is defensively copied.
     * @param bytes 32‑byte array. Must not be null and exactly 32 bytes.
     * @throws IllegalArgumentException if length != 32
     */
    public Hash(byte[] bytes) {
        if (bytes == null || bytes.length != 32) {
            throw new IllegalArgumentException("Hash must be exactly 32 bytes");
        }
        this.bytes = bytes.clone();
    }

    /**
     * Creates a Hash from a hex string (with or without 0x prefix).
     * @param hexString the hex representation of the 32‑byte hash.
     */
    public Hash(String hexString) {
        Objects.requireNonNull(hexString, "hexString must not be null");
        String cleaned = hexString.startsWith("0x") ? hexString.substring(2) : hexString;
        if (cleaned.length() != 64) {
            throw new IllegalArgumentException("Hex string must represent 32 bytes");
        }
        this.bytes = hexToBytes(cleaned);
    }

    /**
     * @return the raw 32‑byte array (defensive copy).
     */
    public byte[] getBytes() {
        return bytes.clone();
    }

    /**
     * @return the hash as an uppercase hex string without 0x prefix.
     */
    public String toHex() {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

    /**
     * @return hex string prefixed with 0x.
     */
    public String toHexWithPrefix() {
        return "0x" + toHex();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Hash)) return false;
        Hash other = (Hash) o;
        return Arrays.equals(bytes, other.bytes);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(bytes);
    }

    @Override
    public String toString() {
        return toHexWithPrefix();
    }

    private static byte[] hexToBytes(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                    + Character.digit(hex.charAt(i + 1), 16));
        }
        return data;
    }
}