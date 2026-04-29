package com.chaoxing.mobile.chat.rtc.base;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum InsertMessageType {
    INSERT_TYPE_DEFAULT(0),
    INSERT_TYPE_CANCEL_TIMEOUT(1);

    public int code;

    public static InsertMessageType getfrom(int code) {
        return code != 0 ? INSERT_TYPE_DEFAULT : INSERT_TYPE_CANCEL_TIMEOUT;
    }

    InsertMessageType(int code) {
        this.code = code;
    }
}
