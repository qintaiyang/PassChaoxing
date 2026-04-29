package com.rongkecloud.android.lps;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKPushMessageListener {
    void onConnectionChange(String str, ConnectState connectState);

    void onReciveAuthResult(String str, boolean z11);

    void onReciveMessage(String str, String str2);
}
