package com.baidu.location.p102b;

import androidx.activity.C0069s;
import com.baidu.location.p110h.C4280i;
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
public class C4166q {

    /* renamed from: c */
    private static final Lock f9323c = new ReentrantLock();

    /* renamed from: a */
    private OkHttpClient f9324a;

    /* renamed from: b */
    private String f9325b = null;

    /* renamed from: com.baidu.location.b.q$a */
    public interface a {
        /* renamed from: a */
        void mo9837a(int i9, String str);

        /* renamed from: a */
        void mo9838a(int i9, String str, byte[] bArr);
    }

    /* renamed from: com.baidu.location.b.q$b */
    public static class b {

        /* renamed from: a */
        private static final C4166q f9326a = new C4166q();
    }

    /* renamed from: a */
    public static C4166q m9831a() {
        return b.f9326a;
    }

    /* renamed from: b */
    private synchronized void m9833b() {
        try {
            if (this.f9324a == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                try {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(12000L, timeUnit).readTimeout(12000L, timeUnit).writeTimeout(12000L, timeUnit);
                    this.f9324a = !C0069s.m32a(builderWriteTimeout) ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    private RequestBody m9832a(Map<String, Object> map) {
        f9323c.lock();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        MediaType mediaType = MediaType.parse("application/json;charset=UTF-8");
        String string = sb.toString();
        f9323c.unlock();
        return RequestBody.create(mediaType, string);
    }

    /* renamed from: c */
    private Request.Builder m9834c() {
        Request.Builder builder = new Request.Builder();
        builder.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        String str = C4280i.f10147aw;
        if (str != null) {
            builder.addHeader("bd-loc-android", str);
        }
        return builder;
    }

    public C4166q() {
        m9833b();
    }

    /* renamed from: a */
    public void m9835a(String str) {
        this.f9325b = str;
    }

    /* renamed from: a */
    public void m9836a(Map<String, Object> map, String str, a aVar) {
        StringBuilder sb;
        try {
            RequestBody requestBodyM9832a = m9832a(map);
            Request.Builder builderM9834c = m9834c();
            String str2 = this.f9325b;
            if (str2 != null) {
                builderM9834c.addHeader("alwd", str2);
            }
            Response responseExecute = this.f9324a.newCall(builderM9834c.url(str).post(requestBodyM9832a).build()).execute();
            if (!responseExecute.isSuccessful()) {
                aVar.mo9837a(responseExecute.code(), responseExecute.message());
            } else if (responseExecute.body() != null) {
                aVar.mo9838a(200, responseExecute.body().string(), new byte[1]);
            } else {
                aVar.mo9837a(400, responseExecute.message());
            }
        } catch (IOException e10) {
            e = e10;
            e.printStackTrace();
            if (aVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                aVar.mo9837a(-100, sb.toString());
            }
        } catch (Exception e11) {
            e = e11;
            if (aVar != null) {
                sb = new StringBuilder();
                sb.append("e=");
                sb.append(e.getMessage());
                aVar.mo9837a(-100, sb.toString());
            }
        }
    }
}
