package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.GroundOverlay;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmGround extends BmDrawItem {

    /* renamed from: i */
    private BmDrawableResource f14642i;

    /* renamed from: j */
    private GroundOverlay f14643j;

    private static native long nativeCreate();

    private static native boolean nativeSetAnchorX(long j11, float f11);

    private static native boolean nativeSetAnchorY(long j11, float f11);

    private static native boolean nativeSetDrawableResource(long j11, long j12);

    private static native boolean nativeSetHeight(long j11, double d11);

    private static native boolean nativeSetPosition(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetWidth(long j11, double d11);

    /* renamed from: a */
    public boolean m16128a(C5147b c5147b) {
        if (c5147b == null) {
            return false;
        }
        return nativeSetPosition(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, 0.0d);
    }

    /* renamed from: b */
    public boolean m16130b(double d11) {
        return nativeSetWidth(this.nativeInstance, d11);
    }

    /* renamed from: c */
    public GroundOverlay m16132c() {
        return this.f14643j;
    }

    /* renamed from: a */
    public void m16126a(GroundOverlay groundOverlay) {
        this.f14643j = groundOverlay;
    }

    /* renamed from: b */
    public boolean m16131b(float f11) {
        return nativeSetAnchorX(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16133c(float f11) {
        return nativeSetAnchorY(this.nativeInstance, f11);
    }

    public BmGround() {
        super(22, nativeCreate());
    }

    /* renamed from: a */
    public boolean m16127a(double d11) {
        return nativeSetHeight(this.nativeInstance, d11);
    }

    /* renamed from: a */
    public boolean m16129a(BmDrawableResource bmDrawableResource) {
        this.f14642i = bmDrawableResource;
        if (bmDrawableResource != null) {
            return nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetDrawableResource(this.nativeInstance, 0L);
    }
}
