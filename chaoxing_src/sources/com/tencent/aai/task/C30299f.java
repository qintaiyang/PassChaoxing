package com.tencent.aai.task;

import android.text.TextUtils;
import android.util.Log;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import com.tencent.aai.task.config.C30295a;
import com.tencent.aai.task.config.C30296b;
import com.tencent.aai.task.net.AbstractC30301b;
import com.tencent.aai.task.net.AbstractC30302c;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.aai.task.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30299f {

    /* renamed from: l */
    public static final String f115341l = "f";

    /* renamed from: a */
    public final C30296b f115342a;

    /* renamed from: b */
    public final AbsCredentialProvider f115343b;

    /* renamed from: c */
    public final AudioRecognizeConfiguration f115344c;

    /* renamed from: d */
    public c f115345d;

    /* renamed from: e */
    public OkHttpClient f115346e;

    /* renamed from: f */
    public WebSocket f115347f;

    /* renamed from: g */
    public final C30295a f115348g;

    /* renamed from: k */
    public WebSocketListener f115352k = new b();

    /* renamed from: h */
    public final ConcurrentHashMap f115349h = new ConcurrentHashMap();

    /* renamed from: i */
    public final ExecutorService f115350i = Executors.newSingleThreadExecutor();

    /* renamed from: j */
    public final AtomicBoolean f115351j = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.f$a */
    public class a implements HostnameVerifier {
        public a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("asr.cloud.tencent.com", sSLSession);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.task.f$b */
    public class b extends NBSWebSocketListener {
        public b() {
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            super.onMessage(webSocket, str);
            AAILogger.m122611d(C30299f.f115341l, "WebSocketListener onMessage String" + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i11 = jSONObject.getInt("code");
                String string = jSONObject.getString("message");
                if (jSONObject.has("final")) {
                    if (!TextUtils.equals(jSONObject.getString("final"), "1") || C30299f.this.f115345d == null) {
                        return;
                    }
                    C30299f.this.f115345d.mo122681a(C30299f.this.m122736b());
                    C30299f.this.f115345d.mo122683b();
                    return;
                }
                if (i11 != 0) {
                    if (C30299f.this.f115345d != null) {
                        C30299f.this.f115345d.onFailure(null, null, new ServerException(i11, string), str);
                        return;
                    }
                    return;
                }
                if (jSONObject.has("voice_id")) {
                    String string2 = jSONObject.getString("voice_id");
                    if (jSONObject.has("result")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        String string3 = jSONObject2.getString("voice_text_str");
                        int i12 = jSONObject2.getInt("slice_type");
                        int i13 = jSONObject2.getInt("index");
                        AudioRecognizeResult audioRecognizeResult = new AudioRecognizeResult(string2, i13, string3, i11, string, i12, jSONObject2.getInt("start_time"), jSONObject2.getInt("end_time"), str);
                        C30299f.this.f115349h.put(i13 + "", audioRecognizeResult);
                        if (C30299f.this.f115345d != null) {
                            C30299f.this.f115345d.mo122680a(audioRecognizeResult);
                        }
                        if (C30299f.this.f115345d != null) {
                            C30299f.this.f115345d.mo122682a(i12 == 2);
                        }
                    }
                }
            } catch (Exception e11) {
                if (C30299f.this.f115345d != null) {
                    C30299f.this.f115345d.onFailure(null, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, e11.toString()), null, null);
                }
                AAILogger.m122612e(C30299f.f115341l, "result json Parse json test=" + str + "| error=" + Log.getStackTraceString(e11));
            }
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i11, String str) {
            super.onClosed(webSocket, i11, str);
            AAILogger.m122611d(C30299f.f115341l, "onClosed");
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i11, String str) {
            super.onClosing(webSocket, i11, str);
            AAILogger.m122611d(C30299f.f115341l, "onClosing");
            webSocket.cancel();
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) throws IOException {
            super.onFailure(webSocket, th2, response);
            if (!C30299f.this.f115351j.get()) {
                AAILogger.m122611d(C30299f.f115341l, "onFailure" + Log.getStackTraceString(th2));
                C30299f.this.f115351j.set(true);
                if (response != null) {
                    C30299f.this.f115345d.onFailure(null, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, response.message()), null, null);
                } else {
                    C30299f.this.f115345d.onFailure(null, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, th2.toString()), null, null);
                }
                if (response != null) {
                    response.close();
                }
            }
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            super.onOpen(webSocket, response);
            AAILogger.m122611d(C30299f.f115341l, "onOpen");
            if (C30299f.this.f115345d != null) {
                C30299f.this.f115345d.mo122679a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.f$c */
    public interface c {
        /* renamed from: a */
        void mo122679a();

        /* renamed from: a */
        void mo122680a(AudioRecognizeResult audioRecognizeResult);

        /* renamed from: a */
        void mo122681a(String str);

        /* renamed from: a */
        void mo122682a(boolean z11);

        /* renamed from: b */
        void mo122683b();

        void onFailure(AudioRecognizeRequest audioRecognizeRequest, ClientException clientException, ServerException serverException, String str);
    }

    /* renamed from: b */
    public final String m122736b() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f115349h.size(); i11++) {
            AudioRecognizeResult audioRecognizeResult = (AudioRecognizeResult) this.f115349h.get(i11 + "");
            if (audioRecognizeResult != null) {
                sb2.append(audioRecognizeResult.getText());
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public final /* synthetic */ void m122738c() {
        this.f115347f.send("{\"type\": \"end\"}");
        this.f115351j.set(true);
    }

    /* renamed from: d */
    public void m122739d() {
        AAILogger.m122611d(f115341l, "send end");
        if (this.f115347f == null || this.f115351j.get()) {
            return;
        }
        try {
            this.f115350i.submit(new Runnable() { // from class: r20.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f143126a.m122738c();
                }
            });
        } catch (Exception e11) {
            AAILogger.m122612e(f115341l, "Send message error:" + Log.getStackTraceString(e11));
        }
    }

    /* renamed from: e */
    public void m122740e() {
        AAILogger.m122611d(f115341l, "websocket close now");
        if (this.f115351j.get() || this.f115347f == null) {
            return;
        }
        this.f115351j.set(true);
        try {
            this.f115347f.close(4101, "user cancel recognize");
        } finally {
            WebSocket webSocket = this.f115347f;
            if (webSocket != null) {
                webSocket.cancel();
            }
            this.f115347f = null;
            OkHttpClient okHttpClient = this.f115346e;
            if (okHttpClient != null) {
                okHttpClient.dispatcher().executorService().shutdown();
            }
        }
    }

    public C30299f(C30296b c30296b, C30295a c30295a, AudioRecognizeConfiguration audioRecognizeConfiguration, AbsCredentialProvider absCredentialProvider) {
        this.f115342a = c30296b;
        this.f115348g = c30295a;
        this.f115343b = absCredentialProvider;
        this.f115344c = audioRecognizeConfiguration;
    }

    /* renamed from: a */
    public final /* synthetic */ void m122734a(C30292a c30292a) {
        if (Thread.interrupted()) {
            return;
        }
        ByteString byteStringM157169of = ByteString.m157169of(this.f115344c.isCompress() ? c30292a.m122616b() : c30292a.m122615a());
        this.f115347f.send(byteStringM157169of);
        AAILogger.m122611d(f115341l, "send message,size:" + byteStringM157169of.size());
    }

    /* renamed from: b */
    public void m122737b(final C30292a c30292a) {
        if (this.f115347f == null || this.f115351j.get()) {
            return;
        }
        try {
            this.f115350i.submit(new Runnable() { // from class: r20.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f143124a.m122734a(c30292a);
                }
            });
        } catch (Exception e11) {
            AAILogger.m122612e(f115341l, "Send message error:" + Log.getStackTraceString(e11));
        }
    }

    /* renamed from: a */
    public void m122735a(c cVar) {
        this.f115345d = cVar;
    }

    /* renamed from: a */
    public void m122733a(AudioRecognizeRequest audioRecognizeRequest) {
        String str = f115341l;
        AAILogger.m122611d(str, "Websocket connection initializing");
        AAILogger.m122611d(str, "Compression enabled: " + this.f115344c.isCompress());
        OkHttpClient.Builder builderHostnameVerifier = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(true).cache(null).hostnameVerifier(new a());
        long jM122684a = (long) this.f115348g.m122684a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder builderWriteTimeout = builderHostnameVerifier.connectTimeout(jM122684a, timeUnit).readTimeout(this.f115348g.m122685b(), timeUnit).writeTimeout(this.f115348g.m122685b(), timeUnit);
        this.f115346e = !C0264s.m968a(builderWriteTimeout) ? builderWriteTimeout.build() : NBSOkHttp3Instrumentation.builderInit(builderWriteTimeout);
        String strM122745a = AbstractC30301b.m122745a();
        AAILogger.m122613i(str, "voiceId = " + strM122745a);
        try {
            String strM122747a = AbstractC30302c.m122747a(AbstractC30302c.m122748a(strM122745a, audioRecognizeRequest, this.f115342a), this.f115342a, this.f115343b);
            Request.Builder builder = new Request.Builder();
            builder.url(strM122747a);
            if (this.f115342a.m122688c() != null) {
                builder.header(Constant.HEADER_TOKEN, this.f115342a.m122688c());
            }
            builder.removeHeader("User-Agent").addHeader("User-Agent", !audioRecognizeRequest.getExtraUserAgent().isEmpty() ? String.format("Android-sdk-%s-%s", "v3.1.32", audioRecognizeRequest.getExtraUserAgent()) : String.format("Android-sdk-%s", "v3.1.32"));
            Request requestBuild = builder.build();
            AAILogger.m122611d(str, "prepare send websocket connect." + strM122747a);
            OkHttpClient okHttpClient = this.f115346e;
            WebSocketListener webSocketListener = this.f115352k;
            this.f115347f = !C0264s.m968a(okHttpClient) ? okHttpClient.newWebSocket(requestBuild, webSocketListener) : NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, requestBuild, webSocketListener);
        } catch (UnsupportedEncodingException e11) {
            c cVar = this.f115345d;
            if (cVar != null) {
                cVar.onFailure(null, new ClientException(ClientExceptionType.UNKNOWN_ERROR, e11.toString()), null, null);
            }
        }
    }
}
