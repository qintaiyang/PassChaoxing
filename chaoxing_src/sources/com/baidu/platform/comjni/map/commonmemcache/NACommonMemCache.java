package com.baidu.platform.comjni.map.commonmemcache;

import com.baidu.platform.comjni.NativeComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NACommonMemCache extends NativeComponent {
    private static native long nativeCreate();

    private static native String nativeDecodeUsync(long j11, String str);

    private static native String nativeEnCrypt(long j11, String str);

    private static native String nativeEnCryptWithType(long j11, String str, String str2);

    private static native String nativeEnCryptWithUsync(long j11, String str);

    private static native String nativeGetKeyBundleString(long j11, String str);

    private static native String nativeGetKeyString(long j11, String str);

    private static native String nativeGetPhoneInfoBundle(long j11, boolean z11);

    private static native String nativeGetPhoneInfoUrl(long j11);

    private static native String nativeGetSataInfo(long j11, boolean z11, int i11, int i12);

    private static native void nativeInit(long j11, String str);

    private static native int nativeRelease(long j11);

    private static native void nativeSetKeyBundle(long j11, String str, String str2);

    private static native void nativeSetKeyDouble(long j11, String str, double d11);

    private static native void nativeSetKeyFloat(long j11, String str, float f11);

    private static native void nativeSetKeyInt(long j11, String str, int i11);

    private static native void nativeSetKeyString(long j11, String str, String str2);

    /* renamed from: a */
    public void m16611a(String str, String str2) {
        nativeSetKeyString(this.mNativePointer, str, str2);
    }

    /* renamed from: b */
    public void m16612b(String str) {
        nativeInit(this.mNativePointer, str);
    }

    /* renamed from: a */
    public String m16610a(String str) {
        return nativeGetKeyBundleString(this.mNativePointer, str);
    }

    /* renamed from: b */
    public void m16613b(String str, String str2) {
        nativeSetKeyBundle(this.mNativePointer, str, str2);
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

    public NACommonMemCache() {
        create();
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }
}
