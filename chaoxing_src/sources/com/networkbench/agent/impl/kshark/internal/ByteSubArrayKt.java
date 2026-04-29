package com.networkbench.agent.impl.kshark.internal;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ByteSubArrayKt {
    private static final int and(byte b11, int i11) {
        return b11 & i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long and(byte b11, long j11) {
        return j11 & b11;
    }

    public static final int readInt(@NotNull byte[] readInt, int i11) {
        C35645f0.m144277q(readInt, "$this$readInt");
        int i12 = ((readInt[i11 + 1] & 255) << 16) | ((readInt[i11] & 255) << 24);
        return (readInt[i11 + 3] & 255) | i12 | ((readInt[i11 + 2] & 255) << 8);
    }

    public static final long readLong(@NotNull byte[] readLong, int i11) {
        C35645f0.m144277q(readLong, "$this$readLong");
        return (readLong[i11 + 7] & 255) | ((readLong[i11] & 255) << 56) | ((readLong[i11 + 1] & 255) << 48) | ((readLong[i11 + 2] & 255) << 40) | ((readLong[i11 + 3] & 255) << 32) | ((readLong[i11 + 4] & 255) << 24) | ((readLong[i11 + 5] & 255) << 16) | ((readLong[i11 + 6] & 255) << 8);
    }

    public static final short readShort(@NotNull byte[] readShort, int i11) {
        C35645f0.m144277q(readShort, "$this$readShort");
        int i12 = i11 + 1;
        return (short) ((readShort[i12] & 255) | ((readShort[i11] & 255) << 8));
    }
}
