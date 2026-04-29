package com.liulishuo.okdownload.core.exception;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ServerCanceledException extends IOException {
    private final int responseCode;

    public ServerCanceledException(int i11, long j11) {
        super("Response code can't handled on internal " + i11 + " with current offset " + j11);
        this.responseCode = i11;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}
