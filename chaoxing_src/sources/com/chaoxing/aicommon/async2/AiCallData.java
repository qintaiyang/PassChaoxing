package com.chaoxing.aicommon.async2;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCallData<T> implements Serializable {
    private static final int ERROR = 0;
    private static final int SUCCESS = 1;
    private T data;
    private int status;
    private Throwable throwable;

    public static <T> AiCallData<T> buildError(Throwable tr2) {
        return new AiCallData<>(0, null, tr2);
    }

    public static <T> AiCallData<T> buildSuccess(T data) {
        return new AiCallData<>(1, data, null);
    }

    public T getData() {
        return this.data;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public boolean isError() {
        return this.status == 0;
    }

    public boolean isSuccess() {
        return this.status == 1;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setThrowable(Throwable throwable) {
        this.throwable = throwable;
    }

    private AiCallData(int status, T data, Throwable tr2) {
        this.status = status;
        this.data = data;
        this.throwable = tr2;
    }
}
