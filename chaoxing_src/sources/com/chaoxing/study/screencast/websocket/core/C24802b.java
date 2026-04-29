package com.chaoxing.study.screencast.websocket.core;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import de.C32517a;
import de.C32522f;
import ee.C32808c;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.study.screencast.websocket.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24802b implements InterfaceC24801a {

    /* renamed from: o */
    public static final String f94337o = "b";

    /* renamed from: p */
    public static final long f94338p = 10000;

    /* renamed from: q */
    public static final long f94339q = 10000;

    /* renamed from: r */
    public static final int f94340r = 3;

    /* renamed from: a */
    public String f94341a;

    /* renamed from: b */
    public long f94342b;

    /* renamed from: c */
    public Map<String, String> f94343c;

    /* renamed from: d */
    public int f94344d;

    /* renamed from: e */
    public long f94345e;

    /* renamed from: f */
    public WebSocket f94346f;

    /* renamed from: g */
    public OkHttpClient f94347g;

    /* renamed from: h */
    public InterfaceC24804d f94348h;

    /* renamed from: i */
    public InterfaceC24803c f94349i;

    /* renamed from: j */
    public Handler f94350j;

    /* renamed from: k */
    public boolean f94351k;

    /* renamed from: l */
    public int f94352l;

    /* renamed from: m */
    public C24805e f94353m;

    /* renamed from: n */
    public Runnable f94354n = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a */
    public class a extends NBSWebSocketListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$a, reason: collision with other inner class name */
        public class RunnableC42177a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Response val$response;

            public RunnableC42177a(Response response) {
                this.val$response = response;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TreeMap treeMap = new TreeMap();
                Response response = this.val$response;
                if (response != null && response.headers() != null) {
                    for (String str : this.val$response.headers().names()) {
                        treeMap.put(str, (String) treeMap.get(str));
                    }
                }
                C24802b.this.m101441m(C24805e.m101446c(treeMap));
                C24802b.this.f94352l = 0;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$text;

            public b(String str) {
                this.val$text = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C24802b.this.f94348h != null) {
                    C24802b.this.f94348h.mo101443a(this.val$text);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ByteString val$bytes;

            public c(ByteString byteString) {
                this.val$bytes = byteString;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C24802b.this.f94348h != null) {
                    C24802b.this.f94348h.mo101443a(this.val$bytes.utf8());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$reason;

            public d(String str) {
                this.val$reason = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C24802b.this.m101441m(C24805e.m101449f(this.val$reason));
                C24802b.this.m101441m(C24805e.m101444a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$reason;

            public e(String str) {
                this.val$reason = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C24802b.this.m101441m(C24805e.m101449f(this.val$reason));
                C24802b.this.m101441m(C24805e.m101444a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.screencast.websocket.core.b$a$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Throwable val$t;

            public f(Throwable th2) {
                this.val$t = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C24802b.this.m101441m(C24805e.m101449f(this.val$t.getMessage()));
                C24802b.this.mo101432d();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            super.onMessage(webSocket, str);
            C6335d.m22919d().mo22905d(C24802b.f94337o, "receive: " + str);
            C24802b.this.f94350j.post(new b(str));
        }

        public a() {
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i11, String str) {
            super.onClosed(webSocket, i11, str);
            C24802b.this.f94350j.post(new e(str));
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i11, String str) {
            super.onClosing(webSocket, i11, str);
            C6335d.m22919d().mo22905d(C24802b.f94337o, "onclosing:" + i11 + " " + str);
            C24802b.this.f94350j.post(new d(str));
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            super.onFailure(webSocket, th2, response);
            C24802b.this.f94350j.post(new f(th2));
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString byteString) {
            super.onMessage(webSocket, byteString);
            C24802b.this.f94350j.post(new c(byteString));
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            super.onOpen(webSocket, response);
            C24802b.this.f94350j.post(new RunnableC42177a(response));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.websocket.core.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24802b.this.connect();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    public synchronized void close() {
        try {
            this.f94351k = true;
            m101439k();
            OkHttpClient okHttpClient = this.f94347g;
            if (okHttpClient != null) {
                okHttpClient.dispatcher().cancelAll();
            }
            WebSocket webSocket = this.f94346f;
            if (webSocket != null) {
                webSocket.close(1000, "");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    public synchronized void connect() {
        try {
            this.f94351k = false;
            m101441m(C24805e.m101447d());
            Request requestM101440l = m101440l();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            long j11 = this.f94342b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderCookieJar = builder.readTimeout(j11, timeUnit).writeTimeout(this.f94342b, timeUnit).connectTimeout(this.f94342b, timeUnit).cookieJar(new C32808c(new C32517a()));
            OkHttpClient okHttpClientBuild = !C0264s.m968a(builderCookieJar) ? builderCookieJar.build() : NBSOkHttp3Instrumentation.builderInit(builderCookieJar);
            this.f94347g = okHttpClientBuild;
            a aVar = new a();
            this.f94346f = !C0264s.m968a(okHttpClientBuild) ? okHttpClientBuild.newWebSocket(requestM101440l, aVar) : NBSOkHttp3Instrumentation.newWebSocket(okHttpClientBuild, requestM101440l, aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    /* renamed from: d */
    public synchronized void mo101432d() {
        if (!this.f94351k && !this.f94353m.m101454k() && !this.f94353m.m101453j()) {
            if (this.f94352l >= this.f94344d) {
                m101441m(C24805e.m101444a());
                return;
            }
            m101439k();
            this.f94350j.postDelayed(this.f94354n, this.f94345e);
            this.f94352l++;
        }
    }

    /* renamed from: m */
    public final synchronized void m101441m(C24805e c24805e) {
        this.f94353m = c24805e;
        InterfaceC24803c interfaceC24803c = this.f94349i;
        if (interfaceC24803c != null) {
            interfaceC24803c.mo101442a(c24805e);
        }
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    /* renamed from: a */
    public boolean mo101429a(String str) {
        WebSocket webSocket = this.f94346f;
        if (webSocket == null) {
            return false;
        }
        boolean zSend = webSocket.send(str);
        if (!zSend) {
            mo101432d();
        }
        return zSend;
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    /* renamed from: b */
    public boolean mo101430b(byte[] bArr) {
        WebSocket webSocket = this.f94346f;
        if (webSocket == null) {
            return false;
        }
        boolean zSend = webSocket.send(ByteString.m157169of(bArr));
        if (!zSend) {
            mo101432d();
        }
        return zSend;
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    /* renamed from: c */
    public void mo101431c(InterfaceC24803c interfaceC24803c) {
        this.f94349i = interfaceC24803c;
    }

    @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24801a
    /* renamed from: e */
    public void mo101433e(InterfaceC24804d interfaceC24804d) {
        this.f94348h = interfaceC24804d;
    }

    /* renamed from: k */
    public final void m101439k() {
        this.f94350j.removeCallbacks(this.f94354n);
    }

    /* renamed from: l */
    public final Request m101440l() {
        if (!TextUtils.isEmpty(this.f94341a)) {
            if (this.f94341a.startsWith("https")) {
                this.f94341a = "wss" + this.f94341a.substring(5);
            }
            Uri uriBuild = Uri.parse(this.f94341a);
            String path = uriBuild.getPath();
            if (path != null && !path.endsWith(io.socket.engineio.client.transports.WebSocket.NAME)) {
                uriBuild = uriBuild.buildUpon().appendPath(io.socket.engineio.client.transports.WebSocket.NAME).build();
            }
            this.f94341a = uriBuild.toString();
        }
        Request.Builder builderUrl = new Request.Builder().url(this.f94341a);
        Map<String, String> map = this.f94343c;
        if (map != null && !map.isEmpty()) {
            for (String str : this.f94343c.keySet()) {
                String str2 = this.f94343c.get(str);
                if (str2 == null) {
                    str2 = "";
                }
                builderUrl.addHeader(str, str2);
            }
        }
        builderUrl.addHeader("User-Agent", C32522f.m132401h());
        return builderUrl.build();
    }

    public C24802b(String str, long j11, int i11, long j12, Map<String, String> map) {
        this.f94341a = str;
        this.f94342b = j11 <= 0 ? 10000L : j11;
        this.f94344d = i11 < 0 ? 3 : i11;
        this.f94345e = j12 <= 0 ? 10000L : j12;
        this.f94343c = map;
        this.f94350j = new Handler(Looper.getMainLooper());
        this.f94353m = C24805e.m101448e();
    }
}
