package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.du */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30832du {
    /* renamed from: a */
    public abstract int mo125603a(byte[] bArr, int i11, int i12) throws C30833dv;

    /* renamed from: a */
    public void mo125609a(int i11) {
    }

    /* renamed from: a */
    public abstract boolean mo125604a();

    /* renamed from: b */
    public abstract void mo125605b() throws C30833dv;

    /* renamed from: b */
    public void m125616b(byte[] bArr) throws C30833dv {
        mo125606b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public abstract void mo125606b(byte[] bArr, int i11, int i12) throws C30833dv;

    /* renamed from: c */
    public abstract void mo125607c();

    /* renamed from: d */
    public void mo125608d() throws C30833dv {
    }

    /* renamed from: f */
    public byte[] mo125613f() {
        return null;
    }

    /* renamed from: g */
    public int mo125614g() {
        return 0;
    }

    /* renamed from: h */
    public int mo125615h() {
        return -1;
    }

    /* renamed from: d */
    public int m125617d(byte[] bArr, int i11, int i12) throws C30833dv {
        int i13 = 0;
        while (i13 < i12) {
            int iMo125603a = mo125603a(bArr, i11 + i13, i12 - i13);
            if (iMo125603a <= 0) {
                throw new C30833dv("Cannot read. Remote side has closed. Tried to read " + i12 + " bytes, but only got " + i13 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i13 += iMo125603a;
        }
        return i13;
    }

    /* renamed from: i */
    public boolean m125618i() {
        return mo125604a();
    }
}
