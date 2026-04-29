package com.chaoxing.mobile.chat.rtc.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum EaseCallEndReason {
    EaseCallEndReasonHangup(0),
    EaseCallEndReasonCancel(1),
    EaseCallEndReasonRemoteCancel(2),
    EaseCallEndReasonRefuse(3),
    EaseCallEndReasonBusy(4),
    EaseCallEndReasonNoResponse(5),
    EaseCallEndReasonRemoteNoResponse(6),
    EaseCallEndReasonHandleOnOtherDevice(7),
    EaseCallEndReasonRemoteExceptionCancel(8);

    public int code;

    EaseCallEndReason(int code) {
        this.code = code;
    }

    public static EaseCallEndReason getfrom(int code) {
        switch (code) {
            case 0:
                return EaseCallEndReasonHangup;
            case 1:
                return EaseCallEndReasonCancel;
            case 2:
                return EaseCallEndReasonRemoteCancel;
            case 3:
                return EaseCallEndReasonRefuse;
            case 4:
                return EaseCallEndReasonBusy;
            case 5:
                return EaseCallEndReasonNoResponse;
            case 6:
                return EaseCallEndReasonRemoteNoResponse;
            case 7:
                return EaseCallEndReasonHandleOnOtherDevice;
            default:
                return EaseCallEndReasonHangup;
        }
    }
}
