package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAThreadManagerListener extends EMABase implements EMAThreadManagerListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAThreadManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onMemberExited(EMAThreadInfo eMAThreadInfo) {
    }

    public void onMemberJoined(EMAThreadInfo eMAThreadInfo) {
    }

    public void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo) {
    }

    public void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo) {
    }

    public void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i11) {
    }
}
