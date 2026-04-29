package com.taobao.accs;

import androidx.annotation.Keep;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IAppReceiver {
    @Keep
    Map<String, String> getAllServices();

    @Keep
    String getService(String str);

    @Keep
    void onBindApp(int i11);

    @Keep
    void onBindUser(String str, int i11);

    @Keep
    void onData(String str, String str2, byte[] bArr);

    @Keep
    void onSendData(String str, int i11);

    @Keep
    void onUnbindApp(int i11);

    @Keep
    void onUnbindUser(int i11);
}
