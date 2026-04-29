package com.baidu.location.p135b;

import androidx.activity.C0264s;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

@NBSInstrumented
/* renamed from: com.baidu.location.b.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4692q {

    /* renamed from: c */
    private static final Lock f11050c = new ReentrantLock();

    /* renamed from: a */
    private OkHttpClient f11051a;

    /* renamed from: b */
    private String f11052b = null;

    /* renamed from: com.baidu.location.b.q$a */
    public interface a {
        /* renamed from: a */
        void mo13118a(int i11, String str);

        /* renamed from: a */
        void mo13119a(int i11, String str, byte[] bArr);
    }

    /* renamed from: com.baidu.location.b.q$b */
    public static class b {

        /* renamed from: a */
        private static final C4692q f11053a = new C4692q();
    }

    /* renamed from: a */
    public static C4692q m13112a() {
        return b.f11053a;
    }

    /* renamed from: b */
    private synchronized void m13114b() {
        try {
            if (this.f11051a == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                try {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit);
                    this.f11051a = !C0264s.m968a(builderWriteTimeout) ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private RequestBody m13113a(Map<String, Object> map) {
        f11050c.lock();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
            sb2.append("&");
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        String string = sb2.toString();
        f11050c.unlock();
        return RequestBody.create(mediaType, string);
    }

    /* renamed from: c */
    private Request.Builder m13115c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = C4806i.f11874aw;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    public C4692q() {
        m13114b();
    }

    /* renamed from: a */
    public void m13116a(String str) {
        this.f11052b = str;
    }

    /* renamed from: a */
    public void m13117a(Map<String, Object> map, String str, a aVar) {
        StringBuilder sb2;
        try {
            RequestBody requestBodyM13113a = m13113a(map);
            Request.Builder builderM13115c = m13115c();
            String str2 = this.f11052b;
            if (str2 != null) {
                builderM13115c.addHeader("alwd", str2);
            }
            Response responseExecute = this.f11051a.newCall(builderM13115c.url(str).post(requestBodyM13113a).build()).execute();
            if (!responseExecute.isSuccessful()) {
                aVar.mo13118a(responseExecute.code(), responseExecute.message());
            } else if (responseExecute.body() != null) {
                aVar.mo13119a(200, responseExecute.body().string(), new byte[1]);
            } else {
                aVar.mo13118a(400, responseExecute.message());
            }
        } catch (IOException e11) {
            e = e11;
            e.printStackTrace();
            if (aVar != null) {
                sb2 = new StringBuilder();
                sb2.append("e=");
                sb2.append(e.getMessage());
                aVar.mo13118a(-100, sb2.toString());
            }
        } catch (Exception e12) {
            e = e12;
            if (aVar != null) {
                sb2 = new StringBuilder();
                sb2.append("e=");
                sb2.append(e.getMessage());
                aVar.mo13118a(-100, sb2.toString());
            }
        }
    }
}
