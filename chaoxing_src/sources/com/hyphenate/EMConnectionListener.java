package com.hyphenate;

import com.hyphenate.chat.EMLoginExtensionInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMConnectionListener {
    void onConnected();

    void onDisconnected(int i11);

    @Deprecated
    void onLogout(int i11);

    void onLogout(int i11, EMLoginExtensionInfo eMLoginExtensionInfo);

    @Deprecated
    void onLogout(int i11, String str);

    void onOfflineMessageSyncFinish();

    void onOfflineMessageSyncStart();

    void onTokenExpired();

    void onTokenWillExpire();
}
