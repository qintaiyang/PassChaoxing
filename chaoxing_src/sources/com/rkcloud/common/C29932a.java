package com.rkcloud.common;

import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.rkcloud.common.JsonLoggingInterceptor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C35645f0;
import l00.C37291c;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.WebSocketListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.rkcloud.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29932a {

    /* renamed from: a */
    public static final C29932a f113466a = new C29932a();

    /* renamed from: b */
    public static final MediaType f113467b = MediaType.Companion.get("application/json;charset=UTF-8");

    /* renamed from: c */
    public static final JsonLoggingInterceptor f113468c;

    /* renamed from: d */
    public static final OkHttpClient f113469d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.common.a$a */
    public static final class a implements JsonLoggingInterceptor.InterfaceC29931a {

        /* renamed from: a */
        public static final a f113470a = new a();

        @Override // com.rkcloud.common.JsonLoggingInterceptor.InterfaceC29931a
        /* renamed from: a */
        public final void mo121107a(String it) {
            C35645f0.m144276p(it, "it");
            C37291c.m153262d("OkHttpUtils", "HttpLogger: " + it);
        }
    }

    static {
        JsonLoggingInterceptor jsonLoggingInterceptor = new JsonLoggingInterceptor(a.f113470a);
        jsonLoggingInterceptor.m121103a(JsonLoggingInterceptor.Level.BODY);
        f113468c = jsonLoggingInterceptor;
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(jsonLoggingInterceptor);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builderAddInterceptor.pingInterval(20L, timeUnit).connectTimeout(20L, timeUnit).readTimeout(20L, timeUnit).writeTimeout(120L, timeUnit);
        f113469d = !C0264s.m968a(builderWriteTimeout) ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
    }

    /* renamed from: d */
    public final void m121111d(Request request, WebSocketListener listener) {
        C35645f0.m144276p(request, "request");
        C35645f0.m144276p(listener, "listener");
        OkHttpClient okHttpClient = f113469d;
        if (C0264s.m968a(okHttpClient)) {
            NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, request, listener);
        } else {
            okHttpClient.newWebSocket(request, listener);
        }
    }

    /* renamed from: a */
    public final Response m121108a(String url, String json) {
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(json, "json");
        RequestBody.Companion companion = RequestBody.Companion;
        MediaType mediaType = f113467b;
        return f113469d.newCall(new Request.Builder().header("Content-Type", mediaType.toString()).url(url).post(companion.create(json, mediaType)).build()).execute();
    }

    /* renamed from: b */
    public final void m121109b(String url, String json, Callback callback) {
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(json, "json");
        C35645f0.m144276p(callback, "callback");
        try {
            RequestBody.Companion companion = RequestBody.Companion;
            MediaType mediaType = f113467b;
            f113469d.newCall(new Request.Builder().url(url).header("Content-Type", mediaType.toString()).post(companion.create(json, mediaType)).build()).enqueue(callback);
        } catch (Exception e11) {
            C37291c.m153263e("OkHttpUtils", "postJson: ", e11);
        }
    }

    /* renamed from: c */
    public final void m121110c(String url, RequestBody body, Callback callback) {
        C35645f0.m144276p(url, "url");
        C35645f0.m144276p(body, "body");
        C35645f0.m144276p(callback, "callback");
        try {
            f113469d.newCall(new Request.Builder().header("Content-Type", MultipartBody.FORM.toString()).url(url).post(body).build()).enqueue(callback);
        } catch (Exception e11) {
            C37291c.m153263e("OkHttpUtils", "postForm: ", e11);
        }
    }
}
