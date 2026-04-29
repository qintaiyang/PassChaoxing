package com.chaoxing.android.cxhttp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ResponseData<T> implements Serializable {
    public final T data;
    public final String message;
    public final int status;

    @NonNull
    public String toString() {
        return "ResponseData{status=" + this.status + ", data=" + this.data + ", message='" + this.message + "'}";
    }

    public ResponseData(int i11, @Nullable T t11, @Nullable String str) {
        this.status = i11;
        this.data = t11;
        this.message = str;
    }
}
