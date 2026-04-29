package com.ndk.cxim;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMException extends Exception implements Serializable {
    private static final long serialVersionUID = 1;
    protected int errorCode;

    public CXIMException() {
        this.errorCode = -1;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int var1) {
        this.errorCode = var1;
    }

    public CXIMException(String var1) {
        super(var1);
        this.errorCode = -1;
    }

    public CXIMException(String var1, Throwable var2) {
        super(var1);
        this.errorCode = -1;
        super.initCause(var2);
    }

    public CXIMException(int var1, String var2) {
        super(var2);
        this.errorCode = var1;
    }
}
