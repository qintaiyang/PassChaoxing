package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27603d extends C27776u6 {

    /* renamed from: e */
    private final float f104008e;

    public C27603d(float f11, float f12, float f13) {
        super(f11, f12);
        this.f104008e = f13;
    }

    /* renamed from: b */
    public boolean m111193b(float f11, float f12, float f13) {
        if (Math.abs(f12 - m112154c()) > f11 || Math.abs(f13 - m112153b()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f104008e);
        if (fAbs > 1.0f && fAbs > this.f104008e) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public C27603d m111194c(float f11, float f12, float f13) {
        return new C27603d((m112153b() + f12) / 2.0f, (m112154c() + f11) / 2.0f, (this.f104008e + f13) / 2.0f);
    }
}
