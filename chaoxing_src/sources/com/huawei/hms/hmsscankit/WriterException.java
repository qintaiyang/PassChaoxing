package com.huawei.hms.hmsscankit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class WriterException extends Exception {
    public WriterException() {
    }

    public WriterException(String str, String str2) {
        super(str2 + " Format | " + str);
    }

    public WriterException(String str) {
        super(str);
    }

    public WriterException(Throwable th2) {
        super(th2);
    }
}
