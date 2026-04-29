package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Arc;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmArc extends BmDrawItem {

    /* renamed from: i */
    private Arc f14610i;

    private static native long nativeCreate();

    private static native boolean nativeSetCenter(long j11, double d11, double d12, double d13);

    private static native boolean nativeSetClockwise(long j11, boolean z11);

    private static native boolean nativeSetEndRadian(long j11, double d11);

    private static native boolean nativeSetLineStyle(long j11, long j12);

    private static native boolean nativeSetPixelRadius(long j11, int i11);

    private static native boolean nativeSetRadius(long j11, double d11);

    private static native boolean nativeSetStartRadian(long j11, double d11);

    private static native boolean nativeSetTrackBy(long j11, int i11);

    /* renamed from: a */
    public boolean m16053a(C5147b c5147b) {
        if (c5147b == null) {
            return false;
        }
        return nativeSetCenter(this.nativeInstance, c5147b.f14668a, c5147b.f14669b, 0.0d);
    }

    /* renamed from: c */
    public Arc m16055c() {
        return this.f14610i;
    }

    /* renamed from: a */
    public void m16050a(Arc arc) {
        this.f14610i = arc;
    }

    /* renamed from: b */
    public boolean m16054b(double d11) {
        return nativeSetRadius(this.nativeInstance, d11);
    }

    /* renamed from: c */
    public boolean m16056c(double d11) {
        return nativeSetStartRadian(this.nativeInstance, d11);
    }

    public BmArc() {
        super(12, nativeCreate());
    }

    /* renamed from: a */
    public boolean m16052a(double d11) {
        return nativeSetEndRadian(this.nativeInstance, d11);
    }

    /* renamed from: c */
    public boolean m16057c(boolean z11) {
        return nativeSetClockwise(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public void m16051a(BmLineStyle bmLineStyle) {
        if (bmLineStyle != null) {
            nativeSetLineStyle(this.nativeInstance, bmLineStyle.nativeInstance);
        } else {
            nativeSetLineStyle(this.nativeInstance, 0L);
        }
    }
}
