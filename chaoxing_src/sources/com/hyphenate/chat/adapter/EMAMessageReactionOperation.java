package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessageReactionOperation extends EMABase {
    public EMAMessageReactionOperation() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native int nativeGetOperation();

    public native String nativeGetReaction();

    public native String nativeGetUserId();

    public native void nativeInit();

    public native void nativeInit(EMAMessageReaction eMAMessageReaction);

    public EMAMessageReactionOperation(EMAMessageReaction eMAMessageReaction) {
        nativeInit(eMAMessageReaction);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public int getOperation() {
        return nativeGetOperation();
    }

    public String getReaction() {
        return nativeGetReaction();
    }

    public String getUserId() {
        return nativeGetUserId();
    }
}
