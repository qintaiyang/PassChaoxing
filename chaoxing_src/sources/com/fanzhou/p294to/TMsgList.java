package com.fanzhou.p294to;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TMsgList<T> implements Serializable {
    private static final long serialVersionUID = -5150993424850904546L;
    private String errorMsg;
    private List<T> msg;
    private int pageCount;
    private int result;

    public TMsgList() {
    }

    public TMsgList(List<T> msg, int result, String errorMsg) {
        this.msg = msg;
        this.result = result;
        this.errorMsg = errorMsg;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public List<T> getMsg() {
        return this.msg;
    }

    public int getPageCount() {
        return this.pageCount;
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

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
