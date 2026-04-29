package com.huawei.hms.hatool;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27423h {

    /* renamed from: a */
    private byte[] f103242a;

    /* renamed from: b */
    private int f103243b = 0;

    /* renamed from: a */
    public void m110239a(byte[] bArr, int i11) {
        if (i11 <= 0) {
            return;
        }
        byte[] bArr2 = this.f103242a;
        int length = bArr2.length;
        int i12 = this.f103243b;
        if (length - i12 >= i11) {
            System.arraycopy(bArr, 0, bArr2, i12, i11);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i11) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i12);
            System.arraycopy(bArr, 0, bArr3, this.f103243b, i11);
            this.f103242a = bArr3;
        }
        this.f103243b += i11;
    }

    /* renamed from: a */
    public byte[] m110240a() {
        int i11 = this.f103243b;
        if (i11 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(this.f103242a, 0, bArr, 0, i11);
        return bArr;
    }

    /* renamed from: b */
    public int m110241b() {
        return this.f103243b;
    }

    public C27423h(int i11) {
        this.f103242a = null;
        this.f103242a = new byte[i11];
    }
}
