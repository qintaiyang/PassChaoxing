package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessageReaction extends EMABase {
    public EMAMessageReaction() {
        nativeInit();
    }

    public native int nativeCount();

    public native void nativeFinalize();

    public native void nativeInit();

    public native void nativeInit(EMAMessageReaction eMAMessageReaction);

    public native String nativeReaction();

    public native boolean nativeState();

    public native List<String> nativeUserList();

    public EMAMessageReaction(EMAMessageReaction eMAMessageReaction) {
        nativeInit(eMAMessageReaction);
    }

    public int count() {
        return nativeCount();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String reaction() {
        return nativeReaction();
    }

    public boolean state() {
        return nativeState();
    }

    public List<String> userList() {
        return nativeUserList();
    }
}
