package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31867a {

    /* renamed from: a */
    public static final C31867a f121896a = new C31867a(new byte[0]);

    /* renamed from: a */
    private volatile int f121897a = 0;

    /* renamed from: a */
    private final byte[] f121898a;

    /* renamed from: a */
    public int m128569a() {
        return this.f121898a.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C31867a)) {
            return false;
        }
        byte[] bArr = this.f121898a;
        int length = bArr.length;
        byte[] bArr2 = ((C31867a) obj).f121898a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static C31867a m128568a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return new C31867a(bArr2);
    }

    public int hashCode() {
        int i11 = this.f121897a;
        if (i11 != 0) {
            return i11;
        }
        byte[] bArr = this.f121898a;
        int length = bArr.length;
        for (byte b11 : bArr) {
            length = (length * 31) + b11;
        }
        if (length == 0) {
            length = 1;
        }
        this.f121897a = length;
        return length;
    }

    private C31867a(byte[] bArr) {
        this.f121898a = bArr;
    }

    /* renamed from: a */
    public static C31867a m128567a(byte[] bArr) {
        return m128568a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public byte[] m128570a() {
        byte[] bArr = this.f121898a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
