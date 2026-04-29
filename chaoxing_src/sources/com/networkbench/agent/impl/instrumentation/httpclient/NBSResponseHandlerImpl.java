package com.networkbench.agent.impl.instrumentation.httpclient;

import com.networkbench.agent.impl.instrumentation.NBSHttpClientUtil;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSResponseHandlerImpl<T> implements ResponseHandler<T> {
    private final ResponseHandler<T> impl;
    private final NBSTransactionState transactionState;

    public static <T> ResponseHandler<? extends T> wrap(ResponseHandler<? extends T> responseHandler, NBSTransactionState nBSTransactionState) {
        return new NBSResponseHandlerImpl(responseHandler, nBSTransactionState);
    }

    @Override // org.apache.http.client.ResponseHandler
    public T handleResponse(HttpResponse httpResponse) throws IOException {
        NBSHttpClientUtil.inspectAndInstrument(this.transactionState, httpResponse);
        return this.impl.handleResponse(httpResponse);
    }

    private NBSResponseHandlerImpl(ResponseHandler<T> responseHandler, NBSTransactionState nBSTransactionState) {
        this.impl = responseHandler;
        this.transactionState = nBSTransactionState;
    }
}
