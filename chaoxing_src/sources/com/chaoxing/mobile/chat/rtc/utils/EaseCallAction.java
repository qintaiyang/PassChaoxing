package com.chaoxing.mobile.chat.rtc.utils;

import com.chaoxing.mobile.chat.widget.C10256w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum EaseCallAction {
    CALL_INVITE(C10256w.f34845x),
    CALL_ALERT("alert"),
    CALL_CONFIRM_RING("confirmRing"),
    CALL_CANCEL("cancelCall"),
    CALL_ANSWER("answerCall"),
    CALL_END("endCall"),
    CALL_CONFIRM_CALLEE("confirmCallee");

    public String state;

    EaseCallAction(String state) {
        this.state = state;
    }

    public static EaseCallAction getfrom(String state) {
        state.getClass();
        switch (state) {
            case "endCall":
                return CALL_END;
            case "invite":
                return CALL_INVITE;
            case "confirmCallee":
                return CALL_CONFIRM_CALLEE;
            case "alert":
                return CALL_ALERT;
            case "confirmRing":
                return CALL_CONFIRM_RING;
            case "answerCall":
                return CALL_ANSWER;
            case "cancelCall":
                return CALL_CANCEL;
            default:
                return CALL_INVITE;
        }
    }
}
