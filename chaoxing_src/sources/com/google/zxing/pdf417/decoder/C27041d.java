package com.google.zxing.pdf417.decoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27041d {

    /* renamed from: f */
    public static final int f101847f = -1;

    /* renamed from: a */
    public final int f101848a;

    /* renamed from: b */
    public final int f101849b;

    /* renamed from: c */
    public final int f101850c;

    /* renamed from: d */
    public final int f101851d;

    /* renamed from: e */
    public int f101852e = -1;

    /* renamed from: h */
    public boolean m108798h(int i11) {
        return i11 != -1 && this.f101850c == (i11 % 3) * 3;
    }

    /* renamed from: a */
    public int m108791a() {
        return this.f101850c;
    }

    /* renamed from: b */
    public int m108792b() {
        return this.f101849b;
    }

    /* renamed from: c */
    public int m108793c() {
        return this.f101852e;
    }

    /* renamed from: d */
    public int m108794d() {
        return this.f101848a;
    }

    /* renamed from: e */
    public int m108795e() {
        return this.f101851d;
    }

    /* renamed from: f */
    public int m108796f() {
        return this.f101849b - this.f101848a;
    }

    /* renamed from: g */
    public boolean m108797g() {
        return m108798h(this.f101852e);
    }

    /* renamed from: i */
    public void m108799i(int i11) {
        this.f101852e = i11;
    }

    /* renamed from: j */
    public void m108800j() {
        this.f101852e = ((this.f101851d / 30) * 3) + (this.f101850c / 3);
    }

    public String toString() {
        return this.f101852e + "|" + this.f101851d;
    }

    public C27041d(int i11, int i12, int i13, int i14) {
        this.f101848a = i11;
        this.f101849b = i12;
        this.f101850c = i13;
        this.f101851d = i14;
    }
}
