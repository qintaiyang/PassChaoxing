package com.chaoxing.mobile.chat.rtc.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum SdkType {
    AGORA(0),
    RONGKE(1);

    public int code;

    public static SdkType getfrom(int code) {
        return code == 0 ? AGORA : RONGKE;
    }

    SdkType(int code) {
        this.code = code;
    }
}
