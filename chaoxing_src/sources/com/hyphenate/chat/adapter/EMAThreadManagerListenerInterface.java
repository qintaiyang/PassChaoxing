package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMAThreadManagerListenerInterface {
    void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i11);

    void onMemberExited(EMAThreadInfo eMAThreadInfo);

    void onMemberJoined(EMAThreadInfo eMAThreadInfo);

    void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo);

    void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo);
}
