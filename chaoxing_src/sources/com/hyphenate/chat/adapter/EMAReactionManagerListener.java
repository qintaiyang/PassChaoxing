package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAReactionManagerListener extends EMABase implements EMAReactionManagerListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAReactionManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onMessageReactionDidChange(List<EMAMessageReactionChange> list) {
    }
}
