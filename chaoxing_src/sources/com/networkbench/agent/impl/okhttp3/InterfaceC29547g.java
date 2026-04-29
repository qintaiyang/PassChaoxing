package com.networkbench.agent.impl.okhttp3;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC29547g {
    /* renamed from: a */
    void mo118836a(NBSTransactionState nBSTransactionState, IOException iOException) throws Exception;

    /* renamed from: a */
    void mo118837a(Request request, NBSTransactionState nBSTransactionState) throws Exception;

    /* renamed from: a */
    void mo118838a(Response response, NBSTransactionState nBSTransactionState) throws Exception;

    /* renamed from: a */
    boolean mo118839a();

    /* renamed from: b */
    boolean mo118840b();
}
