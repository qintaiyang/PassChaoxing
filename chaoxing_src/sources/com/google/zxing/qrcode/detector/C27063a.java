package com.google.zxing.qrcode.detector;

import com.google.zxing.C26985l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.detector.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27063a extends C26985l {

    /* renamed from: c */
    public final float f101905c;

    public C27063a(float f11, float f12, float f13) {
        super(f11, f12);
        this.f101905c = f13;
    }

    /* renamed from: f */
    public boolean m108927f(float f11, float f12, float f13) {
        if (Math.abs(f12 - m108621d()) > f11 || Math.abs(f13 - m108620c()) > f11) {
            return false;
        }
        float fAbs = Math.abs(f11 - this.f101905c);
        if (fAbs > 1.0f && fAbs > this.f101905c) {
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public C27063a m108928g(float f11, float f12, float f13) {
        return new C27063a((m108620c() + f12) / 2.0f, (m108621d() + f11) / 2.0f, (this.f101905c + f13) / 2.0f);
    }
}
