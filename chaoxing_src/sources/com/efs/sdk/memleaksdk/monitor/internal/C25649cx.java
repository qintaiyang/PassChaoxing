package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cx */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25649cx {

    /* renamed from: a */
    @NotNull
    public static final C25649cx f98113a = new C25649cx();

    /* renamed from: a */
    public final int m104902a(long j11) {
        long j12 = j11 * (-7046029254386353131L);
        return (int) (j12 ^ (j12 >>> 32));
    }

    /* renamed from: b */
    public final long m104904b(long j11) {
        long j12 = j11 - 1;
        long j13 = j12 | (j12 >> 1);
        long j14 = j13 | (j13 >> 2);
        long j15 = j14 | (j14 >> 4);
        long j16 = j15 | (j15 >> 8);
        long j17 = j16 | (j16 >> 16);
        return (j17 | (j17 >> 32)) + 1;
    }

    /* renamed from: a */
    public final int m104900a(int i11, double d11) {
        long jCeil = (long) Math.ceil(i11 / d11);
        if (jCeil == i11) {
            jCeil++;
        }
        long jMax = Math.max(4, m104904b(jCeil));
        if (jMax <= 1073741824) {
            return (int) jMax;
        }
        C35677v0 c35677v0 = C35677v0.f133720a;
        String str = String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Double.valueOf(d11)}, 2));
        C35645f0.m144275o(str, "java.lang.String.format(locale, format, *args)");
        throw new RuntimeException(str);
    }

    /* renamed from: b */
    public final int m104903b(int i11, double d11) {
        return Math.min(i11 - 1, (int) Math.ceil(i11 * d11));
    }

    private C25649cx() {
    }

    /* renamed from: a */
    public final int m104901a(int i11, int i12, double d11) {
        if (i11 != 1073741824) {
            return i11 << 1;
        }
        C35677v0 c35677v0 = C35677v0.f133720a;
        String str = String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i12), Double.valueOf(d11)}, 2));
        C35645f0.m144275o(str, "java.lang.String.format(locale, format, *args)");
        throw new RuntimeException(str);
    }
}
