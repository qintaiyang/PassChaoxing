package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3209b;
import com.iflytek.cloud.RequestListener;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.WakeuperListener;
import com.iflytek.cloud.WakeuperResult;
import com.iflytek.cloud.msc.ivw.z743z;
import com.iflytek.cloud.msc.ivw.z895z;
import com.iflytek.cloud.msc.ivw.z986z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.FileDownloadListener;
import com.iflytek.cloud.util.ResourceUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import j90.C6091a;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p284n2.C6273f;
import z102z.C7871d;
import z102z.C7872e;
import z102z.C7873f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7769b extends z963z {

    /* renamed from: q */
    public static String f23905q = "respath";

    /* renamed from: g */
    public boolean f23906g;

    /* renamed from: h */
    public String f23907h;

    /* renamed from: i */
    public String f23908i;

    /* renamed from: j */
    public String f23909j;

    /* renamed from: k */
    public String f23910k;

    /* renamed from: l */
    public String f23911l;

    /* renamed from: m */
    public String f23912m;

    /* renamed from: n */
    public boolean f23913n;

    /* renamed from: o */
    public z743z f23914o;

    /* renamed from: p */
    public C7873f f23915p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$a */
    public final class a implements WakeuperListener {

        /* renamed from: a */
        public WakeuperListener f23916a;

        /* renamed from: b */
        public Handler f23917b = new HandlerC8033a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.b$a$a, reason: collision with other inner class name */
        public class HandlerC8033a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8033a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Message message2;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23916a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 2) {
                        if (i9 != 4) {
                            if (i9 != 5) {
                                if (i9 == 6 && (message2 = (Message) message.obj) != null) {
                                    a.this.f23916a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f23916a.onVolumeChanged(message.arg1);
                            }
                        } else {
                            a.this.f23916a.onResult((WakeuperResult) message.obj);
                        }
                    } else if (!(a.this.f23916a instanceof a)) {
                        a.this.f23916a.onBeginOfSpeech();
                    }
                } else {
                    a.this.f23916a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(WakeuperListener wakeuperListener) {
            this.f23916a = null;
            this.f23916a = wakeuperListener;
        }

        /* renamed from: b */
        public void m25525b() {
            C7872e.m25988c(((z963z) C7769b.this).a, Boolean.valueOf(C7769b.this.f23906g), null);
        }

        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f23917b.sendMessage(this.f23917b.obtainMessage(2, 0, 0, null));
        }

        public void onError(SpeechError speechError) {
            DebugLog.LogE("error:" + speechError.getErrorCode());
            if (!C7769b.this.m25515q()) {
                C7769b.this.m25509j(true);
                return;
            }
            m25525b();
            this.f23917b.sendMessage(this.f23917b.obtainMessage(0, speechError));
        }

        public void onResult(WakeuperResult wakeuperResult) {
            if (!((com.iflytek.cloud.msc.module.z743z) C7769b.this).mSessionParams.m20756j("keep_alive", true)) {
                m25525b();
            }
            this.f23917b.sendMessage(this.f23917b.obtainMessage(4, 1, 0, wakeuperResult));
        }

        public void onVolumeChanged(int i9) {
            DebugLog.LogD("onVolumeChanged");
            this.f23917b.sendMessage(this.f23917b.obtainMessage(5, i9, 0, null));
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i9;
            messageObtain.arg1 = i10;
            messageObtain.arg2 = i11;
            messageObtain.obj = bundle;
            this.f23917b.sendMessage(this.f23917b.obtainMessage(6, 0, 0, messageObtain));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$b */
    public final class b implements FileDownloadListener {

        /* renamed from: a */
        public FileDownloadListener f23920a;

        /* renamed from: f */
        public boolean f23925f;

        /* renamed from: b */
        public final int f23921b = 0;

        /* renamed from: c */
        public final int f23922c = 1;

        /* renamed from: d */
        public final int f23923d = 2;

        /* renamed from: e */
        public final int f23924e = 3;

        /* renamed from: g */
        public Handler f23926g = new a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.b$b$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.f23920a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 == 3) {
                                b.this.f23920a.onCompleted((String) null, (SpeechError) message.obj);
                            }
                        } else {
                            b.this.f23920a.onCompleted((String) message.obj, (SpeechError) null);
                        }
                    } else {
                        b.this.f23920a.onProgress(message.arg1);
                    }
                } else {
                    b.this.f23920a.onStart();
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(boolean z9, FileDownloadListener fileDownloadListener) {
            this.f23920a = null;
            this.f23925f = false;
            this.f23925f = z9;
            this.f23920a = fileDownloadListener;
        }

        public void onCompleted(String str, SpeechError speechError) {
            C6091a.m20441a("DownloadonFinish", null);
            if (speechError != null) {
                DebugLog.LogD("onCompleted:errorcode:" + speechError.getErrorCode());
                this.f23926g.sendMessage(this.f23926g.obtainMessage(3, speechError));
                return;
            }
            DebugLog.LogD("onCompleted:filePath:" + str);
            if (!this.f23925f) {
                if (!TextUtils.isEmpty(str)) {
                    C7769b.this.f23915p.m25997i("ivw_config_path", str);
                    C7769b.this.f23915p.m25997i("cfg_threshold", C7769b.this.f23915p.m25993c("cfg_threstemp", null));
                }
                C7769b.this.m25509j(false);
            }
            this.f23926g.sendMessage(this.f23926g.obtainMessage(2, str));
        }

        public void onProgress(int i9) {
            this.f23926g.sendMessage(this.f23926g.obtainMessage(1, i9, 0, null));
        }

        public void onStart() {
            C6091a.m20441a("DownloadonStart", null);
            DebugLog.LogD("onStart");
            this.f23926g.sendMessage(this.f23926g.obtainMessage(0, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$c */
    public class c implements RequestListener {

        /* renamed from: a */
        public RequestListener f23929a;

        /* renamed from: e */
        public boolean f23933e;

        /* renamed from: b */
        public final int f23930b = 0;

        /* renamed from: c */
        public final int f23931c = 1;

        /* renamed from: d */
        public final int f23932d = 2;

        /* renamed from: f */
        public Handler f23934f = new a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.b$c$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (c.this.f23929a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            c.this.f23929a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        c.this.f23929a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    c.this.f23929a.onEvent(message.arg1, (Bundle) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(boolean z9, RequestListener requestListener) {
            this.f23929a = null;
            this.f23933e = false;
            this.f23933e = z9;
            this.f23929a = requestListener;
        }

        public void onBufferReceived(byte[] bArr) throws JSONException {
            DebugLog.LogD("onCompleted");
            try {
                if (!this.f23933e && C7769b.this.m25523u()) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    String string = jSONObject.getString("dlurl");
                    String string2 = jSONObject.getString("md5");
                    String strSubstring = string.substring(string.lastIndexOf(File.separator) + 1, string.lastIndexOf(C3209b.f5673h));
                    DebugLog.LogD("resName:" + strSubstring);
                    String resFilePath = FileUtil.getResFilePath(((z963z) C7769b.this).a, strSubstring);
                    DebugLog.LogD("auto download path:" + resFilePath);
                    C7769b.this.m25519g(string, resFilePath, string2, this.f23933e, null);
                    C7769b.this.f23915p.m25997i("cfg_threstemp", jSONObject.getString("thresholder"));
                }
            } catch (Exception unused) {
                onCompleted(new SpeechError(20014));
            }
            this.f23934f.sendMessage(this.f23934f.obtainMessage(1, bArr));
        }

        public void onCompleted(SpeechError speechError) {
            C6091a.m20441a("RequestResult", null);
            this.f23934f.sendMessage(this.f23934f.obtainMessage(2, speechError));
        }

        public void onEvent(int i9, Bundle bundle) {
            C6091a.m20441a("RequestResult", null);
            this.f23934f.sendMessage(this.f23934f.obtainMessage(0, i9, 0, bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public synchronized boolean m25515q() {
        return this.f23913n;
    }

    /* renamed from: l */
    public final synchronized void m25521l(boolean z9) {
        this.f23913n = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m25509j(boolean z9) {
        DebugLog.LogD("restart wake ,isError:" + z9);
        synchronized (((z963z) this).b) {
            try {
                if (z9) {
                    this.f23911l = null;
                    m25518f(((z963z) this).c.a());
                } else if (((z963z) this).c.isRunning()) {
                    this.f23911l = ResourceUtil.generateResourcePath(((z963z) this).a, ResourceUtil.RESOURCE_TYPE.path, this.f23915p.m25993c("ivw_config_path", null));
                    this.f23912m = this.f23915p.m25993c("cfg_threshold", null);
                    m25518f(((z963z) this).c.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void cancel(boolean z9) {
        synchronized (((z963z) this).b) {
            try {
                z743z z743zVar = this.f23914o;
                if (z743zVar != null) {
                    z743zVar.a();
                    this.f23914o = null;
                }
                C7872e.m25988c(((z963z) this).a, Boolean.valueOf(this.f23906g), null);
                super.cancel(z9);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean destroy() {
        boolean zDestroy;
        synchronized (((z963z) this).b) {
            try {
                z743z z743zVar = this.f23914o;
                if (z743zVar != null) {
                    z743zVar.a();
                    this.f23914o = null;
                }
                zDestroy = super.destroy();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zDestroy;
    }

    /* renamed from: f */
    public final int m25518f(WakeuperListener wakeuperListener) {
        int errorCode;
        String str;
        synchronized (((z963z) this).b) {
            try {
                try {
                    errorCode = 0;
                    if (m25523u() && m25522t()) {
                        DebugLog.LogD("ivw use resource from server");
                        if (TextUtils.isEmpty(this.f23908i)) {
                            str = this.f23911l;
                        } else {
                            str = this.f23908i + C6273f.f19308b + this.f23911l;
                        }
                        ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20758n("ivw_res_path", str);
                        ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20758n("ivw_threshold", null);
                        m25521l(false);
                    } else {
                        ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20758n("ivw_res_path", this.f23907h);
                        ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20758n("ivw_threshold", this.f23910k);
                        m25521l(true);
                    }
                    this.f23906g = ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20756j("request_audio_focus", false);
                    if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                        ((z963z) this).c.cancel(false);
                    }
                    if (((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20747a("ivw_channel_num", 0) == 0) {
                        ((z963z) this).c = new z986z(((z963z) this).a, ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams, a("wakeuper"));
                    } else {
                        ((z963z) this).c = new z895z(((z963z) this).a, ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams, a("wakeuper"));
                    }
                    C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23906g), null);
                    ((z963z) this).c.a(new a(wakeuperListener));
                } catch (SpeechError e10) {
                    errorCode = e10.getErrorCode();
                    DebugLog.LogE(e10);
                } catch (Throwable th) {
                    DebugLog.LogE(th);
                    errorCode = 20999;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return errorCode;
    }

    /* renamed from: g */
    public int m25519g(String str, String str2, String str3, boolean z9, FileDownloadListener fileDownloadListener) {
        synchronized (((z963z) this).b) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    C6091a.m20441a("CreateDownload", null);
                    z743z z743zVar = this.f23914o;
                    if (z743zVar != null) {
                        z743zVar.a();
                        this.f23914o = null;
                    }
                    z743z z743zVar2 = new z743z(((z963z) this).a);
                    this.f23914o = z743zVar2;
                    return z743zVar2.a(str, str2, str3, new b(z9, fileDownloadListener));
                }
                return 20012;
            } finally {
            }
        }
    }

    /* renamed from: h */
    public int m25520h(String str, boolean z9, RequestListener requestListener) {
        synchronized (((z963z) this).b) {
            try {
                if (TextUtils.isEmpty(str)) {
                    DebugLog.LogE("respath is null. please set respath before startlisten");
                    return 25107;
                }
                String strGenerateResourcePath = !z9 ? ResourceUtil.generateResourcePath(((z963z) this).a, ResourceUtil.RESOURCE_TYPE.path, this.f23915p.m25993c("ivw_config_path", null)) : null;
                z743z z743zVar = this.f23914o;
                if (z743zVar != null) {
                    z743zVar.a();
                    this.f23914o = null;
                }
                this.f23914o = new z743z(((z963z) this).a);
                JSONObject jSONObjectC = z743z.c(str, strGenerateResourcePath);
                if (jSONObjectC == null) {
                    DebugLog.LogE("ivw invalid resource");
                    return 25107;
                }
                String str2 = (String) jSONObjectC.remove(f23905q);
                if (TextUtils.isEmpty(str2) || str2.equals(str)) {
                    this.f23911l = null;
                    this.f23915p.m25994e("ivw_config_path");
                    this.f23915p.m25994e("cfg_threshold");
                } else {
                    this.f23911l = str2;
                    this.f23912m = this.f23915p.m25993c("cfg_threshold", null);
                }
                C6091a.m20441a("SendRequest", null);
                DebugLog.LogD(jSONObjectC.toString());
                return this.f23914o.a(jSONObjectC, new c(z9, requestListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isListening() {
        boolean zC;
        synchronized (((z963z) this).b) {
            zC = c();
        }
        return zC;
    }

    public int startListening(WakeuperListener wakeuperListener) {
        int iM25518f;
        synchronized (((z963z) this).b) {
            try {
                this.f23907h = ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20764u("ivw_res_path");
                this.f23910k = ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20764u("ivw_threshold");
                this.f23908i = null;
                if (!TextUtils.isEmpty(this.f23907h)) {
                    int iIndexOf = this.f23907h.indexOf(C6273f.f19308b);
                    if (iIndexOf <= 0 || this.f23907h.length() <= iIndexOf) {
                        this.f23909j = this.f23907h;
                    } else {
                        this.f23908i = this.f23907h.substring(0, iIndexOf);
                        this.f23909j = this.f23907h.substring(iIndexOf + 1);
                    }
                }
                if (m25523u()) {
                    this.f23911l = ResourceUtil.generateResourcePath(((z963z) this).a, ResourceUtil.RESOURCE_TYPE.path, this.f23915p.m25993c("ivw_config_path", null));
                    C7873f c7873f = this.f23915p;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jM25992b = c7873f.m25992b("ivw_query_last_time", 0L);
                    long jM20748b = ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20748b("ivw_query_period", 86400000L);
                    DebugLog.LogD("query ivw res period: " + jM20748b);
                    if (jCurrentTimeMillis - jM25992b >= jM20748b) {
                        String str = m25522t() ? this.f23911l : this.f23909j;
                        DebugLog.LogD("begin resource query res path: " + str);
                        m25520h(str, false, null);
                        c7873f.m25996h("ivw_query_last_time", jCurrentTimeMillis);
                    } else if (jCurrentTimeMillis == jM25992b) {
                        c7873f.m25996h("ivw_query_last_time", jCurrentTimeMillis);
                    }
                }
                iM25518f = m25518f(wakeuperListener);
            } finally {
                return iM25518f;
            }
        }
        return iM25518f;
    }

    public void stopListening() {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((z963z) this).c.a(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: t */
    public final boolean m25522t() {
        if (TextUtils.isEmpty(this.f23911l)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f23907h)) {
            return true;
        }
        return z743z.b(z743z.b(this.f23911l, ""), z743z.b(this.f23909j, ""));
    }

    /* renamed from: u */
    public final boolean m25523u() {
        int iM20747a = ((com.iflytek.cloud.msc.module.z743z) this).mSessionParams.m20747a("ivw_net_mode", 0);
        if (2 != iM20747a) {
            return 4 == iM20747a && C7871d.m25985d(((z963z) this).a);
        }
        return true;
    }

    public int writeAudio(byte[] bArr, int i9, int i10) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return 21004;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i10 + i9) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return 10109;
                    }
                    if (-1 != ((z963z) this).c.getAudioSource()) {
                        return 10106;
                    }
                    return ((z963z) this).c.a(bArr, i9, i10);
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return 10109;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C7769b(Context context) {
        super(context);
        this.f23906g = false;
        this.f23907h = null;
        this.f23908i = null;
        this.f23909j = null;
        this.f23910k = null;
        this.f23911l = null;
        this.f23912m = null;
        this.f23913n = false;
        this.f23914o = null;
        this.f23915p = null;
        this.f23915p = C7873f.m25989d(((z963z) this).a);
    }
}
