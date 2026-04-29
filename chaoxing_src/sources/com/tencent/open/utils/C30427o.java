package com.tencent.open.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30427o implements Cloneable {

    /* renamed from: a */
    private long f115834a;

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C30427o) && this.f115834a == ((C30427o) obj).m123324b();
    }

    /* renamed from: a */
    public byte[] m123323a() {
        long j11 = this.f115834a;
        return new byte[]{(byte) (255 & j11), (byte) ((65280 & j11) >> 8), (byte) ((16711680 & j11) >> 16), (byte) ((j11 & 4278190080L) >> 24)};
    }

    /* renamed from: b */
    public long m123324b() {
        return this.f115834a;
    }

    public int hashCode() {
        return (int) this.f115834a;
    }

    public C30427o(long j11) {
        this.f115834a = j11;
    }
}
