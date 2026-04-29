package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Circle;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.baidu.platform.comapi.bmsdk.style.C5152a;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmCircle extends BmDrawItem {

    /* renamed from: i */
    private Circle f14626i;

    private static native boolean nativeAddHoleGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native boolean nativeClearGradientColors(long j11);

    private static native long nativeCreate();

    private static native boolean nativeDelGradientColors(long j11, int i11);

    private static native boolean nativeSetCenter(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetGradientColorWeight(long j11, float f11);

    private static native boolean nativeSetGradientColors(long j11, int i11, int[] iArr, int i12);

    private static native boolean nativeSetGradientRadiusWeight(long j11, float f11);

    private static native boolean nativeSetIsGradientCircle(long j11, boolean z11);

    private static native boolean nativeSetLineStyle(long j11, long j12);

    private static native boolean nativeSetPixelRadius(long j11, int i11);

    private static native boolean nativeSetRadius(long j11, double d11);

    private static native boolean nativeSetSurfaceStyle(long j11, long j12);

    private static native boolean nativeSetTrackBy(long j11, int i11);

    /* renamed from: a */
    public void m16094a(Circle circle) {
        this.f14626i = circle;
    }

    /* renamed from: c */
    public boolean m16104c(boolean z11) {
        return nativeSetIsGradientCircle(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16100a(C5147b c5147b) {
        if (c5147b == null) {
            return false;
        }
        return nativeSetCenter(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, 0.0d);
    }

    /* renamed from: b */
    public boolean m16101b(float f11) {
        return nativeSetGradientColorWeight(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16103c(float f11) {
        return nativeSetGradientRadiusWeight(this.nativeInstance, f11);
    }

    /* renamed from: d */
    public boolean m16105d() {
        return nativeClearGradientColors(this.nativeInstance);
    }

    /* renamed from: e */
    public Circle m16106e() {
        return this.f14626i;
    }

    public BmCircle() {
        super(11, nativeCreate());
    }

    /* renamed from: a */
    public boolean m16097a(double d11) {
        return nativeSetRadius(this.nativeInstance, d11);
    }

    /* renamed from: c */
    public boolean m16102c() {
        return nativeClearGeoElements(this.nativeInstance);
    }

    /* renamed from: a */
    public void m16095a(BmLineStyle bmLineStyle) {
        if (bmLineStyle != null) {
            nativeSetLineStyle(this.nativeInstance, bmLineStyle.nativeInstance);
        } else {
            nativeSetLineStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: a */
    public void m16096a(BmSurfaceStyle bmSurfaceStyle) {
        if (bmSurfaceStyle != null) {
            nativeSetSurfaceStyle(this.nativeInstance, bmSurfaceStyle.nativeInstance);
        } else {
            nativeSetSurfaceStyle(this.nativeInstance, 0L);
        }
    }

    /* renamed from: a */
    public boolean m16098a(int i11, List<Integer> list) {
        int[] iArr;
        int i12 = 0;
        if (list == null || list.size() <= 0) {
            iArr = null;
        } else {
            iArr = new int[list.size()];
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iArr[i12] = C5152a.m16216a(it.next().intValue());
                i12++;
            }
        }
        return nativeSetGradientColors(this.nativeInstance, i11, iArr, i12);
    }

    /* renamed from: a */
    public boolean m16099a(BmGeoElement bmGeoElement) {
        return nativeAddHoleGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }
}
