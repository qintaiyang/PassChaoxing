package com.fanzhou.p294to;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TMsgList2<T> implements Serializable {
    private static final long serialVersionUID = -5150993424850904546L;
    private T data;
    private String msg;
    private int result;

    public TMsgList2() {
    }

    public TMsgList2(T msg, int result, String errorMsg) {
        this.data = msg;
        this.result = result;
        this.msg = errorMsg;
    }

    public T getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(T pData) {
        this.data = pData;
    }

    public void setErrorMsg(String errorMsg) {
        this.msg = errorMsg;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
