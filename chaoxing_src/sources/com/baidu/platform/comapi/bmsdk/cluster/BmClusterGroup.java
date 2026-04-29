package com.baidu.platform.comapi.bmsdk.cluster;

import com.baidu.platform.comapi.bmsdk.BmDrawItem;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmClusterGroup extends BmDrawItem {
    private static native boolean nativeAddMarker(long j11, long j12);

    private static native boolean nativeClearMarkers(long j11);

    private static native long nativeCreate();

    private static native boolean nativeRemoveMarker(long j11, long j12);

    private static native boolean nativeSetClusterTemplate(long j11, long j12);

    private BmClusterGroup() {
        super(14, nativeCreate());
    }
}
