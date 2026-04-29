package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Polygon;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmPolygon extends BmDrawItem {

    /* renamed from: i */
    private Polygon f14655i;

    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeAddHoleGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native long nativeCreate();

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j11, boolean z11);

    private static native boolean nativeSetJointType(long j11, int i11);

    private static native boolean nativeSetSurfaceStyle(long j11, long j12);

    private static native boolean nativeSetThin(long j11, int i11);

    private static native boolean nativeSetThinFactor(long j11, float f11);

    /* renamed from: a */
    public void m16160a(Polygon polygon) {
        this.f14655i = polygon;
    }

    /* renamed from: d */
    public Polygon m16165d() {
        return this.f14655i;
    }

    /* renamed from: a */
    public boolean m16162a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* renamed from: b */
    public boolean m16163b(BmGeoElement bmGeoElement) {
        return nativeAddHoleGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* renamed from: c */
    public boolean m16164c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* renamed from: d */
    public boolean m16166d(int i11) {
        return nativeSetJointType(this.nativeInstance, i11);
    }

    public BmPolygon() {
        super(10, nativeCreate());
    }

    /* renamed from: a */
    public void m16161a(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceStyle(this.nativeInstance, 0L);
        }
    }
}
