package com.chaoxing.mobile.notify.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TListNewData<T> implements Serializable {
    private DataInfo<T> data;
    private String errorMsg;
    private String msg;
    private int result;

    public DataInfo getData() {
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

    public void setData(DataInfo pData) {
        this.data = pData;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String pMsg) {
        this.msg = pMsg;
    }

    public void setResult(int pResult) {
        this.result = pResult;
    }
}
