package com.google.zxing.qrcode.detector;

import com.google.zxing.C26985l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.detector.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27066d extends C26985l {

    /* renamed from: c */
    public final float f101917c;

    /* renamed from: d */
    public final int f101918d;

    public C27066d(float f11, float f12, float f13) {
        this(f11, f12, f13, 1);
    }

    public C27066d(float f11, float f12, float f13, int i11) {
        super(f11, f12);
        this.f101917c = f13;
        this.f101918d = i11;
    }

    /* renamed from: g */
    public C27066d m108948g(float f11, float f12, float f13) {
        int i11 = this.f101918d;
        int i12 = i11 + 1;
        float fM108620c = (i11 * m108620c()) + f12;
        float f14 = i12;
        return new C27066d(fM108620c / f14, ((this.f101918d * m108621d()) + f11) / f14, ((this.f101918d * this.f101917c) + f13) / f14, i12);
    }

    /* renamed from: h */
    public int m108949h() {
        return this.f101918d;
    }

    /* renamed from: i */
    public float m108950i() {
        return this.f101917c;
    }

    /* renamed from: f */
    public boolean m108947f(float f11, float f12, float f13) {
        if (Math.abs(f12 - m108621d()) > f11 || Math.abs(f13 - m108620c()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f101917c);
        if (fAbs > 1.0f && fAbs > this.f101917c) {
            return false;
        }
        return true;
    }
}
