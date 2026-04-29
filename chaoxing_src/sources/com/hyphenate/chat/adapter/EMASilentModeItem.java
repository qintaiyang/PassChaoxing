package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMASilentModeItem extends EMABase {
    public native void nativeFinalize();

    public native String nativeGetConversationId();

    public native int nativeGetConversationType();

    public native long nativeGetExpireTimestamp();

    public native int nativeGetRemindType();

    public native EMASilentModeTime nativeGetSilentModeEndTime();

    public native EMASilentModeTime nativeGetSilentModeStartTime();

    public native void nativeInit();

    public EMASilentModeItem() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getConversationId() {
        return nativeGetConversationId();
    }

    public int getConversationType() {
        return nativeGetConversationType();
    }

    public long getExpireTimestamp() {
        return nativeGetExpireTimestamp();
    }

    public int getRemindType() {
        return nativeGetRemindType();
    }

    public EMASilentModeTime getSilentModeEndTime() {
        return nativeGetSilentModeEndTime();
    }

    public EMASilentModeTime getSilentModeStartTime() {
        return nativeGetSilentModeStartTime();
    }
}
