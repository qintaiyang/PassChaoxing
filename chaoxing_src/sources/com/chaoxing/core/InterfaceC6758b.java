package com.chaoxing.core;

import java.io.IOException;
import java.util.concurrent.Future;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6758b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.b$a */
    public interface a {
        /* renamed from: a */
        void mo24569a(Response response, Object attachment, IOException e11) throws IOException;
    }

    /* renamed from: a */
    void mo24566a(Request request, a callback);

    /* renamed from: b */
    Future<Response> mo24567b(Request request);

    /* renamed from: c */
    void mo24568c(Request request, Object attachment, a callback);

    boolean isReady();
}
