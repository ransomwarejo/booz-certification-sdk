package com.sogel.booz.crypto;

import org.web3j.utils.Numeric;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * ECDSA signature components for the secp256k1 curve (Ethereum).
 * Contains r, s, and the recovery byte v.
 */
public final class Signature implements Serializable {

    private static final long serialVersionUID = 1L;

    private final BigInteger r;
    private final BigInteger s;
    private final byte v;      // recovery id (27 or 28 for Ethereum)

    public Signature(BigInteger r, BigInteger s, byte v) {
        this.r = Objects.requireNonNull(r, "r must not be null");
        this.s = Objects.requireNonNull(s, "s must not be null");
        this.v = v;
    }

    public BigInteger getR() { return r; }
    public BigInteger getS() { return s; }
    public byte getV() { return v; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Signature)) return false;
        Signature that = (Signature) o;
        return v == that.v && r.equals(that.r) && s.equals(that.s);
    }

    @Override
    public int hashCode() {
        return Objects.hash(r, s, v);
    }

    @Override
    public String toString() {
        return String.format("Signature{r=%s, s=%s, v=%d}", r.toString(16), s.toString(16), v);
    }

    // Dans Signature.java
    public byte[] toBytes() {
        byte[] rBytes = Numeric.toBytesPadded(r, 32);
        byte[] sBytes = Numeric.toBytesPadded(s, 32);
        byte[] result = new byte[65];
        System.arraycopy(rBytes, 0, result, 0, 32);
        System.arraycopy(sBytes, 0, result, 32, 32);
        result[64] = v;  // v fits in one byte (27 or 28)
        return result;
    }
}