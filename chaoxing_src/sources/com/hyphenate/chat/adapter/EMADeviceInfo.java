package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMADeviceInfo extends EMABase {
    public native void nativeFinalize();

    public native String nativeGetDeviceName();

    public native String nativeGetDeviceUUID();

    public native String nativeGetResource();

    public native void nativeInit();

    public native void nativeSetDeviceName(String str);

    public native void nativeSetDeviceUUID(String str);

    public native void nativeSetResource(String str);

    public EMADeviceInfo() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getDeviceName() {
        return nativeGetDeviceName();
    }

    public String getDeviceUUID() {
        return nativeGetDeviceUUID();
    }

    public String getResource() {
        return nativeGetResource();
    }

    public void setDeviceName(String str) {
        nativeSetDeviceName(str);
    }

    public void setDeviceUUID(String str) {
        nativeSetDeviceUUID(str);
    }

    public void setResource(String str) {
        nativeSetResource(str);
    }
}
