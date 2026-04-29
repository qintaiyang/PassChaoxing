package com.networkbench.com.google.gson.internal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.$Gson$Preconditions, reason: invalid class name */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C$Gson$Preconditions {
    public static void checkArgument(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T checkNotNull(T t11) {
        t11.getClass();
        return t11;
    }
}
