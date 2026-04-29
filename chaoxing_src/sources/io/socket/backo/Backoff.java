package io.socket.backo;

import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Backoff {
    private int attempts;
    private double jitter;

    /* renamed from: ms */
    private long f132269ms = 100;
    private long max = 10000;
    private int factor = 2;

    public void reset() {
        this.attempts = 0;
    }

    public long duration() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.f132269ms);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(this.factor);
        int i11 = this.attempts;
        this.attempts = i11 + 1;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf2.pow(i11));
        if (this.jitter != 0.0d) {
            double dRandom = Math.random();
            BigInteger bigInteger = BigDecimal.valueOf(dRandom).multiply(BigDecimal.valueOf(this.jitter)).multiply(new BigDecimal(bigIntegerMultiply)).toBigInteger();
            bigIntegerMultiply = (((int) Math.floor(dRandom * 10.0d)) & 1) == 0 ? bigIntegerMultiply.subtract(bigInteger) : bigIntegerMultiply.add(bigInteger);
        }
        return bigIntegerMultiply.min(BigInteger.valueOf(this.max)).longValue();
    }

    public int getAttempts() {
        return this.attempts;
    }

    public Backoff setFactor(int i11) {
        this.factor = i11;
        return this;
    }

    public Backoff setJitter(double d11) {
        this.jitter = d11;
        return this;
    }

    public Backoff setMax(long j11) {
        this.max = j11;
        return this;
    }

    public Backoff setMin(long j11) {
        this.f132269ms = j11;
        return this;
    }
}
