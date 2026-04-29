package com.umeng.commonsdk.config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.config.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30886a {
    /* renamed from: a */
    public static boolean m125931a(int i11, int i12) {
        return i12 >= 0 && i12 <= 31 && (i11 & (1 << i12)) != 0;
    }

    /* renamed from: b */
    public static int m125933b(int i11, int i12) {
        return i11 | (1 << i12);
    }

    /* renamed from: c */
    public static int m125935c(int i11, int i12) {
        return i11 & (~(1 << i12));
    }

    /* renamed from: a */
    public static boolean m125932a(long j11, int i11) {
        return i11 >= 0 && i11 <= 63 && (j11 & (1 << i11)) != 0;
    }

    /* renamed from: b */
    public static long m125934b(long j11, int i11) {
        return (i11 < 0 || i11 > 63) ? j11 : j11 | (1 << i11);
    }

    /* renamed from: c */
    public static long m125936c(long j11, int i11) {
        return (i11 < 0 || i11 > 63) ? j11 : j11 & (~(1 << i11));
    }
}
