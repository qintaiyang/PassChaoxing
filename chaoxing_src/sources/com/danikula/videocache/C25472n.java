package com.danikula.videocache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25472n {
    /* renamed from: a */
    public static void m104205a(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    /* renamed from: b */
    public static void m104206b(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    public static void m104207c(boolean z11, String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: e */
    public static <T> T m104209e(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static <T> T m104208d(T t11) {
        t11.getClass();
        return t11;
    }
}
