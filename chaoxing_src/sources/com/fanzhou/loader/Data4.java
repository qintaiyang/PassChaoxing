package com.fanzhou.loader;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Data4<T> implements Serializable {
    private String errorMsg;
    private List<T> msg;
    private int result;

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public List<T> getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(List<T> msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
