package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMARHttpCallback extends EMABase {
    public EMARHttpCallback() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native void nativeInit();

    public native void nativeInit(EMARHttpCallback eMARHttpCallback);

    public native void native_onProgress(double d11, double d12);

    public EMARHttpCallback(EMARHttpCallback eMARHttpCallback) {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onProgress(double d11, double d12) {
        native_onProgress(d11, d12);
    }
}
