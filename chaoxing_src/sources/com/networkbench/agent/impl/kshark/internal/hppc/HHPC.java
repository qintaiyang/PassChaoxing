package com.networkbench.agent.impl.kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HHPC {

    @NotNull
    public static final HHPC INSTANCE = new HHPC();
    private static final int MAX_HASH_ARRAY_LENGTH = 1073741824;
    private static final int MIN_HASH_ARRAY_LENGTH = 4;
    private static final long PHI_C64 = -7046029254386353131L;

    public final int minBufferSize(int i11, double d11) {
        long jCeil = (long) Math.ceil(i11 / d11);
        if (jCeil == i11) {
            jCeil++;
        }
        long jMax = Math.max(4, nextHighestPowerOfTwo(jCeil));
        if (jMax <= 1073741824) {
            return (int) jMax;
        }
        C35677v0 c35677v0 = C35677v0.f133720a;
        Locale locale = Locale.ROOT;
        C35645f0.m144268h(locale, "Locale.ROOT");
        String str = String.format(locale, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Double.valueOf(d11)}, 2));
        C35645f0.m144268h(str, "java.lang.String.format(locale, format, *args)");
        throw new RuntimeException(str);
    }

    public final int expandAtCount(int i11, double d11) {
        return Math.min(i11 - 1, (int) Math.ceil(i11 * d11));
    }

    public final int nextBufferSize(int i11, int i12, double d11) {
        if (i11 != 1073741824) {
            return i11 << 1;
        }
        C35677v0 c35677v0 = C35677v0.f133720a;
        Locale locale = Locale.ROOT;
        C35645f0.m144268h(locale, "Locale.ROOT");
        String str = String.format(locale, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i12), Double.valueOf(d11)}, 2));
        C35645f0.m144268h(str, "java.lang.String.format(locale, format, *args)");
        throw new RuntimeException(str);
    }

    public final long nextHighestPowerOfTwo(long j11) {
        long j12 = j11 - 1;
        long j13 = j12 | (j12 >> 1);
        long j14 = j13 | (j13 >> 2);
        long j15 = j14 | (j14 >> 4);
        long j16 = j15 | (j15 >> 8);
        long j17 = j16 | (j16 >> 16);
        return (j17 | (j17 >> 32)) + 1;
    }

    private HHPC() {
    }

    public final int mixPhi(long j11) {
        long j12 = j11 * PHI_C64;
        return (int) (j12 ^ (j12 >>> 32));
    }
}
