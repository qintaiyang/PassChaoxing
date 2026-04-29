package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Polyline;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmBaseLine extends BmDrawItem {

    /* renamed from: i */
    private Polyline f14611i;

    private BmBaseLine() {
        super(7, 0L);
    }

    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native boolean nativeSetBloomAlpha(long j11, float f11);

    private static native boolean nativeSetBloomBlurTimes(long j11, int i11);

    private static native boolean nativeSetBloomGradientASpeed(long j11, float f11);

    private static native boolean nativeSetBloomWidth(long j11, float f11);

    private static native boolean nativeSetCollisionBehavior(long j11, int i11);

    private static native boolean nativeSetCollisionTagId(long j11, int i11);

    private static native boolean nativeSetEndCapType(long j11, int i11);

    private static native boolean nativeSetGeoElement(long j11, long j12);

    private static native boolean nativeSetJointType(long j11, int i11);

    private static native boolean nativeSetLineBloomMode(long j11, int i11);

    private static native boolean nativeSetLineDirectionCrossType(long j11, int i11);

    private static native boolean nativeSetSmooth(long j11, int i11);

    private static native boolean nativeSetSmoothFactor(long j11, float f11);

    private static native boolean nativeSetStartCapType(long j11, int i11);

    private static native boolean nativeSetThin(long j11, int i11);

    private static native boolean nativeSetThinFactor(long j11, float f11);

    /* renamed from: a */
    public void m16058a(Polyline polyline) {
        this.f14611i = polyline;
    }

    /* renamed from: c */
    public Polyline m16061c() {
        return this.f14611i;
    }

    /* renamed from: d */
    public boolean m16064d(int i11) {
        return nativeSetBloomBlurTimes(this.nativeInstance, i11);
    }

    /* renamed from: e */
    public boolean m16065e(float f11) {
        return nativeSetThinFactor(this.nativeInstance, f11);
    }

    public BmBaseLine(int i11, long j11) {
        super(i11, j11);
    }

    /* renamed from: a */
    public boolean m16059a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* renamed from: b */
    public boolean m16060b(float f11) {
        return nativeSetBloomAlpha(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16062c(float f11) {
        return nativeSetBloomGradientASpeed(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16063d(float f11) {
        return nativeSetBloomWidth(this.nativeInstance, f11);
    }

    /* renamed from: e */
    public boolean m16066e(int i11) {
        return nativeSetEndCapType(this.nativeInstance, i11);
    }

    /* renamed from: f */
    public boolean m16067f(int i11) {
        return nativeSetJointType(this.nativeInstance, i11);
    }

    /* renamed from: g */
    public boolean m16068g(int i11) {
        return nativeSetLineBloomMode(this.nativeInstance, i11);
    }

    /* renamed from: h */
    public boolean m16069h(int i11) {
        return nativeSetLineDirectionCrossType(this.nativeInstance, i11);
    }

    /* renamed from: i */
    public boolean m16070i(int i11) {
        return nativeSetSmooth(this.nativeInstance, i11);
    }

    /* renamed from: j */
    public boolean m16071j(int i11) {
        return nativeSetStartCapType(this.nativeInstance, i11);
    }

    /* renamed from: k */
    public boolean m16072k(int i11) {
        return nativeSetThin(this.nativeInstance, i11);
    }
}
