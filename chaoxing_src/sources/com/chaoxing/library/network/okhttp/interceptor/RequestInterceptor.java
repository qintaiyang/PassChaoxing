package com.chaoxing.library.network.okhttp.interceptor;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RequestInterceptor implements Interceptor {

    /* renamed from: a */
    public METHOD f26559a;

    /* renamed from: b */
    public Map<String, String> f26560b;

    /* renamed from: c */
    public Charset f26561c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum METHOD {
        POST,
        GET
    }

    public RequestInterceptor(METHOD method, Map<String, String> queryMap) {
        this(method, queryMap, null);
    }

    public RequestInterceptor(METHOD method, Map<String, String> queryMap, Charset charset) {
        this.f26559a = method;
        this.f26560b = queryMap;
        this.f26561c = charset;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        FormBody.Builder builder;
        Request request = chain.request();
        METHOD method = this.f26559a;
        Map<String, String> map = this.f26560b;
        Charset charset = this.f26561c;
        if (map != null && !map.isEmpty()) {
            if (method == METHOD.GET) {
                HttpUrl.Builder builderNewBuilder = request.url().newBuilder();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key != null) {
                        String strTrim = key.trim();
                        if (value == null) {
                            value = "";
                        }
                        if (charset != null) {
                            builderNewBuilder.addQueryParameter(strTrim, URLEncoder.encode(value, charset.toString()));
                        } else {
                            builderNewBuilder.addQueryParameter(strTrim, value);
                        }
                    }
                }
                request = request.newBuilder().url(builderNewBuilder.build()).build();
            } else {
                if (charset != null) {
                    builder = new FormBody.Builder(charset);
                } else {
                    builder = new FormBody.Builder();
                }
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    builder.add(entry2.getKey(), entry2.getValue());
                }
                FormBody formBodyBuild = builder.build();
                if (formBodyBuild != null) {
                    request = request.newBuilder().post(formBodyBuild).build();
                }
            }
        }
        return chain.proceed(request);
    }
}
