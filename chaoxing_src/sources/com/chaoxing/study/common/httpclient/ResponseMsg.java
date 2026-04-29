package com.chaoxing.study.common.httpclient;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResponseMsg<T> implements Serializable {
    private String errorMsg;
    private T msg;
    private int result;

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public T getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setMsg(T t11) {
        this.msg = t11;
    }

    public void setResult(int i11) {
        this.result = i11;
    }
}
