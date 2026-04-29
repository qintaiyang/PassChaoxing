package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAConnectionListener extends EMABase implements EMAConnectionListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public boolean verifyServerCert(List<String> list, String str) {
        return true;
    }

    public EMAConnectionListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onConnected() {
    }

    public void onOfflineMessageSyncFinish() {
    }

    public void onOfflineMessageSyncStart() {
    }

    public void onDatabaseOpened(int i11) {
    }

    public void onTokenNotification(int i11) {
    }

    public void onDisconnected(int i11, EMALogoutInfo eMALogoutInfo) {
    }

    public void onReceiveToken(String str, long j11) {
    }
}
