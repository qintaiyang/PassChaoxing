package com.liulishuo.okdownload.core.connection;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.C28859l;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DownloadOkHttp3Connection implements InterfaceC28831a, InterfaceC28831a.a {

    /* renamed from: b */
    @NonNull
    public final OkHttpClient f108481b;

    /* renamed from: c */
    @NonNull
    public final Request.Builder f108482c;

    /* renamed from: d */
    public Request f108483d;

    /* renamed from: e */
    public Response f108484e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.core.connection.DownloadOkHttp3Connection$a */
    public static class C28830a implements InterfaceC28831a.b {

        /* renamed from: a */
        public OkHttpClient.Builder f108485a;

        /* renamed from: b */
        public volatile OkHttpClient f108486b;

        @NonNull
        /* renamed from: a */
        public OkHttpClient.Builder m115103a() {
            if (this.f108485a == null) {
                this.f108485a = new OkHttpClient.Builder();
            }
            return this.f108485a;
        }

        /* renamed from: b */
        public C28830a m115104b(@NonNull OkHttpClient.Builder builder) {
            this.f108485a = builder;
            return this;
        }

        @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.b
        public InterfaceC28831a create(String str) throws IOException {
            if (this.f108486b == null) {
                synchronized (C28830a.class) {
                    try {
                        if (this.f108486b == null) {
                            OkHttpClient.Builder builder = this.f108485a;
                            this.f108486b = builder != null ? !C0264s.m968a(builder) ? builder.build() : NBSOkHttp3Instrumentation.builderInit(builder) : NBSOkHttp3Instrumentation.init();
                            this.f108485a = null;
                        }
                    } finally {
                    }
                }
            }
            return new DownloadOkHttp3Connection(this.f108486b, str);
        }
    }

    public DownloadOkHttp3Connection(@NonNull OkHttpClient okHttpClient, @NonNull Request.Builder builder) {
        this.f108481b = okHttpClient;
        this.f108482c = builder;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void release() throws IOException {
        this.f108483d = null;
        Response response = this.f108484e;
        if (response != null) {
            response.close();
        }
        this.f108484e = null;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: a */
    public String mo115097a() {
        Response responsePriorResponse = this.f108484e.priorResponse();
        if (responsePriorResponse != null && this.f108484e.isSuccessful() && C28859l.m115347b(responsePriorResponse.code())) {
            return this.f108484e.request().url().toString();
        }
        return null;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public void addHeader(String str, String str2) {
        this.f108482c.addHeader(str, str2);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: b */
    public Map<String, List<String>> mo115098b() {
        Response response = this.f108484e;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    /* renamed from: c */
    public String mo115099c(String str) {
        Response response = this.f108484e;
        if (response == null) {
            return null;
        }
        return response.header(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: d */
    public boolean mo115100d(@NonNull String str) throws ProtocolException {
        this.f108482c.method(str, null);
        return true;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: e */
    public Map<String, List<String>> mo115101e() {
        Request request = this.f108483d;
        return request != null ? request.headers().toMultimap() : this.f108482c.build().headers().toMultimap();
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    public InterfaceC28831a.a execute() throws IOException {
        Request requestBuild = this.f108482c.build();
        this.f108483d = requestBuild;
        this.f108484e = this.f108481b.newCall(requestBuild).execute();
        return this;
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a
    /* renamed from: f */
    public String mo115102f(String str) {
        Request request = this.f108483d;
        return request != null ? request.header(str) : this.f108482c.build().header(str);
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public InputStream getInputStream() throws IOException {
        Response response = this.f108484e;
        if (response == null) {
            throw new IOException("Please invoke execute first!");
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody.byteStream();
        }
        throw new IOException("no body found on response!");
    }

    @Override // com.liulishuo.okdownload.core.connection.InterfaceC28831a.a
    public int getResponseCode() throws IOException {
        Response response = this.f108484e;
        if (response != null) {
            return response.code();
        }
        throw new IOException("Please invoke execute first!");
    }

    public DownloadOkHttp3Connection(@NonNull OkHttpClient okHttpClient, @NonNull String str) {
        this(okHttpClient, new Request.Builder().url(str));
    }
}
