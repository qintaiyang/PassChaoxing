package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAPresenceManager extends EMABase {
    public native void nativeAddListener(EMAPresenceManagerListener eMAPresenceManagerListener);

    public native void nativeClearListener();

    public native List<EMAPresence> nativeFetchPresenceStatus(List<String> list, EMAError eMAError);

    public native List<String> nativeFetchSubscribedMembers(int i11, int i12, EMAError eMAError);

    public native void nativePublishPresence(int i11, String str, EMAError eMAError);

    public native void nativeRemoveListener(EMAPresenceManagerListener eMAPresenceManagerListener);

    public native List<EMAPresence> nativeSubscribePresences(List<String> list, long j11, EMAError eMAError);

    public native void nativeUnsubscribePresences(List<String> list, EMAError eMAError);

    public void publishPresence(String str, EMAError eMAError) {
        nativePublishPresence(1, str, eMAError);
    }

    public void addListener(EMAPresenceManagerListener eMAPresenceManagerListener) {
        nativeAddListener(eMAPresenceManagerListener);
    }

    public List<EMAPresence> fetchPresenceStatus(List<String> list, EMAError eMAError) {
        return nativeFetchPresenceStatus(list, eMAError);
    }

    public List<String> fetchSubscribedMembers(int i11, int i12, EMAError eMAError) {
        return nativeFetchSubscribedMembers(i11, i12, eMAError);
    }

    public List<EMAPresence> subscribePresences(List<String> list, long j11, EMAError eMAError) {
        return nativeSubscribePresences(list, j11, eMAError);
    }

    public void unsubscribePresences(List<String> list, EMAError eMAError) {
        nativeUnsubscribePresences(list, eMAError);
    }
}
