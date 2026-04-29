package com.heytap.msp.push.callback;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ICallBackResultService {
    void onError(int i11, String str, String str2, String str3);

    void onGetNotificationStatus(int i11, int i12);

    void onGetPushStatus(int i11, int i12);

    void onRegister(int i11, String str, String str2, String str3);

    void onSetPushTime(int i11, String str);

    void onUnRegister(int i11, String str, String str2);
}
