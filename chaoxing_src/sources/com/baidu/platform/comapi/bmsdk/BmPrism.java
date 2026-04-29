package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Prism;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmPrism extends BmDrawItem {

    /* renamed from: i */
    private Prism f14656i;

    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native long nativeCreate();

    private static native boolean nativeSetAnimateType(long j11, int i11);

    private static native boolean nativeSetBuildingID(long j11, String str);

    private static native boolean nativeSetFloorAnimateType(long j11, int i11);

    private static native boolean nativeSetFloorHeight(long j11, float f11);

    private static native boolean nativeSetHasFloor(long j11, boolean z11);

    private static native boolean nativeSetHeight(long j11, float f11);

    private static native boolean nativeSetIsAnimation(long j11, boolean z11);

    private static native boolean nativeSetIsBuilding(long j11, boolean z11);

    private static native boolean nativeSetLastFloorHeight(long j11, float f11);

    private static native boolean nativeSetSurfaceFloorSideStyle(long j11, long j12);

    private static native boolean nativeSetSurfaceFloorTopStyle(long j11, long j12);

    private static native boolean nativeSetSurfaceSideStyle(long j11, long j12);

    private static native boolean nativeSetSurfaceTopStyle(long j11, long j12);

    /* renamed from: a */
    public void m16167a(Prism prism) {
        this.f14656i = prism;
    }

    /* renamed from: b */
    public void m16171b(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceFloorTopStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceFloorTopStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: c */
    public boolean m16174c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* renamed from: d */
    public void m16177d(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceTopStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceTopStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: e */
    public boolean m16182e(boolean z11) {
        return nativeSetHasFloor(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16169a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    /* renamed from: c */
    public void m16173c(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceSideStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceSideStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: e */
    public boolean m16181e(int i11) {
        return nativeSetFloorAnimateType(this.nativeInstance, i11);
    }

    public BmPrism() {
        super(23, nativeCreate());
    }

    /* renamed from: a */
    public void m16168a(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceFloorSideStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceFloorSideStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: b */
    public boolean m16172b(float f11) {
        return nativeSetFloorHeight(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16178d(float f11) {
        return nativeSetLastFloorHeight(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16175c(float f11) {
        return nativeSetHeight(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16180d(boolean z11) {
        return nativeSetIsBuilding(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16170a(String str) {
        return nativeSetBuildingID(this.nativeInstance, str);
    }

    /* renamed from: c */
    public boolean m16176c(boolean z11) {
        return nativeSetIsAnimation(this.nativeInstance, z11);
    }

    /* renamed from: d */
    public boolean m16179d(int i11) {
        return nativeSetAnimateType(this.nativeInstance, i11);
    }
}
