package com.tencent.open.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30428p implements Cloneable {

    /* renamed from: a */
    private int f115835a;

    public C30428p(byte[] bArr) {
        this(bArr, 0);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C30428p) && this.f115835a == ((C30428p) obj).m123326b();
    }

    public C30428p(byte[] bArr, int i11) {
        int i12 = (bArr[i11 + 1] << 8) & 65280;
        this.f115835a = i12;
        this.f115835a = i12 + (bArr[i11] & 255);
    }

    /* renamed from: a */
    public byte[] m123325a() {
        int i11 = this.f115835a;
        return new byte[]{(byte) (i11 & 255), (byte) ((i11 & 65280) >> 8)};
    }

    /* renamed from: b */
    public int m123326b() {
        return this.f115835a;
    }

    public int hashCode() {
        return this.f115835a;
    }

    public C30428p(int i11) {
        this.f115835a = i11;
    }
}
