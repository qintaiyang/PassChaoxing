package com.baidu.platform.comjni.map.searchengine;

import com.baidu.platform.comjni.NativeComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NASearchEngine extends NativeComponent {
    private static native boolean nativeCancelRequest(long j11, int i11);

    private static native long nativeCreate();

    private static native String nativeGetJsonResult(long j11, int i11);

    private static native byte[] nativeGetProtobufResult(long j11, int i11);

    private static native boolean nativeInit(long j11, int i11);

    private static native boolean nativeInitWithBundle(long j11, String str);

    private static native int nativeRelease(long j11);

    private static native int nativeRequest(long j11, String str);

    private static native boolean nativeRequestData(long j11, byte[] bArr);

    private static native void nativeUpdateOfflineSearchPath(long j11, String str);

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.mNativePointer != 0) {
            return nativeRelease(this.mNativePointer);
        }
        return 0;
    }

    public NASearchEngine() {
        create();
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }
}
