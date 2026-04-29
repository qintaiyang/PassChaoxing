package com.tencent.aai.task;

import android.text.TextUtils;
import android.util.Log;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener;
import com.tencent.aai.auth.AbsCredentialProvider;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.log.AAILogger;
import com.tencent.aai.model.AudioRecognizeConfiguration;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import com.tencent.aai.task.config.C30296b;
import com.tencent.aai.task.listener.AudioRecognizeBufferListener;
import com.tencent.aai.task.listener.AudioRecognizerListener;
import com.tencent.aai.task.net.AbstractC30301b;
import com.tencent.aai.task.net.AbstractC30302c;
import com.tencent.aai.task.net.C30300a;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.aai.task.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30293b implements Runnable {

    /* renamed from: u */
    public static final String f115249u = "com.tencent.aai.task.b";

    /* renamed from: v */
    public static OkHttpClient f115250v;

    /* renamed from: a */
    public final AudioRecognizeRequest f115251a;

    /* renamed from: b */
    public final AudioRecognizeConfiguration f115252b;

    /* renamed from: c */
    public final C30297d f115253c;

    /* renamed from: d */
    public WebSocket f115254d;

    /* renamed from: e */
    public final AbsCredentialProvider f115255e;

    /* renamed from: f */
    public final C30296b f115256f;

    /* renamed from: g */
    public AudioRecognizeResultListener f115257g;

    /* renamed from: h */
    public AudioRecognizeStateListener f115258h;

    /* renamed from: i */
    public final BlockingQueue f115259i;

    /* renamed from: m */
    public Map f115263m;

    /* renamed from: n */
    public Map f115264n;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: j */
    public final AtomicBoolean f115260j = new AtomicBoolean(false);

    /* renamed from: k */
    public final AtomicBoolean f115261k = new AtomicBoolean(false);

    /* renamed from: l */
    public volatile boolean f115262l = false;

    /* renamed from: o */
    public long f115265o = 0;

    /* renamed from: p */
    public long f115266p = 0;

    /* renamed from: q */
    public boolean f115267q = true;

    /* renamed from: r */
    public volatile boolean f115268r = false;

    /* renamed from: s */
    public volatile boolean f115269s = false;

    /* renamed from: t */
    public final Object f115270t = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.task.b$a */
    public class a extends NBSWebSocketListener {

        /* renamed from: a */
        public final /* synthetic */ AudioRecognizeRequest f115271a;

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) throws InterruptedException {
            super.onMessage(webSocket, str);
            RunnableC30293b.this.f115266p = System.currentTimeMillis();
            AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onMessage String" + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                String unused = RunnableC30293b.f115249u;
                jSONObject.toString();
                int i11 = jSONObject.getInt("code");
                String string = jSONObject.getString("message");
                if (jSONObject.has("final")) {
                    String string2 = jSONObject.getString("final");
                    AAILogger.m122613i(RunnableC30293b.f115249u, "===> final key is " + string2);
                    if (TextUtils.equals(string2, "1")) {
                        if (RunnableC30293b.this.f115257g != null) {
                            RunnableC30293b.this.f115257g.onSuccess(this.f115271a, RunnableC30293b.this.m122651c());
                            RunnableC30293b.this.f115269s = true;
                        }
                        if (RunnableC30293b.this.f115268r) {
                            RunnableC30293b.this.m122657i();
                        }
                        AAILogger.m122613i(RunnableC30293b.f115249u, "===> ready to disconnect websocket.");
                        RunnableC30293b.this.m122652d();
                        AAILogger.m122613i(RunnableC30293b.f115249u, "===> finish to disconnect websocket.");
                        return;
                    }
                }
                if (i11 != 0) {
                    if (RunnableC30293b.this.f115257g != null) {
                        RunnableC30293b.this.f115257g.onFailure(this.f115271a, null, new ServerException(i11, string), str);
                        RunnableC30293b.this.f115253c.m122704f();
                        RunnableC30293b.this.f115269s = true;
                        if (RunnableC30293b.this.f115268r) {
                            RunnableC30293b.this.m122657i();
                        }
                    }
                    RunnableC30293b.this.m122652d();
                    return;
                }
                if (jSONObject.has("voice_id")) {
                    String string3 = jSONObject.getString("voice_id");
                    if (jSONObject.has("result")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        String string4 = jSONObject2.getString("voice_text_str");
                        boolean zIsEmpty = TextUtils.isEmpty(string4);
                        int i12 = jSONObject2.getInt("slice_type");
                        int i13 = jSONObject2.getInt("index");
                        AudioRecognizeResult audioRecognizeResult = new AudioRecognizeResult(string3, i13, string4, i11, string, i12, jSONObject2.getInt("start_time"), jSONObject2.getInt("end_time"), str);
                        RunnableC30293b.this.f115263m.put(i13 + "", audioRecognizeResult);
                        if (RunnableC30293b.this.f115257g != null) {
                            RunnableC30293b.this.f115257g.onSliceSuccess(this.f115271a, audioRecognizeResult, audioRecognizeResult.getSeq());
                            if (i12 == 2) {
                                if (!RunnableC30293b.this.f115267q) {
                                    zIsEmpty = true;
                                }
                                RunnableC30293b.this.f115257g.onSegmentSuccess(this.f115271a, audioRecognizeResult, audioRecognizeResult.getSeq());
                            }
                        }
                        if (!zIsEmpty) {
                            RunnableC30293b.this.f115267q = true;
                            RunnableC30293b.this.f115265o = 0L;
                            AAILogger.m122613i(RunnableC30293b.f115249u, "current_silent_time=== " + RunnableC30293b.this.f115265o);
                        } else if (RunnableC30293b.this.f115267q) {
                            RunnableC30293b.this.f115265o = System.currentTimeMillis();
                            RunnableC30293b.this.f115267q = false;
                        }
                        if (RunnableC30293b.this.f115264n.containsKey(i13 + "")) {
                            return;
                        }
                        RunnableC30293b.this.f115264n.put(i13 + "", String.valueOf(RunnableC30293b.this.f115264n.size()));
                    }
                }
            } catch (JSONException e11) {
                AAILogger.m122614w(RunnableC30293b.f115249u, "result json Parse error" + e11 + "| json test=" + str);
                e11.printStackTrace();
            }
        }

        public a(AudioRecognizeRequest audioRecognizeRequest) {
            this.f115271a = audioRecognizeRequest;
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString byteString) {
            super.onMessage(webSocket, byteString);
            AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onMessage ByteString" + byteString.utf8());
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i11, String str) {
            super.onClosed(webSocket, i11, str);
            AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onClosed" + str);
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i11, String str) {
            super.onClosing(webSocket, i11, str);
            AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onClosing" + str);
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th2, Response response) throws InterruptedException, IOException {
            super.onFailure(webSocket, th2, response);
            if (!RunnableC30293b.this.f115261k.get() && RunnableC30293b.this.f115257g != null) {
                if (response != null) {
                    AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onFailure" + response.message());
                    RunnableC30293b.this.f115257g.onFailure(this.f115271a, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, response.message()), null, null);
                } else {
                    AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onFailure throwable" + th2);
                    RunnableC30293b.this.f115257g.onFailure(this.f115271a, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, th2.toString()), null, null);
                }
                RunnableC30293b.this.f115269s = true;
                if (RunnableC30293b.this.f115268r) {
                    RunnableC30293b.this.m122657i();
                }
            }
            RunnableC30293b.this.f115253c.m122704f();
            RunnableC30293b.this.m122652d();
            if (response != null) {
                response.close();
            }
        }

        @Override // com.networkbench.agent.impl.okhttp3.websocket.NBSWebSocketListener, okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            super.onOpen(webSocket, response);
            RunnableC30293b.this.f115266p = System.currentTimeMillis();
            if (!RunnableC30293b.this.f115261k.get()) {
                RunnableC30293b.this.f115254d = webSocket;
                AAILogger.m122613i(RunnableC30293b.f115249u, "WebSocketListener onOpen" + response.message());
                return;
            }
            AAILogger.m122614w(RunnableC30293b.f115249u, "recognition is stopped before socket open");
            RunnableC30293b.this.f115254d.close(4102, "recognition is stopped before socket open");
            synchronized (RunnableC30293b.this) {
                RunnableC30293b.this.f115257g.onFailure(this.f115271a, new ClientException(ClientExceptionType.WEBSOCKET_NETWORK_FAILED, ""), null, null);
                RunnableC30293b.this.f115254d = null;
                response.close();
                RunnableC30293b.this.m122652d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.b$b */
    public class b implements AudioRecognizerListener {
        public b() {
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void audioDatas(short[] sArr, int i11) {
            RunnableC30293b.this.m122650a(sArr, i11);
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onError(ClientException clientException) throws InterruptedException {
            RunnableC30293b.this.m122646a(clientException);
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onFinish() throws InterruptedException {
            RunnableC30293b.this.m122655g();
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onStart() {
            RunnableC30293b.this.m122654f();
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onVoiceDb(float f11) {
            RunnableC30293b.this.m122644a(f11);
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizerListener
        public void onVolume(int i11) {
            RunnableC30293b.this.m122645a(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.b$c */
    public class c implements AudioRecognizeBufferListener {
        public c() {
        }

        @Override // com.tencent.aai.task.listener.AudioRecognizeBufferListener
        public boolean onSliceComplete(AudioPcmData audioPcmData) throws InterruptedException {
            C30292a c30292a = new C30292a(0, audioPcmData);
            try {
                if (!RunnableC30293b.this.f115260j.get()) {
                    RunnableC30293b.this.f115259i.put(c30292a);
                    AAILogger.m122613i("AudioRecognizeTask", "put a slice Complete Message ");
                    return true;
                }
            } catch (InterruptedException e11) {
                AAILogger.m122614w("AudioRecognizeTask", "the blocking queue is interrupted while waiting.." + Log.getStackTraceString(e11));
            }
            AAILogger.m122614w("AudioRecognizeTask", "isCancel ====" + RunnableC30293b.this.f115260j + "----audioMessage.getCompressData().length ===" + c30292a.m122616b().length);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.aai.task.b$d */
    public class d {

        /* renamed from: a */
        public String f115275a = d.class.getName();

        /* renamed from: b */
        public C30292a f115276b;

        public d(C30292a c30292a) {
            this.f115276b = c30292a;
        }

        /* renamed from: a */
        public C30300a m122660a() {
            C30300a c30300a = new C30300a();
            if (this.f115276b != null) {
                byte[] bArrM122616b = RunnableC30293b.this.f115252b.isCompress() ? this.f115276b.m122616b() : this.f115276b.m122615a();
                if (bArrM122616b != null && bArrM122616b.length > 0) {
                    c30300a.m122742a(bArrM122616b);
                }
            } else {
                AAILogger.m122613i("AudioRecognizeTask", "===> audio message is null, socketEnd: " + RunnableC30293b.this.f115261k);
            }
            c30300a.m122741a(RunnableC30293b.this.f115261k.get());
            return c30300a;
        }

        /* renamed from: b */
        public void m122661b() {
            String str;
            String str2;
            C30300a c30300aM122660a = m122660a();
            AAILogger.m122613i(this.f115275a, "wss request start---" + c30300aM122660a.m122744b());
            if (RunnableC30293b.this.f115254d != null) {
                byte[] bArrM122743a = c30300aM122660a.m122743a();
                if (c30300aM122660a.m122744b()) {
                    AAILogger.m122613i(this.f115275a, "===> websocket send end data begin.");
                    RunnableC30293b.this.f115254d.send("{\"type\": \"end\"}");
                    str = this.f115275a;
                    str2 = "===> websocket send end data end.";
                } else if (bArrM122743a != null) {
                    RunnableC30293b.this.f115254d.send(ByteString.m157169of(bArrM122743a));
                    str = this.f115275a;
                    str2 = "websocket send data ..." + bArrM122743a.length;
                } else {
                    return;
                }
            } else {
                str = this.f115275a;
                str2 = "websocket is connectiong...";
            }
            AAILogger.m122613i(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r7.f115253c.m122702d() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r7.f115253c.m122702d() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        r7.f115253c.m122704f();
        m122656h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        r7.f115265o = 0;
        r7.f115266p = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m122643a() {
        AAILogger.m122613i(f115249u, "静音检测开关=== " + this.f115253c.m122701c());
        if (!this.f115253c.m122701c()) {
            return;
        }
        if (System.currentTimeMillis() - this.f115265o > this.f115253c.m122700b() && this.f115265o > 0) {
            AudioRecognizeStateListener audioRecognizeStateListener = this.f115258h;
            if (audioRecognizeStateListener != null) {
                audioRecognizeStateListener.onSilentDetectTimeOut();
            }
        } else {
            if (System.currentTimeMillis() - this.f115266p <= this.f115253c.m122700b() || this.f115266p <= 0) {
                return;
            }
            AudioRecognizeStateListener audioRecognizeStateListener2 = this.f115258h;
            if (audioRecognizeStateListener2 != null) {
                audioRecognizeStateListener2.onSilentDetectTimeOut();
            }
        }
    }

    public RunnableC30293b(AudioRecognizeRequest audioRecognizeRequest, AudioRecognizeConfiguration audioRecognizeConfiguration, C30297d c30297d, C30296b c30296b, OkHttpClient okHttpClient, AbsCredentialProvider absCredentialProvider) {
        this.f115251a = audioRecognizeRequest;
        this.f115252b = audioRecognizeConfiguration;
        this.f115253c = c30297d;
        this.f115256f = c30296b;
        f115250v = okHttpClient;
        this.f115255e = absCredentialProvider;
        this.f115263m = new HashMap();
        this.f115264n = new HashMap();
        this.f115259i = new LinkedBlockingDeque();
    }

    /* renamed from: c */
    public final String m122651c() {
        StringBuilder sb2 = new StringBuilder();
        int size = this.f115264n.size();
        String[] strArr = new String[size];
        for (Map.Entry entry : this.f115264n.entrySet()) {
            strArr[Integer.parseInt((String) entry.getValue())] = (String) entry.getKey();
        }
        for (int i11 = 0; i11 < size; i11++) {
            sb2.append(((AudioRecognizeResult) this.f115263m.get(strArr[i11])).getText());
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public boolean m122652d() {
        AAILogger.m122611d("AudioRecognizeTask", "===> call cancel.");
        m122656h();
        this.f115253c.m122704f();
        AAILogger.m122611d("AudioRecognizeTask", "handle on cancel.");
        this.f115260j.set(true);
        AAILogger.m122613i("AudioRecognizeTask", "the audio recognize is on cancel..");
        m122653e();
        AAILogger.m122611d("AudioRecognizeTask", "the cancel is over..");
        return true;
    }

    /* renamed from: e */
    public void m122653e() {
        synchronized (this) {
            try {
                WebSocket webSocket = this.f115254d;
                if (webSocket != null) {
                    webSocket.close(4101, "user cancel recognize");
                    this.f115254d.cancel();
                    this.f115254d = null;
                    AAILogger.m122613i(f115249u, "disConnectWebsocket socket is close");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final void m122654f() {
        AAILogger.m122611d("AudioRecognizeTask", "handle start record");
        this.f115260j.set(false);
        AudioRecognizeStateListener audioRecognizeStateListener = this.f115258h;
        if (audioRecognizeStateListener != null) {
            audioRecognizeStateListener.onStartRecord(this.f115251a);
        }
    }

    /* renamed from: g */
    public final void m122655g() throws InterruptedException {
        this.f115268r = true;
        if (this.f115269s || this.f115254d == null) {
            m122657i();
        }
    }

    /* renamed from: h */
    public void m122656h() {
        this.f115261k.set(true);
    }

    /* renamed from: i */
    public final void m122657i() throws InterruptedException {
        AAILogger.m122611d("AudioRecognizeTask", "handle stop record");
        if (this.f115258h != null) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e11) {
                AAILogger.m122612e(f115249u, "realCallbackStopRecordEvent InterruptedException:" + Log.getStackTraceString(e11));
            }
            this.f115258h.onStopRecord(this.f115251a);
        }
    }

    /* renamed from: j */
    public Object m122658j() {
        synchronized (this.f115270t) {
            try {
                try {
                    this.f115253c.m122699a(new b());
                    this.f115253c.m122698a(new c());
                    this.f115253c.m122703e();
                    if (this.f115252b.isCompress()) {
                        this.f115251a.setVoice_format(10);
                    } else {
                        this.f115251a.setVoice_format(1);
                    }
                    m122649a(this.f115251a);
                } catch (ClientException e11) {
                    m122646a(e11);
                    return -1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    /* renamed from: k */
    public boolean m122659k() {
        AAILogger.m122611d("AudioRecognizeTask", "===> call stop.");
        m122656h();
        this.f115253c.m122704f();
        AAILogger.m122613i("AudioRecognizeTask", "the audio recognize task is ready to finish.");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C30292a c30292a;
        NBSRunnableInstrumentation.preRunMethod(this);
        AAILogger.m122613i("AudioRecognizeTask", "current thread id = " + Thread.currentThread().getId());
        if (((Integer) m122658j()).intValue() != 0) {
            AAILogger.m122612e("AudioRecognizeTask", "record thread start failed..");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        while (!this.f115262l) {
            try {
                if (this.f115254d != null) {
                    c30292a = (C30292a) this.f115259i.poll(40L, TimeUnit.MILLISECONDS);
                    try {
                        m122643a();
                    } catch (InterruptedException e11) {
                        e = e11;
                        AAILogger.m122614w("AudioRecognizeTask", "the blocking queue poll() is interrupted while waiting.." + Log.getStackTraceString(e));
                        if (c30292a != null) {
                            new d(c30292a).m122661b();
                        }
                        if (this.f115261k.get()) {
                        }
                        if (!this.f115261k.get()) {
                        }
                    }
                } else {
                    c30292a = null;
                }
            } catch (InterruptedException e12) {
                e = e12;
                c30292a = null;
            }
            if (c30292a != null && !this.f115260j.get()) {
                new d(c30292a).m122661b();
            }
            if (this.f115261k.get()) {
                AAILogger.m122613i("AudioRecognizeTask", "===> socketEnd is true, ready to send end msg to server");
                new d(null).m122661b();
            }
            if ((!this.f115261k.get() && this.f115259i.isEmpty()) || this.f115260j.get()) {
                this.f115262l = true;
                AAILogger.m122613i("AudioRecognizeTask", "the audio recognize task is finished..");
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    public final void m122646a(ClientException clientException) throws InterruptedException {
        AAILogger.m122612e("AudioRecognizeTask", "handle on error:" + clientException.toString());
        AudioRecognizeResultListener audioRecognizeResultListener = this.f115257g;
        if (audioRecognizeResultListener != null) {
            audioRecognizeResultListener.onFailure(this.f115251a, clientException, null, null);
            this.f115269s = true;
            if (this.f115268r) {
                m122657i();
            }
        }
        m122652d();
    }

    /* renamed from: a */
    public final void m122650a(short[] sArr, int i11) {
        AudioRecognizeStateListener audioRecognizeStateListener = this.f115258h;
        if (audioRecognizeStateListener != null) {
            audioRecognizeStateListener.onNextAudioData(sArr, i11);
        }
    }

    /* renamed from: a */
    public final void m122644a(float f11) {
        AudioRecognizeStateListener audioRecognizeStateListener = this.f115258h;
        if (audioRecognizeStateListener != null) {
            audioRecognizeStateListener.onVoiceDb(f11);
        }
    }

    /* renamed from: a */
    public final void m122645a(int i11) {
        AudioRecognizeStateListener audioRecognizeStateListener = this.f115258h;
        if (audioRecognizeStateListener != null) {
            audioRecognizeStateListener.onVoiceVolume(this.f115251a, i11);
        }
    }

    /* renamed from: a */
    public void m122648a(AudioRecognizeStateListener audioRecognizeStateListener) {
        this.f115258h = audioRecognizeStateListener;
    }

    /* renamed from: a */
    public void m122647a(AudioRecognizeResultListener audioRecognizeResultListener) {
        this.f115257g = audioRecognizeResultListener;
    }

    /* renamed from: a */
    public void m122649a(AudioRecognizeRequest audioRecognizeRequest) throws InterruptedException {
        this.f115265o = 0L;
        this.f115267q = true;
        String strM122745a = AbstractC30301b.m122745a();
        String str = f115249u;
        AAILogger.m122613i(str, "voiceId = " + strM122745a);
        try {
            String strM122747a = AbstractC30302c.m122747a(AbstractC30302c.m122748a(strM122745a, audioRecognizeRequest, this.f115256f), this.f115256f, this.f115255e);
            AAILogger.m122613i(str, strM122747a);
            Request.Builder builder = new Request.Builder();
            builder.url(strM122747a);
            if (this.f115256f.m122688c() != null) {
                builder.header(Constant.HEADER_TOKEN, this.f115256f.m122688c());
            }
            builder.removeHeader("User-Agent").addHeader("User-Agent", !audioRecognizeRequest.getExtraUserAgent().isEmpty() ? String.format("Android-sdk-%s-%s", "v3.1.32", audioRecognizeRequest.getExtraUserAgent()) : String.format("Android-sdk-%s", "v3.1.32"));
            Request requestBuild = builder.build();
            AAILogger.m122613i(str, "prepare send websocket connect." + strM122747a);
            OkHttpClient okHttpClient = f115250v;
            a aVar = new a(audioRecognizeRequest);
            this.f115254d = !C0264s.m968a(okHttpClient) ? okHttpClient.newWebSocket(requestBuild, aVar) : NBSOkHttp3Instrumentation.newWebSocket(okHttpClient, requestBuild, aVar);
        } catch (UnsupportedEncodingException e11) {
            AudioRecognizeResultListener audioRecognizeResultListener = this.f115257g;
            if (audioRecognizeResultListener != null) {
                audioRecognizeResultListener.onFailure(null, new ClientException(ClientExceptionType.UNKNOWN_ERROR, e11.toString()), null, null);
                this.f115269s = true;
                if (this.f115268r) {
                    m122657i();
                }
            }
            m122652d();
            e11.printStackTrace();
        }
    }
}
