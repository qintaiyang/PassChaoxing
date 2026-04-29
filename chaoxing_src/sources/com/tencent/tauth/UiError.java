package com.tencent.tauth;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UiError {
    public int errorCode;
    public String errorDetail;
    public String errorMessage;

    public String toString() {
        return "errorCode: " + this.errorCode + ", errorMsg: " + this.errorMessage + ", errorDetail: " + this.errorDetail;
    }

    public UiError(int i11, String str, String str2) {
        this.errorMessage = str;
        this.errorCode = i11;
        this.errorDetail = str2;
    }
}
