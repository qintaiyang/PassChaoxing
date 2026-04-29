package com.landicorp.robert.comm.api;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface CommunicationCallBack {
    void onError(int i11, String str);

    void onHealthDataChange(byte[] bArr);

    void onProgress(byte[] bArr);

    void onReceive(byte[] bArr);

    void onSendOK();

    void onTimeout();
}
