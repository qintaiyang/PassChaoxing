package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMAConnectionListenerInterface {
    void onConnected();

    void onDatabaseOpened(int i11);

    void onDisconnected(int i11, EMALogoutInfo eMALogoutInfo);

    void onOfflineMessageSyncFinish();

    void onOfflineMessageSyncStart();

    void onReceiveToken(String str, long j11);

    void onTokenNotification(int i11);

    boolean verifyServerCert(List<String> list, String str);
}
