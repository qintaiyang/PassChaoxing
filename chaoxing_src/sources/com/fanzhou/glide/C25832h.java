package com.fanzhou.glide;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25832h implements Interceptor {

    /* renamed from: a */
    public static final Map<String, InterfaceC25833i> f98868a = new HashMap();

    /* renamed from: a */
    public static void m105586a(String url, InterfaceC25833i progressListener) {
        f98868a.put(url, progressListener);
    }

    /* renamed from: b */
    public static void m105587b(String url) {
        f98868a.remove(url);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        return responseProceed.newBuilder().body(new C25834j(request.url().toString(), responseProceed.body())).build();
    }
}
