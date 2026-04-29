package com.chaoxing.aicore.coze.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeDataModel2<T> implements Serializable {
    private T data;
    private boolean status;

    public T getData() {
        return this.data;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
