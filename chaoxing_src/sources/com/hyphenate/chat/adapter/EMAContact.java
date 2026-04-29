package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAContact extends EMABase {
    public native void nativeFinalize();

    public native String nativeGetRemark();

    public native String nativeGetUsername();

    public native void nativeInit();

    public native void nativeSetRemark(String str);

    public native void nativeSetUsername(String str);

    public EMAContact() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getRemark() {
        return nativeGetRemark();
    }

    public String getUsername() {
        return nativeGetUsername();
    }

    public void setRemark(String str) {
        nativeSetRemark(str);
    }

    public void setUsername(String str) {
        nativeSetUsername(str);
    }
}
