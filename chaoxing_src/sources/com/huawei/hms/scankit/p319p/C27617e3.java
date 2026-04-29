package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27617e3 extends C27776u6 {

    /* renamed from: e */
    private final float f104106e;

    /* renamed from: f */
    private final int f104107f;

    /* renamed from: g */
    private final boolean f104108g;

    public C27617e3(float f11, float f12, float f13, boolean z11) {
        this(f11, f12, f13, z11, 1);
    }

    public C27617e3(float f11, float f12, float f13, boolean z11, int i11) {
        super(f11, f12, i11);
        this.f104106e = f13;
        this.f104107f = i11;
        this.f104108g = z11;
    }

    /* renamed from: a */
    public C27617e3 m111290a(float f11, float f12, float f13, boolean z11) {
        int i11 = this.f104107f;
        int i12 = i11 + 1;
        float fM112153b = (i11 * m112153b()) + f12;
        float f14 = i12;
        float f15 = fM112153b / f14;
        float fM112154c = ((this.f104107f * m112154c()) + f11) / f14;
        float f16 = ((this.f104107f * this.f104106e) + f13) / f14;
        boolean z12 = this.f104108g;
        return new C27617e3(f15, fM112154c, f16, z12 ? z11 : z12, i12);
    }

    @Override // com.huawei.hms.scankit.p319p.C27776u6
    /* renamed from: d */
    public boolean mo111292d() {
        return this.f104108g;
    }

    /* renamed from: e */
    public float m111293e() {
        return this.f104106e;
    }

    /* renamed from: b */
    public boolean m111291b(float f11, float f12, float f13) {
        if (Math.abs(f12 - m112154c()) > f11 || Math.abs(f13 - m112153b()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f104106e);
        if (fAbs > 1.0f && fAbs > this.f104106e) {
            return false;
        }
        return true;
    }
}
