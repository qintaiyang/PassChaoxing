package com.taobao.accs.base;

import androidx.annotation.Keep;
import com.taobao.accs.base.TaoBaseService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface AccsDataListener {
    @Keep
    void onAntiBrush(boolean z11, TaoBaseService.ExtraInfo extraInfo);

    @Keep
    void onBind(String str, int i11, TaoBaseService.ExtraInfo extraInfo);

    @Keep
    void onConnected(TaoBaseService.ConnectInfo connectInfo);

    @Keep
    void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo);

    @Keep
    void onDisconnected(TaoBaseService.ConnectInfo connectInfo);

    @Keep
    void onResponse(String str, String str2, int i11, byte[] bArr, TaoBaseService.ExtraInfo extraInfo);

    @Keep
    void onSendData(String str, String str2, int i11, TaoBaseService.ExtraInfo extraInfo);

    @Keep
    void onUnbind(String str, int i11, TaoBaseService.ExtraInfo extraInfo);
}
