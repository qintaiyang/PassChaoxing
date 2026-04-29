package com.chaoxing.mobile.forward;

import com.fanzhou.util.C26104j;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13448l implements Interceptor {
    /* renamed from: a */
    public final String m51810a(long timeMillis) {
        return C26104j.m106658d(timeMillis + "t&jrCPNpJgrFkmjE");
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        builderNewBuilder.header("token", m51810a(jCurrentTimeMillis));
        builderNewBuilder.header("timestamp", jCurrentTimeMillis + "");
        builderNewBuilder.header("Content-Type", "application/json");
        return chain.proceed(builderNewBuilder.build());
    }
}
