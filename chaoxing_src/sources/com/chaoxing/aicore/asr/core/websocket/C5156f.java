package com.chaoxing.aicore.asr.core.websocket;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.C0069s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.asr.core.websocket.C5156f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;
import p352t4.C7255b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aicore.asr.core.websocket.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5156f {

    /* renamed from: b */
    public WebSocket f15156b;

    /* renamed from: d */
    public c f15158d;

    /* renamed from: e */
    public d f15159e;

    /* renamed from: a */
    public final Handler f15155a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public AiWSConnectState f15157c = AiWSConnectState.m15690c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$a */
    public class a extends NBSWebSocketListener {
        public void onMessage(@NonNull WebSocket webSocket, @NonNull final String text) {
            super.onMessage(webSocket, text);
            C5156f.this.f15155a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5156f.a.m15711f(this.f15152a, text);
                }
            });
        }

        public a() {
        }

        /* renamed from: f */
        public static /* synthetic */ void m15711f(a aVar, String str) {
            if (C5156f.this.f15159e != null) {
                C5156f.this.f15159e.mo15717a(str);
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m15712g(a aVar, Response response, Throwable th) {
            int iCode;
            if (response != null) {
                aVar.getClass();
                iCode = response.code();
            } else {
                iCode = -1;
            }
            C5156f.this.m15708j(AiWSConnectState.m15691d(iCode, th.getMessage()));
        }

        /* renamed from: i */
        public static /* synthetic */ void m15714i(a aVar, ByteString byteString) {
            if (C5156f.this.f15159e != null) {
                C5156f.this.f15159e.mo15717a(byteString.utf8());
            }
        }

        public void onMessage(@NonNull WebSocket webSocket, @NonNull final ByteString bytes) {
            super.onMessage(webSocket, bytes);
            C5156f.this.f15155a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.c
                @Override // java.lang.Runnable
                public final void run() {
                    C5156f.a.m15714i(this.f15150a, bytes);
                }
            });
        }

        public void onClosed(@NonNull WebSocket webSocket, int code, @NonNull String reason) {
            super.onClosed(webSocket, code, reason);
            C5156f.this.f15155a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.e
                @Override // java.lang.Runnable
                public final void run() {
                    C5156f.this.m15708j(AiWSConnectState.m15688a());
                }
            });
        }

        public void onClosing(@NonNull WebSocket webSocket, int code, @NonNull String reason) {
            super.onClosing(webSocket, code, reason);
        }

        public void onFailure(@NonNull WebSocket webSocket, @NonNull final Throwable t9, @Nullable final Response response) {
            super.onFailure(webSocket, t9, response);
            C5156f.this.f15155a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.b
                @Override // java.lang.Runnable
                public final void run() {
                    C5156f.a.m15712g(this.f15147a, response, t9);
                }
            });
        }

        public void onOpen(@NonNull WebSocket webSocket, @NonNull Response response) {
            super.onOpen(webSocket, response);
            C5156f.this.f15155a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.a
                @Override // java.lang.Runnable
                public final void run() {
                    C5156f.this.m15708j(AiWSConnectState.m15692e());
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$b */
    public static class b {

        /* renamed from: a */
        public static OkHttpClient f15161a;

        static {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.DAYS;
            OkHttpClient.Builder builderHostnameVerifier = builder.readTimeout(1L, timeUnit).writeTimeout(1L, timeUnit).connectTimeout(C7255b.f22713a, TimeUnit.MILLISECONDS).sslSocketFactory(C5157g.m15719b(), C5157g.m15721d()).hostnameVerifier(C5157g.m15718a());
            f15161a = !C0069s.m32a(builderHostnameVerifier) ? builderHostnameVerifier.build() : NBSOkHttp3Instrumentation.builderInit(builderHostnameVerifier);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$c */
    public interface c {
        /* renamed from: b */
        void mo15716b(AiWSConnectState connectState);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$d */
    public interface d {
        /* renamed from: a */
        void mo15717a(String msg);
    }

    /* renamed from: d */
    public void m15702d() {
        WebSocket webSocket = this.f15156b;
        if (webSocket != null) {
            webSocket.close(1000, "close websocket");
        }
        this.f15156b = null;
    }

    /* renamed from: g */
    public AiWSConnectState m15705g() {
        return this.f15157c;
    }

    /* renamed from: h */
    public boolean m15706h(String msg) {
        WebSocket webSocket = this.f15156b;
        if (webSocket != null) {
            return webSocket.send(msg);
        }
        return false;
    }

    /* renamed from: i */
    public boolean m15707i(byte[] msg, int size) {
        WebSocket webSocket = this.f15156b;
        if (webSocket != null) {
            return webSocket.send(ByteString.of(msg, 0, size));
        }
        return false;
    }

    /* renamed from: j */
    public final void m15708j(AiWSConnectState connectState) {
        this.f15157c = connectState;
        c cVar = this.f15158d;
        if (cVar != null) {
            cVar.mo15716b(connectState);
        }
    }

    /* renamed from: k */
    public void m15709k(c onConnectListener) {
        this.f15158d = onConnectListener;
    }

    /* renamed from: l */
    public void m15710l(d onMessageListener) {
        this.f15159e = onMessageListener;
    }

    /* renamed from: e */
    public void m15703e(String url) {
        WebSocket webSocketNewWebSocket;
        m15708j(AiWSConnectState.m15689b());
        Request requestM15704f = m15704f(url);
        OkHttpClient okHttpClient = b.f15161a;
        a aVar = new a();
        if (!C0069s.m32a(okHttpClient)) {
            webSocketNewWebSocket = okHttpClient.newWebSocket(requestM15704f, aVar);
        } else {
            webSocketNewWebSocket = NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, requestM15704f, aVar);
        }
        this.f15156b = webSocketNewWebSocket;
    }

    /* renamed from: f */
    public final Request m15704f(String url) {
        if (!TextUtils.isEmpty(url)) {
            if (url.startsWith("http")) {
                url = "ws" + url.substring(4);
            } else if (url.startsWith("https")) {
                url = "ws" + url.substring(5);
            }
        }
        return new Request.Builder().url(url).build();
    }
}
