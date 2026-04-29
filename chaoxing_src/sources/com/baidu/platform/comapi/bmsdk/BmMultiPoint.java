package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.MultiPoint;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmMultiPoint extends BmDrawItem {

    /* renamed from: i */
    private MultiPoint f14650i;

    /* renamed from: j */
    private BmDrawableResource f14651j;

    /* renamed from: k */
    private int f14652k;

    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native long nativeCreate();

    private static native boolean nativeSetAnchorX(long j11, float f11);

    private static native boolean nativeSetAnchorY(long j11, float f11);

    private static native boolean nativeSetDrawableResource(long j11, long j12);

    private static native boolean nativeSetHeight(long j11, double d11);

    private static native boolean nativeSetPosition(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetWidth(long j11, double d11);

    /* renamed from: a */
    public boolean m16150a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* renamed from: b */
    public boolean m16153b(double d11) {
        return nativeSetWidth(this.nativeInstance, d11);
    }

    /* renamed from: c */
    public boolean m16155c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* renamed from: d */
    public int m16157d() {
        return this.f14652k;
    }

    /* renamed from: a */
    public boolean m16151a(C5147b c5147b) {
        if (c5147b == null) {
            return false;
        }
        return nativeSetPosition(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, 0.0d);
    }

    /* renamed from: b */
    public boolean m16154b(float f11) {
        return nativeSetAnchorX(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16156c(float f11) {
        return nativeSetAnchorY(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public void m16158d(int i11) {
        this.f14652k = i11;
    }

    /* renamed from: e */
    public MultiPoint m16159e() {
        return this.f14650i;
    }

    public BmMultiPoint() {
        super(24, nativeCreate());
        this.f14652k = -1;
    }

    /* renamed from: a */
    public void m16148a(MultiPoint multiPoint) {
        this.f14650i = multiPoint;
    }

    /* renamed from: a */
    public boolean m16149a(double d11) {
        return nativeSetHeight(this.nativeInstance, d11);
    }

    /* renamed from: a */
    public boolean m16152a(BmDrawableResource bmDrawableResource) {
        this.f14651j = bmDrawableResource;
        if (bmDrawableResource != null) {
            return nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetDrawableResource(this.nativeInstance, 0L);
    }
}
