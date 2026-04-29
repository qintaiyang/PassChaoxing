package com.chaoxing.aicore.request.model;

import java.io.Serializable;
import java.util.HashMap;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AgentResult implements Serializable {
    private AbstractC40454m message;
    private HashMap<String, String> params;
    private int resultType;
    private String url;

    public AbstractC40454m getMessage() {
        return this.message;
    }

    public HashMap<String, String> getParams() {
        return this.params;
    }

    public int getResultType() {
        return this.resultType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setMessage(AbstractC40454m message) {
        this.message = message;
    }

    public void setParams(HashMap<String, String> params) {
        this.params = params;
    }

    public void setResultType(int resultType) {
        this.resultType = resultType;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
