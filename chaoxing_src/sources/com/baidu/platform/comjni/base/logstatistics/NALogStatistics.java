package com.baidu.platform.comjni.base.logstatistics;

import com.baidu.platform.comjni.NativeComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NALogStatistics extends NativeComponent {
    public static native boolean nativeAddLog(long j11, int i11, int i12, String str, String str2, String str3);

    public static native long nativeCreate();

    public static native int nativeRelease(long j11);

    public static native boolean nativeSave(long j11);

    /* renamed from: a */
    public boolean m16577a(int i11, int i12, String str, String str2, String str3) {
        return nativeAddLog(this.mNativePointer, i11, i12, str, str2, str3);
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        if (this.mNativePointer == 0) {
            return 0;
        }
        int iNativeRelease = nativeRelease(this.mNativePointer);
        this.mNativePointer = 0L;
        return iNativeRelease;
    }

    public NALogStatistics() {
        create();
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }
}
