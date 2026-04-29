package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cf */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30790cf {

    /* renamed from: a */
    private short[] f118157a;

    /* renamed from: b */
    private int f118158b = -1;

    /* renamed from: a */
    public short m125433a() {
        short[] sArr = this.f118157a;
        int i11 = this.f118158b;
        this.f118158b = i11 - 1;
        return sArr[i11];
    }

    /* renamed from: c */
    public void m125436c() {
        this.f118158b = -1;
    }

    /* renamed from: d */
    private void m125432d() {
        short[] sArr = this.f118157a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f118157a = sArr2;
    }

    /* renamed from: a */
    public void m125434a(short s11) {
        if (this.f118157a.length == this.f118158b + 1) {
            m125432d();
        }
        short[] sArr = this.f118157a;
        int i11 = this.f118158b + 1;
        this.f118158b = i11;
        sArr[i11] = s11;
    }

    /* renamed from: b */
    public short m125435b() {
        return this.f118157a[this.f118158b];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<ShortStack vector:[");
        for (int i11 = 0; i11 < this.f118157a.length; i11++) {
            if (i11 != 0) {
                sb2.append(" ");
            }
            if (i11 == this.f118158b) {
                sb2.append(">>");
            }
            sb2.append((int) this.f118157a[i11]);
            if (i11 == this.f118158b) {
                sb2.append("<<");
            }
        }
        sb2.append("]>");
        return sb2.toString();
    }

    public C30790cf(int i11) {
        this.f118157a = new short[i11];
    }
}
