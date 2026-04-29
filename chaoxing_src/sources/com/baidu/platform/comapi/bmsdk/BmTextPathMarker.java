package com.baidu.platform.comapi.bmsdk;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTextPathMarker extends BmDrawItem {
    private static native boolean nativeAddGeoElement(long j11, long j12);

    private static native boolean nativeClearGeoElements(long j11);

    private static native long nativeCreate();

    private static native boolean nativeSetGeoElement(long j11, long j12);

    private static native boolean nativeSetStyle(long j11, long j12);

    private static native boolean nativeSetText(long j11, String str);

    public BmTextPathMarker() {
        super(6, nativeCreate());
    }
}
