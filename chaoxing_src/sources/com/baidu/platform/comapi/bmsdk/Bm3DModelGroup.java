package com.baidu.platform.comapi.bmsdk;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Bm3DModelGroup extends BmDrawItem {
    private static native boolean nativeAddNode3D(long j11, double[] dArr, int i11);

    private static native boolean nativeClear3DNode(long j11);

    private static native long nativeCreate();

    private static native boolean nativeLoad(long j11, String str, int i11);

    private static native boolean nativeSetLightBreathLevel(long j11, int i11, int i12);

    private static native boolean nativeSetLightEnable(long j11, int i11);

    private static native boolean nativeSetScaleByLevel(long j11, boolean z11);

    private Bm3DModelGroup() {
        super(21, nativeCreate());
    }
}
