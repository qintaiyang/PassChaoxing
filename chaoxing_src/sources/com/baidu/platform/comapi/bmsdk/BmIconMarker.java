package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Marker;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmIconMarker extends BmBaseMarker {

    /* renamed from: w */
    private int f14644w;

    /* renamed from: x */
    private BmDrawableResource f14645x;

    /* renamed from: y */
    private Marker f14646y;

    private static native long nativeCreate();

    private static native boolean nativeSetAnimationType(long j11, int i11);

    private static native boolean nativeSetBmpResId(long j11, int i11);

    private static native boolean nativeSetColor(long j11, int i11);

    private static native boolean nativeSetDrawableResource(long j11, long j12);

    /* renamed from: a */
    public void m16134a(Marker marker) {
        this.f14646y = marker;
    }

    /* renamed from: a */
    public boolean m16135a(BmDrawableResource bmDrawableResource) {
        this.f14645x = bmDrawableResource;
        this.f14644w = 0;
        return bmDrawableResource != null ? nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(this.nativeInstance, 0L);
    }

    /* renamed from: c */
    public Marker m16136c() {
        return this.f14646y;
    }

    /* renamed from: m */
    public boolean m16137m(int i11) {
        return nativeSetAnimationType(this.nativeInstance, i11);
    }

    public BmIconMarker() {
        super(4, nativeCreate());
        this.f14644w = 0;
    }
}
