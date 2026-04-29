package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.f3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27627f3 extends C27776u6 {

    /* renamed from: e */
    private final float f104155e;

    /* renamed from: f */
    private final int f104156f;

    public C27627f3(float f11, float f12, float f13) {
        this(f11, f12, f13, 1);
    }

    private C27627f3(float f11, float f12, float f13, int i11) {
        super(f11, f12);
        this.f104155e = f13;
        this.f104156f = i11;
    }

    @Override // com.huawei.hms.scankit.p319p.C27776u6
    /* renamed from: a */
    public int mo111334a() {
        return this.f104156f;
    }

    /* renamed from: c */
    public C27627f3 m111336c(float f11, float f12, float f13) {
        int i11 = this.f104156f;
        int i12 = i11 + 1;
        float fM112153b = (i11 * m112153b()) + f12;
        float f14 = i12;
        return new C27627f3(fM112153b / f14, ((this.f104156f * m112154c()) + f11) / f14, ((this.f104156f * this.f104155e) + f13) / f14, i12);
    }

    /* renamed from: e */
    public float m111337e() {
        return this.f104155e;
    }

    /* renamed from: b */
    public boolean m111335b(float f11, float f12, float f13) {
        if (Math.abs(f12 - m112154c()) > f11 || Math.abs(f13 - m112153b()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f104155e);
        if (fAbs > 1.0f && fAbs > this.f104155e) {
            return false;
        }
        return true;
    }
}
