package com.chaoxing.library.network;

import com.chaoxing.library.exception.IOMessageException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ServerException extends IOMessageException {
    public static final String DEFAULT_MESSAGE = "服务异常，请稍后再试";
    private int code;

    public ServerException() {
        super(DEFAULT_MESSAGE);
    }

    public ServerException(int code) {
        super("服务异常，请稍后再试(" + code + ")");
    }

    public int getCode() {
        return this.code;
    }

    public ServerException(String message) {
        super(message);
    }
}
