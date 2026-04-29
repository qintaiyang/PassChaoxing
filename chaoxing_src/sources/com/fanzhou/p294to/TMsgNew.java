package com.fanzhou.p294to;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TMsgNew<T> implements Serializable {
    private String errorCode;
    private String errorMsg;
    private String inviteUnitJson;
    private T msg;
    private String msgOk;
    private int result;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getInviteUnitJson() {
        return this.inviteUnitJson;
    }

    public T getMsg() {
        return this.msg;
    }

    public String getMsgOk() {
        return this.msgOk;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setInviteUnitJson(String inviteUnitJson) {
        this.inviteUnitJson = inviteUnitJson;
    }

    public void setMsg(T msg) {
        this.msg = msg;
    }

    public void setMsgOK(String msgOk) {
        this.msgOk = msgOk;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
