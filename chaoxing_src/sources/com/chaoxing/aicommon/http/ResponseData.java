package com.chaoxing.aicommon.http;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ResponseData<T> implements Serializable {
    public final T data;
    public final String message;
    public final int status;

    public ResponseData(int status, @Nullable T data) {
        this(status, data, null);
    }

    public ResponseData(int status, @Nullable String message) {
        this(status, null, message);
    }

    public String toString() {
        return "HttpBody{status=" + this.status + ", data=" + this.data + ", message='" + this.message + "'}";
    }

    public ResponseData(@Nullable String message) {
        this(0, null, message);
    }

    public ResponseData(int status, @Nullable T data, @Nullable String message) {
        this.status = status;
        this.data = data;
        this.message = message;
    }
}
