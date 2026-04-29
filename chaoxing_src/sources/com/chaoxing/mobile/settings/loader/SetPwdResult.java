package com.chaoxing.mobile.settings.loader;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SetPwdResult implements Serializable {
    private String errorMsg;
    private String mes;
    private boolean result;

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMes() {
        return this.mes;
    }

    public boolean getResult() {
        return this.result;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public void setResult(boolean result) {
        this.result = result;
    }
}
