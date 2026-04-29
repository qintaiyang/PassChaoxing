package com.taobao.accs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IServiceReceiver {
    void onBind(String str, int i11);

    void onData(String str, String str2, String str3, byte[] bArr);

    void onResponse(String str, String str2, int i11, byte[] bArr);

    void onSendData(String str, String str2, int i11);

    void onUnbind(String str, int i11);
}
