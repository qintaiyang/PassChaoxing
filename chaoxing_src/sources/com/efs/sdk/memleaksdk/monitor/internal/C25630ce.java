package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ce */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25630ce {
    /* renamed from: a */
    public static final short m104767a(@NotNull byte[] readShort, int i11) {
        C35645f0.m144276p(readShort, "$this$readShort");
        int i12 = i11 + 1;
        return (short) ((readShort[i12] & 255) | ((readShort[i11] & 255) << 8));
    }

    /* renamed from: b */
    public static final int m104768b(@NotNull byte[] readInt, int i11) {
        C35645f0.m144276p(readInt, "$this$readInt");
        int i12 = ((readInt[i11 + 1] & 255) << 16) | ((readInt[i11] & 255) << 24);
        return (readInt[i11 + 3] & 255) | i12 | ((readInt[i11 + 2] & 255) << 8);
    }

    /* renamed from: c */
    public static final long m104769c(@NotNull byte[] readLong, int i11) {
        C35645f0.m144276p(readLong, "$this$readLong");
        return (readLong[i11 + 7] & 255) | ((readLong[i11] & 255) << 56) | ((readLong[i11 + 1] & 255) << 48) | ((readLong[i11 + 2] & 255) << 40) | ((readLong[i11 + 3] & 255) << 32) | ((readLong[i11 + 4] & 255) << 24) | ((readLong[i11 + 5] & 255) << 16) | ((readLong[i11 + 6] & 255) << 8);
    }
}
