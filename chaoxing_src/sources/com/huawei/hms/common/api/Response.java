package com.huawei.hms.common.api;

import com.huawei.hms.support.api.client.Result;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Response<T extends Result> {
    protected T result;

    public Response() {
    }

    public Response(T t11) {
        this.result = t11;
    }

    public T getResult() {
        return this.result;
    }

    public void setResult(T t11) {
        this.result = t11;
    }
}
