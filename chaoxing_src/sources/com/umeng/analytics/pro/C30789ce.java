package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ce */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30789ce {
    /* renamed from: a */
    public static final boolean m125425a(int i11, int i12) {
        return (i11 & (1 << i12)) != 0;
    }

    /* renamed from: b */
    public static final int m125429b(int i11, int i12) {
        return i11 & (~(1 << i12));
    }

    /* renamed from: a */
    public static final boolean m125426a(long j11, int i11) {
        return (j11 & (1 << i11)) != 0;
    }

    /* renamed from: b */
    public static final long m125430b(long j11, int i11) {
        return j11 & (~(1 << i11));
    }

    /* renamed from: a */
    public static final void m125422a(int i11, byte[] bArr) {
        m125423a(i11, bArr, 0);
    }

    /* renamed from: b */
    public static final byte m125428b(byte b11, int i11) {
        return (byte) m125429b((int) b11, i11);
    }

    /* renamed from: a */
    public static final void m125423a(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) ((i11 >> 24) & 255);
        bArr[i12 + 1] = (byte) ((i11 >> 16) & 255);
        bArr[i12 + 2] = (byte) ((i11 >> 8) & 255);
        bArr[i12 + 3] = (byte) (i11 & 255);
    }

    /* renamed from: b */
    public static final short m125431b(short s11, int i11) {
        return (short) m125429b((int) s11, i11);
    }

    /* renamed from: a */
    public static final int m125418a(byte[] bArr) {
        return m125419a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m125419a(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final boolean m125424a(byte b11, int i11) {
        return m125425a((int) b11, i11);
    }

    /* renamed from: a */
    public static final boolean m125427a(short s11, int i11) {
        return m125425a((int) s11, i11);
    }

    /* renamed from: a */
    public static final byte m125416a(byte b11, int i11, boolean z11) {
        return (byte) m125417a((int) b11, i11, z11);
    }

    /* renamed from: a */
    public static final short m125421a(short s11, int i11, boolean z11) {
        return (short) m125417a((int) s11, i11, z11);
    }

    /* renamed from: a */
    public static final int m125417a(int i11, int i12, boolean z11) {
        return z11 ? i11 | (1 << i12) : m125429b(i11, i12);
    }

    /* renamed from: a */
    public static final long m125420a(long j11, int i11, boolean z11) {
        return z11 ? j11 | (1 << i11) : m125430b(j11, i11);
    }
}
