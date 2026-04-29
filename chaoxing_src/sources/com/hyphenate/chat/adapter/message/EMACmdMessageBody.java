package com.hyphenate.chat.adapter.message;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMACmdMessageBody extends EMAMessageBody {
    public EMACmdMessageBody(String str) {
        nativeInit(str);
    }

    public native String nativeAction();

    public native void nativeDeliverOnlineOnly(boolean z11);

    public native void nativeFinalize();

    public native void nativeInit(EMACmdMessageBody eMACmdMessageBody);

    public native void nativeInit(String str);

    public native boolean nativeIsDeliverOnlineOnly();

    public native Map<String, String> nativeParams();

    public native void nativeSetAction(String str);

    public native void nativeSetParams(Map<String, String> map);

    private EMACmdMessageBody() {
        nativeInit("");
    }

    public String action() {
        return nativeAction();
    }

    public void deliverOnlineOnly(boolean z11) {
        nativeDeliverOnlineOnly(z11);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public boolean isDeliverOnlineOnly() {
        return nativeIsDeliverOnlineOnly();
    }

    public Map<String, String> params() {
        return nativeParams();
    }

    public void setAction(String str) {
        nativeSetAction(str);
    }

    public void setParams(Map<String, String> map) {
        nativeSetParams(map);
    }

    public EMACmdMessageBody(EMACmdMessageBody eMACmdMessageBody) {
        nativeInit(eMACmdMessageBody);
    }
}
