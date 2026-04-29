package com.bumptech.glide.load;

import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class HttpException extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public HttpException(int i11) {
        this("Http request failed", i11);
    }

    @Deprecated
    public HttpException(String str) {
        this(str, -1);
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpException(String str, int i11) {
        this(str, i11, null);
    }

    public HttpException(String str, int i11, @Nullable Throwable th2) {
        super(str + ", status code: " + i11, th2);
        this.statusCode = i11;
    }
}
