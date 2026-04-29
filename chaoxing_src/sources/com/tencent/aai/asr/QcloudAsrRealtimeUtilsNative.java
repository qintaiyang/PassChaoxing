package com.tencent.aai.asr;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class QcloudAsrRealtimeUtilsNative {
    public static native int encode(long j11, short[] sArr, byte[] bArr);

    public static native long init(int i11, int i12);

    public static native void uninit(long j11);

    static {
        System.loadLibrary("qcloud_asr_realtime");
    }
}
