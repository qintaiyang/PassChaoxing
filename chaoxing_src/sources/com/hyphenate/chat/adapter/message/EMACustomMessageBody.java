package com.hyphenate.chat.adapter.message;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMACustomMessageBody extends EMAMessageBody {
    public EMACustomMessageBody(String str) {
        nativeInit(str);
    }

    public native String nativeEvent();

    public native void nativeFinalize();

    public native void nativeInit(EMACustomMessageBody eMACustomMessageBody);

    public native void nativeInit(String str);

    public native Map<String, String> nativeParams();

    public native void nativeSetEvent(String str);

    public native void nativeSetParams(Map<String, String> map);

    private EMACustomMessageBody() {
        nativeInit("");
    }

    public String event() {
        return nativeEvent();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public Map<String, String> params() {
        return nativeParams();
    }

    public void setEvent(String str) {
        nativeSetEvent(str);
    }

    public void setParams(Map<String, String> map) {
        nativeSetParams(map);
    }

    public EMACustomMessageBody(EMACustomMessageBody eMACustomMessageBody) {
        nativeInit(eMACustomMessageBody);
    }
}
