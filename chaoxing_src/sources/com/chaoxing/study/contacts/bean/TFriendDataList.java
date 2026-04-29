package com.chaoxing.study.contacts.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TFriendDataList implements Serializable {
    private TFriendList data;
    private String errorMsg;
    private String mcode;
    private String msg;
    private int result;

    public TFriendList getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMcode() {
        return this.mcode;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(TFriendList data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMcode(String mcode) {
        this.mcode = mcode;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
