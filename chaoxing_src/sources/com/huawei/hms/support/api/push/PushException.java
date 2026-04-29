package com.huawei.hms.support.api.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PushException extends RuntimeException {
    public static final String EXCEPTION_SEND_FAILED = "send message failed";

    public PushException() {
    }

    public PushException(String str, Throwable th2) {
        super(str, th2);
    }

    public PushException(String str) {
        super(str);
    }

    public PushException(Throwable th2) {
        super(th2);
    }
}
