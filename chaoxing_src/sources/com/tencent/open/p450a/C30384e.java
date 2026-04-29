package com.tencent.open.p450a;

import android.text.TextUtils;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.tencent.open.log.SLog;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionSpec;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Version;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.open.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30384e implements InterfaceC30380a {

    /* renamed from: a */
    private OkHttpClient f115657a;

    /* renamed from: a */
    private void m123035a(OkHttpClient.Builder builder) {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.a.e$a */
    public static class a implements Interceptor {

        /* renamed from: a */
        private final String f115658a;

        public a(String str) {
            this.f115658a = str;
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            return chain.proceed(chain.request().newBuilder().header("User-Agent", this.f115658a).build());
        }
    }

    /* renamed from: a */
    private void m123034a(String str) {
        String strUserAgent = Version.userAgent();
        if (strUserAgent == null || !strUserAgent.startsWith("okhttp/3")) {
            throw new NoClassDefFoundError();
        }
        a aVar = new a(str);
        OkHttpClient.Builder builderConnectionSpecs = new OkHttpClient.Builder().connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderAddInterceptor = builderConnectionSpecs.connectTimeout(15000L, timeUnit).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).cache(null).addInterceptor(aVar);
        m123035a(builderAddInterceptor);
        this.f115657a = !C0264s.m968a(builderAddInterceptor) ? builderAddInterceptor.build() : NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
    }

    public C30384e(String str) throws NoClassDefFoundError {
        m123034a(str);
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public void mo123023a(long j11, long j12) {
        if (j11 <= 0 || j12 <= 0) {
            return;
        }
        if (this.f115657a.connectTimeoutMillis() == j11 && this.f115657a.readTimeoutMillis() == j12) {
            return;
        }
        SLog.m123118i("OkHttpServiceImpl", "setTimeout changed.");
        OkHttpClient.Builder builderNewBuilder = this.f115657a.newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderWriteTimeout = builderNewBuilder.connectTimeout(j11, timeUnit).readTimeout(j12, timeUnit).writeTimeout(j12, timeUnit);
        this.f115657a = !C0264s.m968a(builderWriteTimeout) ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123020a(String str, String str2) throws IOException {
        SLog.m123118i("OkHttpServiceImpl", "get.");
        if (!TextUtils.isEmpty(str2)) {
            int iIndexOf = str2.indexOf("?");
            if (iIndexOf == -1) {
                str = str + "?";
            } else if (iIndexOf != str.length() - 1) {
                str = str + "&";
            }
            str = str + str2;
        }
        return new C30383d(this.f115657a.newCall(new Request.Builder().url(str).get().build()).execute(), str2.length());
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123021a(String str, Map<String, String> map) throws IOException {
        SLog.m123118i("OkHttpServiceImpl", "post data");
        FormBody.Builder builder = new FormBody.Builder();
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                if (str3 != null) {
                    builder.add(str2, str3);
                }
            }
        }
        FormBody formBodyBuild = builder.build();
        return new C30383d(this.f115657a.newCall(new Request.Builder().url(str).post(formBodyBuild).build()).execute(), (int) formBodyBuild.contentLength());
    }

    @Override // com.tencent.open.p450a.InterfaceC30380a
    /* renamed from: a */
    public InterfaceC30386g mo123022a(String str, Map<String, String> map, Map<String, byte[]> map2) throws IOException {
        if (map2 != null && map2.size() != 0) {
            SLog.m123118i("OkHttpServiceImpl", "post data, has byte data");
            MultipartBody.Builder builder = new MultipartBody.Builder();
            if (map != null && map.size() > 0) {
                for (String str2 : map.keySet()) {
                    String str3 = map.get(str2);
                    if (str3 != null) {
                        builder.addFormDataPart(str2, str3);
                    }
                }
            }
            for (String str4 : map2.keySet()) {
                byte[] bArr = map2.get(str4);
                if (bArr != null && bArr.length > 0) {
                    builder.addFormDataPart(str4, str4, RequestBody.create(MediaType.get("content/unknown"), bArr));
                    SLog.m123124w("OkHttpServiceImpl", "post byte data.");
                }
            }
            MultipartBody multipartBodyBuild = builder.build();
            return new C30383d(this.f115657a.newCall(new Request.Builder().url(str).post(multipartBodyBuild).build()).execute(), (int) multipartBodyBuild.contentLength());
        }
        return mo123021a(str, map);
    }
}
