package com.hyphenate.chat.adapter.message;

import com.hyphenate.chat.adapter.EMABase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAMessagePinInfo extends EMABase {
    public native void nativeFinalize();

    public native void nativeInit();

    public native String nativePinBy();

    public native long nativePinnedAt();

    public EMAMessagePinInfo() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public long pinnedAt() {
        return nativePinnedAt();
    }

    public String pinnedBy() {
        return nativePinBy();
    }
}
