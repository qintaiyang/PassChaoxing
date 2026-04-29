package com.chaoxing.mobile.resource;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FlowerDataList<T> implements Serializable {
    private static final long serialVersionUID = -5150993424850904546L;
    private List<T> data;
    private String errorMsg;
    private String msg;
    private int result;

    public FlowerDataList() {
    }

    public FlowerDataList(List<T> data, int result, String errorMsg) {
        this.data = data;
        this.result = result;
        this.errorMsg = errorMsg;
    }

    public List<T> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
