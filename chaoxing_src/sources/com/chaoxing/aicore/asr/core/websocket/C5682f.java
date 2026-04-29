package com.chaoxing.aicore.asr.core.websocket;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.asr.core.websocket.C5682f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aicore.asr.core.websocket.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5682f {

    /* renamed from: b */
    public WebSocket f16883b;

    /* renamed from: d */
    public c f16885d;

    /* renamed from: e */
    public d f16886e;

    /* renamed from: a */
    public final Handler f16882a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public AiWSConnectState f16884c = AiWSConnectState.m18950c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$a */
    public class a extends NBSWebSocketListener {
        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(@NonNull WebSocket webSocket, @NonNull final String text) {
            super.onMessage(webSocket, text);
            C5682f.this.f16882a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.d
                @Override // java.lang.Runnable
                public final void run() {
                    C5682f.a.m18971f(this.f16879a, text);
                }
            });
        }

        public a() {
        }

        /* renamed from: f */
        public static /* synthetic */ void m18971f(a aVar, String str) {
            if (C5682f.this.f16886e != null) {
                C5682f.this.f16886e.mo18977a(str);
            }
        }

        /* renamed from: g */
        public static /* synthetic */ void m18972g(a aVar, Response response, Throwable th2) {
            int iCode;
            if (response != null) {
                aVar.getClass();
                iCode = response.code();
            } else {
                iCode = -1;
            }
            C5682f.this.m18968j(AiWSConnectState.m18951d(iCode, th2.getMessage()));
        }

        /* renamed from: i */
        public static /* synthetic */ void m18974i(a aVar, ByteString byteString) {
            if (C5682f.this.f16886e != null) {
                C5682f.this.f16886e.mo18977a(byteString.utf8());
            }
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(@NonNull WebSocket webSocket, @NonNull final ByteString bytes) {
            super.onMessage(webSocket, bytes);
            C5682f.this.f16882a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.c
                @Override // java.lang.Runnable
                public final void run() {
                    C5682f.a.m18974i(this.f16877a, bytes);
                }
            });
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosed(@NonNull WebSocket webSocket, int code, @NonNull String reason) {
            super.onClosed(webSocket, code, reason);
            C5682f.this.f16882a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.e
                @Override // java.lang.Runnable
                public final void run() {
                    C5682f.this.m18968j(AiWSConnectState.m18948a());
                }
            });
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosing(@NonNull WebSocket webSocket, int code, @NonNull String reason) {
            super.onClosing(webSocket, code, reason);
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onFailure(@NonNull WebSocket webSocket, @NonNull final Throwable t11, @Nullable final Response response) {
            super.onFailure(webSocket, t11, response);
            C5682f.this.f16882a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.b
                @Override // java.lang.Runnable
                public final void run() {
                    C5682f.a.m18972g(this.f16874a, response, t11);
                }
            });
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onOpen(@NonNull WebSocket webSocket, @NonNull Response response) {
            super.onOpen(webSocket, response);
            C5682f.this.f16882a.post(new Runnable() { // from class: com.chaoxing.aicore.asr.core.websocket.a
                @Override // java.lang.Runnable
                public final void run() {
                    C5682f.this.m18968j(AiWSConnectState.m18952e());
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$b */
    public static class b {

        /* renamed from: a */
        public static OkHttpClient f16888a;

        static {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.DAYS;
            OkHttpClient.Builder builderHostnameVerifier = builder.readTimeout(1L, timeUnit).writeTimeout(1L, timeUnit).connectTimeout(15000L, TimeUnit.MILLISECONDS).sslSocketFactory(C5683g.m18979b(), C5683g.m18981d()).hostnameVerifier(C5683g.m18978a());
            f16888a = !C0264s.m968a(builderHostnameVerifier) ? builderHostnameVerifier.build() : NBSOkHttp3Instrumentation.builderInit(builderHostnameVerifier);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$c */
    public interface c {
        /* renamed from: b */
        void mo18976b(AiWSConnectState connectState);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.asr.core.websocket.f$d */
    public interface d {
        /* renamed from: a */
        void mo18977a(String msg);
    }

    /* renamed from: d */
    public void m18962d() {
        WebSocket webSocket = this.f16883b;
        if (webSocket != null) {
            webSocket.close(1000, "close websocket");
        }
        this.f16883b = null;
    }

    /* renamed from: g */
    public AiWSConnectState m18965g() {
        return this.f16884c;
    }

    /* renamed from: h */
    public boolean m18966h(String msg) {
        WebSocket webSocket = this.f16883b;
        if (webSocket != null) {
            return webSocket.send(msg);
        }
        return false;
    }

    /* renamed from: i */
    public boolean m18967i(byte[] msg, int size) {
        WebSocket webSocket = this.f16883b;
        if (webSocket != null) {
            return webSocket.send(ByteString.m157170of(msg, 0, size));
        }
        return false;
    }

    /* renamed from: j */
    public final void m18968j(AiWSConnectState connectState) {
        this.f16884c = connectState;
        c cVar = this.f16885d;
        if (cVar != null) {
            cVar.mo18976b(connectState);
        }
    }

    /* renamed from: k */
    public void m18969k(c onConnectListener) {
        this.f16885d = onConnectListener;
    }

    /* renamed from: l */
    public void m18970l(d onMessageListener) {
        this.f16886e = onMessageListener;
    }

    /* renamed from: e */
    public void m18963e(String url) {
        WebSocket webSocketNewWebSocket;
        m18968j(AiWSConnectState.m18949b());
        Request requestM18964f = m18964f(url);
        OkHttpClient okHttpClient = b.f16888a;
        a aVar = new a();
        if (!C0264s.m968a(okHttpClient)) {
            webSocketNewWebSocket = okHttpClient.newWebSocket(requestM18964f, aVar);
        } else {
            webSocketNewWebSocket = NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, requestM18964f, aVar);
        }
        this.f16883b = webSocketNewWebSocket;
    }

    /* renamed from: f */
    public final Request m18964f(String url) {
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
