package com.baidu.platform.comjni.map.dataengine;

import android.os.Bundle;
import com.baidu.platform.comjni.NativeComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NADataEngine extends NativeComponent {
    private native void nativeCancelThumbImageRequest(long j11);

    private native long nativeCreate();

    private native String nativeGetCurrentStreetId(long j11);

    private native String nativeGetCurrentStreetInfo(long j11, Bundle bundle);

    private native boolean nativeGetHotMapCityInfo(long j11, Bundle bundle);

    private native boolean nativeGetStreetCityInfo(long j11, Bundle bundle);

    private native boolean nativeQueryThumbImage(long j11, String str);

    private native int nativeRelease(long j11);

    private native void nativeSetStreetPOIUID(long j11, String str);

    private native boolean nativeStreetSwitchByUID(long j11, String str, String str2);

    private native boolean nativeStreetSwitchToID(long j11, String str, int i11);

    private native boolean nativeStreetSwitchToIDFromReGeo(long j11, String str, String str2, long j12, long j13);

    private native boolean nativeStreetSwitchToIID(long j11, String str, String str2, boolean z11);

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.mNativePointer == 0) {
            return 0;
        }
        int iNativeRelease = nativeRelease(this.mNativePointer);
        this.mNativePointer = 0L;
        return iNativeRelease;
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }
}
