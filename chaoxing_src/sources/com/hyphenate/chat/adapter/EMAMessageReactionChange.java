package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessageReactionChange extends EMABase {
    public EMAMessageReactionChange() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native String nativeGetFrom();

    public native String nativeGetMessageId();

    public native List<EMAMessageReaction> nativeGetMessageReactionList();

    public native List<EMAMessageReactionOperation> nativeGetOperations();

    public native String nativeGetTo();

    public native void nativeInit();

    public native void nativeInit(EMAMessageReactionChange eMAMessageReactionChange);

    public EMAMessageReactionChange(EMAMessageReactionChange eMAMessageReactionChange) {
        nativeInit(eMAMessageReactionChange);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getFrom() {
        return nativeGetFrom();
    }

    public String getMessageId() {
        return nativeGetMessageId();
    }

    public List<EMAMessageReaction> getMessageReactionList() {
        return nativeGetMessageReactionList();
    }

    public List<EMAMessageReactionOperation> getOperations() {
        return nativeGetOperations();
    }

    public String getTo() {
        return nativeGetTo();
    }
}
