package com.chaoxing.mobile.chat.rtc.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum EaseCallState {
    CALL_IDLE(0),
    CALL_OUTGOING(1),
    CALL_ALERTING(2),
    CALL_ANSWERED(3);

    public int code;

    public static EaseCallState getfrom(int code) {
        return code != 0 ? code != 1 ? code != 2 ? code != 3 ? CALL_IDLE : CALL_ANSWERED : CALL_ALERTING : CALL_OUTGOING : CALL_IDLE;
    }

    EaseCallState(int code) {
        this.code = code;
    }
}
