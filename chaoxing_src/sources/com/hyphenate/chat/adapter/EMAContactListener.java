package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAContactListener extends EMABase implements EMAContactListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAContactListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onContactAdded(String str) {
    }

    public void onContactAgreed(String str) {
    }

    public void onContactDeleted(String str) {
    }

    public void onContactRefused(String str) {
    }

    public void onContactInvited(String str, String str2) {
    }
}
