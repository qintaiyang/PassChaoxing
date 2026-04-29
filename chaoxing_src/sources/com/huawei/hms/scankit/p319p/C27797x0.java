package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27797x0 {

    /* renamed from: a */
    private final int f104897a;

    /* renamed from: b */
    private final int f104898b;

    /* renamed from: c */
    private final int f104899c;

    /* renamed from: d */
    private final int f104900d;

    /* renamed from: e */
    private int f104901e = -1;

    /* renamed from: a */
    public boolean m112336a(int i11) {
        return i11 != -1 && this.f104899c == (i11 % 3) * 3;
    }

    /* renamed from: b */
    public int m112337b() {
        return this.f104898b;
    }

    /* renamed from: a */
    public int m112335a() {
        return this.f104899c;
    }

    /* renamed from: b */
    public void m112338b(int i11) {
        this.f104901e = i11;
    }

    /* renamed from: c */
    public int m112339c() {
        return this.f104901e;
    }

    /* renamed from: d */
    public int m112340d() {
        return this.f104897a;
    }

    /* renamed from: e */
    public int m112341e() {
        return this.f104900d;
    }

    /* renamed from: f */
    public int m112342f() {
        return this.f104898b - this.f104897a;
    }

    /* renamed from: g */
    public boolean m112343g() {
        return m112336a(this.f104901e);
    }

    /* renamed from: h */
    public void m112344h() {
        this.f104901e = ((this.f104900d / 30) * 3) + (this.f104899c / 3);
    }

    public String toString() {
        return this.f104901e + "|" + this.f104900d;
    }

    public C27797x0(int i11, int i12, int i13, int i14) {
        this.f104897a = i11;
        this.f104898b = i12;
        this.f104899c = i13;
        this.f104900d = i14;
    }
}
