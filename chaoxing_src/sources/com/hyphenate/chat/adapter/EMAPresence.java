package com.hyphenate.chat.adapter;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAPresence extends EMABase {
    public EMAPresence() {
        nativeInit("");
    }

    public native void nativeFinalize();

    public native long nativeGetExpiryTime();

    public native String nativeGetExt();

    public native long nativeGetLatestTime();

    public native String nativeGetPublisher();

    public native Map<String, Integer> nativeGetStatusList();

    public native void nativeInit(String str);

    public EMAPresence(String str) {
        nativeInit(str);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public long getExpiryTime() {
        return nativeGetExpiryTime();
    }

    public String getExt() {
        return nativeGetExt();
    }

    public long getLatestTime() {
        return nativeGetLatestTime();
    }

    public String getPublisher() {
        return nativeGetPublisher();
    }

    public Map<String, Integer> getStatusList() {
        return nativeGetStatusList();
    }
}
