package com.networkbench.agent.impl.instrumentation.okhttp2;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSCallbackExtension implements Callback {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private Callback impl;
    private NBSTransactionState transactionState;

    /* renamed from: a */
    private void m118598a(Response response) throws Exception {
        if (Harvest.isHttp_network_enabled() && !m118597a().isComplete()) {
            NBSOkHttp2TransactionStateUtil.inspectAndInstrumentResponse(m118597a(), response);
        }
    }

    public NBSCallbackExtension(Callback callback, NBSTransactionState nBSTransactionState) {
        this.impl = callback;
        this.transactionState = nBSTransactionState;
    }

    public void onFailure(Request request, IOException iOException) {
        try {
            m118599a(iOException);
        } catch (Exception e11) {
            C29245h.m117481h("NBSCallbackExtension onFailure : " + e11);
        }
        this.impl.onFailure(request, iOException);
    }

    public void onResponse(Response response) throws IOException {
        try {
            m118598a(response);
        } catch (Throwable th2) {
            C29245h.m117481h("NBSCallbackExtension onResponse " + th2);
        }
        this.impl.onResponse(response);
    }

    /* renamed from: a */
    private NBSTransactionState m118597a() {
        return this.transactionState;
    }

    /* renamed from: a */
    private void m118599a(Exception exc) throws Exception {
        if (Harvest.isHttp_network_enabled()) {
            NBSTransactionState nBSTransactionStateM118597a = m118597a();
            NBSTransactionStateUtil.setErrorCodeFromException(nBSTransactionStateM118597a, exc);
            if (nBSTransactionStateM118597a.isComplete() || nBSTransactionStateM118597a.end() == null) {
                return;
            }
            if (nBSTransactionStateM118597a.isError()) {
                String exception = nBSTransactionStateM118597a.getException() != null ? nBSTransactionStateM118597a.getException() : "";
                log.mo117454a("error message:" + exception);
                nBSTransactionStateM118597a.setErrorDataInfo(exception, new HashMap(), "");
            }
            C29680ae.m119551a(new C29318c(nBSTransactionStateM118597a));
        }
    }
}
