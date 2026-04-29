package com.chaoxing.mobile.chat.rtc.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum EaseCallType {
    SINGLE_VOICE_CALL(0);

    public int code;

    public static EaseCallType getfrom(int code) {
        return code != 0 ? SINGLE_VOICE_CALL : SINGLE_VOICE_CALL;
    }

    EaseCallType(int code) {
        this.code = code;
    }
}
