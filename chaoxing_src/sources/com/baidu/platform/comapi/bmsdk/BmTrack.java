package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Track;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTrack extends BmDrawItem {

    /* renamed from: i */
    private Track f14660i;

    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native long nativeCreate();

    /* renamed from: a */
    public void m16187a(Track track) {
        this.f14660i = track;
    }

    /* renamed from: a */
    public boolean m16188a(BmGeoElement bmGeoElement) {
        return nativeAddGeoElement(this.nativeInstance, bmGeoElement.getNativeInstance());
    }

    public BmTrack() {
        super(25, nativeCreate());
    }
}
