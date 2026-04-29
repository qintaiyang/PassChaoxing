package com.baidu.platform.comjni.map.msgcenter;

import com.baidu.platform.comjni.JNIBaseApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NAMsgCenter extends JNIBaseApi {

    /* renamed from: a */
    private long f15322a = 0;

    private native boolean nativeCancelRequest(long j11);

    private native long nativeCreate();

    private native boolean nativeFetchAccessToken(long j11);

    private native String nativeGetCenterParam(long j11, String str);

    private native boolean nativeMSGCStartup(long j11);

    private native boolean nativeRegMsgCenter(long j11, String str);

    private native int nativeRelease(long j11);

    private native boolean nativeSetCenterParam(long j11, String str);
}
