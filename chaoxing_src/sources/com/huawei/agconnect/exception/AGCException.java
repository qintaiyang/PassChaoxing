package com.huawei.agconnect.exception;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AGCException extends Exception {
    private int code;
    private String errMsg;

    public int getCode() {
        return this.code;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return " code: " + this.code + " message: " + this.errMsg;
    }

    public AGCException(String str, int i11) {
        this.code = i11;
        this.errMsg = str;
    }
}
