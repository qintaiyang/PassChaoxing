package com.chaoxing.aicommon.http;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServerException extends HttpException {
    private static final String DEFAULT_MESSAGE = "服务异常，请稍后再试";
    public final int code;

    public ServerException(int code) {
        this(code, "服务异常，请稍后再试");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ServerException(int code, String message) {
        if (message == null) {
            message = "服务异常，请稍后再试(" + code + ")";
        }
        super(message);
        this.code = code;
    }
}
