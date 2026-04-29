package com.baidu.platform.comapi.bmsdk;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmCoordChainHandle extends BmObject {
    private static native long nativeCreate();

    private static native int[] nativeGetIndexs(long j11);

    private static native double[] nativeGetP0Points(long j11);

    private static native boolean nativeHandle(long j11, double[] dArr, int i11, int i12);

    private static native boolean nativeSetCoordAlgorithm(long j11, int i11);

    private static native boolean nativeSetCoordChainType(long j11, int i11);

    private static native boolean nativeSetThreshold(long j11, double d11);

    public BmCoordChainHandle() {
        super(71, nativeCreate());
    }
}
