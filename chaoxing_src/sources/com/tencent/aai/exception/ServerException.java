package com.tencent.aai.exception;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ServerException extends Exception {
    private final int code;
    private final String message;

    @Override // java.lang.Throwable
    public String toString() {
        return "code=" + this.code + ", message=" + this.message;
    }

    public ServerException(int i11, String str) {
        this.code = i11;
        this.message = str;
    }
}
