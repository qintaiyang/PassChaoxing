package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.RequestListener;
import com.iflytek.cloud.SpeechConstant;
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
import j90.C35111a;
import java.io.File;
import org.json.JSONObject;
import z102z.C41831d;
import z102z.C41832e;
import z102z.C41833f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41331b extends z963z {

    /* renamed from: q */
    public static String f150153q = "respath";

    /* renamed from: g */
    public boolean f150154g;

    /* renamed from: h */
    public String f150155h;

    /* renamed from: i */
    public String f150156i;

    /* renamed from: j */
    public String f150157j;

    /* renamed from: k */
    public String f150158k;

    /* renamed from: l */
    public String f150159l;

    /* renamed from: m */
    public String f150160m;

    /* renamed from: n */
    public boolean f150161n;

    /* renamed from: o */
    public z743z f150162o;

    /* renamed from: p */
    public C41833f f150163p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$a */
    public final class a implements WakeuperListener {

        /* renamed from: a */
        public WakeuperListener f150164a;

        /* renamed from: b */
        public Handler f150165b = new HandlerC42325a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.b$a$a, reason: collision with other inner class name */
        public class HandlerC42325a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42325a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Message message2;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150164a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 2) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                if (i11 == 6 && (message2 = (Message) message.obj) != null) {
                                    a.this.f150164a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                a.this.f150164a.onVolumeChanged(message.arg1);
                            }
                        } else {
                            a.this.f150164a.onResult((WakeuperResult) message.obj);
                        }
                    } else if (!(a.this.f150164a instanceof a)) {
                        a.this.f150164a.onBeginOfSpeech();
                    }
                } else {
                    a.this.f150164a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(WakeuperListener wakeuperListener) {
            this.f150164a = null;
            this.f150164a = wakeuperListener;
        }

        /* renamed from: b */
        public void m167287b() {
            C41832e.m169176c(((z963z) C41331b.this).f106037a, Boolean.valueOf(C41331b.this.f150154g), null);
        }

        @Override // com.iflytek.cloud.WakeuperListener
        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f150165b.sendMessage(this.f150165b.obtainMessage(2, 0, 0, null));
        }

        @Override // com.iflytek.cloud.WakeuperListener
        public void onError(SpeechError speechError) {
            DebugLog.LogE("error:" + speechError.getErrorCode());
            if (!C41331b.this.m167277q()) {
                C41331b.this.m167271j(true);
                return;
            }
            m167287b();
            this.f150165b.sendMessage(this.f150165b.obtainMessage(0, speechError));
        }

        @Override // com.iflytek.cloud.WakeuperListener
        public void onResult(WakeuperResult wakeuperResult) {
            if (!((com.iflytek.cloud.msc.module.z743z) C41331b.this).mSessionParams.m154847j(SpeechConstant.KEEP_ALIVE, true)) {
                m167287b();
            }
            this.f150165b.sendMessage(this.f150165b.obtainMessage(4, 1, 0, wakeuperResult));
        }

        @Override // com.iflytek.cloud.WakeuperListener
        public void onVolumeChanged(int i11) {
            DebugLog.LogD("onVolumeChanged");
            this.f150165b.sendMessage(this.f150165b.obtainMessage(5, i11, 0, null));
        }

        @Override // com.iflytek.cloud.WakeuperListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i11;
            messageObtain.arg1 = i12;
            messageObtain.arg2 = i13;
            messageObtain.obj = bundle;
            this.f150165b.sendMessage(this.f150165b.obtainMessage(6, 0, 0, messageObtain));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$b */
    public final class b implements FileDownloadListener {

        /* renamed from: a */
        public FileDownloadListener f150168a;

        /* renamed from: f */
        public boolean f150173f;

        /* renamed from: b */
        public final int f150169b = 0;

        /* renamed from: c */
        public final int f150170c = 1;

        /* renamed from: d */
        public final int f150171d = 2;

        /* renamed from: e */
        public final int f150172e = 3;

        /* renamed from: g */
        public Handler f150174g = new a(Looper.getMainLooper());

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
                if (b.this.f150168a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                b.this.f150168a.onCompleted(null, (SpeechError) message.obj);
                            }
                        } else {
                            b.this.f150168a.onCompleted((String) message.obj, null);
                        }
                    } else {
                        b.this.f150168a.onProgress(message.arg1);
                    }
                } else {
                    b.this.f150168a.onStart();
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(boolean z11, FileDownloadListener fileDownloadListener) {
            this.f150168a = null;
            this.f150173f = false;
            this.f150173f = z11;
            this.f150168a = fileDownloadListener;
        }

        @Override // com.iflytek.cloud.util.FileDownloadListener
        public void onCompleted(String str, SpeechError speechError) {
            C35111a.m139290a("DownloadonFinish", null);
            if (speechError != null) {
                DebugLog.LogD("onCompleted:errorcode:" + speechError.getErrorCode());
                this.f150174g.sendMessage(this.f150174g.obtainMessage(3, speechError));
                return;
            }
            DebugLog.LogD("onCompleted:filePath:" + str);
            if (!this.f150173f) {
                if (!TextUtils.isEmpty(str)) {
                    C41331b.this.f150163p.m169185i("ivw_config_path", str);
                    C41331b.this.f150163p.m169185i("cfg_threshold", C41331b.this.f150163p.m169181c("cfg_threstemp", null));
                }
                C41331b.this.m167271j(false);
            }
            this.f150174g.sendMessage(this.f150174g.obtainMessage(2, str));
        }

        @Override // com.iflytek.cloud.util.FileDownloadListener
        public void onProgress(int i11) {
            this.f150174g.sendMessage(this.f150174g.obtainMessage(1, i11, 0, null));
        }

        @Override // com.iflytek.cloud.util.FileDownloadListener
        public void onStart() {
            C35111a.m139290a("DownloadonStart", null);
            DebugLog.LogD("onStart");
            this.f150174g.sendMessage(this.f150174g.obtainMessage(0, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.b$c */
    public class c implements RequestListener {

        /* renamed from: a */
        public RequestListener f150177a;

        /* renamed from: e */
        public boolean f150181e;

        /* renamed from: b */
        public final int f150178b = 0;

        /* renamed from: c */
        public final int f150179c = 1;

        /* renamed from: d */
        public final int f150180d = 2;

        /* renamed from: f */
        public Handler f150182f = new a(Looper.getMainLooper());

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
                if (c.this.f150177a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            c.this.f150177a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        c.this.f150177a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    c.this.f150177a.onEvent(message.arg1, (Bundle) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(boolean z11, RequestListener requestListener) {
            this.f150177a = null;
            this.f150181e = false;
            this.f150181e = z11;
            this.f150177a = requestListener;
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onBufferReceived(byte[] bArr) {
            DebugLog.LogD("onCompleted");
            try {
                if (!this.f150181e && C41331b.this.m167285u()) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    String string = jSONObject.getString("dlurl");
                    String string2 = jSONObject.getString("md5");
                    String strSubstring = string.substring(string.lastIndexOf(File.separator) + 1, string.lastIndexOf(C3734b.f7400h));
                    DebugLog.LogD("resName:" + strSubstring);
                    String resFilePath = FileUtil.getResFilePath(((z963z) C41331b.this).f106037a, strSubstring);
                    DebugLog.LogD("auto download path:" + resFilePath);
                    C41331b.this.m167281g(string, resFilePath, string2, this.f150181e, null);
                    C41331b.this.f150163p.m169185i("cfg_threstemp", jSONObject.getString("thresholder"));
                }
            } catch (Exception unused) {
                onCompleted(new SpeechError(ErrorCode.ERROR_INVALID_DATA));
            }
            this.f150182f.sendMessage(this.f150182f.obtainMessage(1, bArr));
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onCompleted(SpeechError speechError) {
            C35111a.m139290a("RequestResult", null);
            this.f150182f.sendMessage(this.f150182f.obtainMessage(2, speechError));
        }

        @Override // com.iflytek.cloud.RequestListener
        public void onEvent(int i11, Bundle bundle) {
            C35111a.m139290a("RequestResult", null);
            this.f150182f.sendMessage(this.f150182f.obtainMessage(0, i11, 0, bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public synchronized boolean m167277q() {
        return this.f150161n;
    }

    /* renamed from: l */
    public final synchronized void m167283l(boolean z11) {
        this.f150161n = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m167271j(boolean z11) {
        DebugLog.LogD("restart wake ,isError:" + z11);
        synchronized (this.f106038b) {
            try {
                if (z11) {
                    this.f150159l = null;
                    m167280f(((z986z) this.f106039c).m113277a());
                } else if (this.f106039c.isRunning()) {
                    this.f150159l = ResourceUtil.generateResourcePath(this.f106037a, ResourceUtil.RESOURCE_TYPE.path, this.f150163p.m169181c("ivw_config_path", null));
                    this.f150160m = this.f150163p.m169181c("cfg_threshold", null);
                    m167280f(((z986z) this.f106039c).m113277a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        synchronized (this.f106038b) {
            try {
                z743z z743zVar = this.f150162o;
                if (z743zVar != null) {
                    z743zVar.m113265a();
                    this.f150162o = null;
                }
                C41832e.m169176c(this.f106037a, Boolean.valueOf(this.f150154g), null);
                super.cancel(z11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z, com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        boolean zDestroy;
        synchronized (this.f106038b) {
            try {
                z743z z743zVar = this.f150162o;
                if (z743zVar != null) {
                    z743zVar.m113265a();
                    this.f150162o = null;
                }
                zDestroy = super.destroy();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zDestroy;
    }

    /* renamed from: f */
    public final int m167280f(WakeuperListener wakeuperListener) {
        int errorCode;
        String str;
        synchronized (this.f106038b) {
            try {
                try {
                    errorCode = 0;
                    if (m167285u() && m167284t()) {
                        DebugLog.LogD("ivw use resource from server");
                        if (TextUtils.isEmpty(this.f150156i)) {
                            str = this.f150159l;
                        } else {
                            str = this.f150156i + ";" + this.f150159l;
                        }
                        this.mSessionParams.m154849n("ivw_res_path", str);
                        this.mSessionParams.m154849n("ivw_threshold", null);
                        m167283l(false);
                    } else {
                        this.mSessionParams.m154849n("ivw_res_path", this.f150155h);
                        this.mSessionParams.m154849n("ivw_threshold", this.f150158k);
                        m167283l(true);
                    }
                    this.f150154g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, false);
                    if (this.f106039c != null && this.f106039c.isRunning()) {
                        ((z986z) this.f106039c).cancel(false);
                    }
                    if (this.mSessionParams.m154838a(SpeechConstant.IVW_CHANNEL_NUM, 0) == 0) {
                        this.f106039c = new z986z(this.f106037a, this.mSessionParams, m113292a("wakeuper"));
                    } else {
                        this.f106039c = new z895z(this.f106037a, this.mSessionParams, m113292a("wakeuper"));
                    }
                    C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150154g), null);
                    ((z986z) this.f106039c).m113278a(new a(wakeuperListener));
                } catch (SpeechError e11) {
                    errorCode = e11.getErrorCode();
                    DebugLog.LogE(e11);
                } catch (Throwable th2) {
                    DebugLog.LogE(th2);
                    errorCode = ErrorCode.ERROR_UNKNOWN;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return errorCode;
    }

    /* renamed from: g */
    public int m167281g(String str, String str2, String str3, boolean z11, FileDownloadListener fileDownloadListener) {
        synchronized (this.f106038b) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    C35111a.m139290a("CreateDownload", null);
                    z743z z743zVar = this.f150162o;
                    if (z743zVar != null) {
                        z743zVar.m113265a();
                        this.f150162o = null;
                    }
                    z743z z743zVar2 = new z743z(this.f106037a);
                    this.f150162o = z743zVar2;
                    return z743zVar2.m113263a(str, str2, str3, new b(z11, fileDownloadListener));
                }
                return ErrorCode.ERROR_INVALID_PARAM;
            } finally {
            }
        }
    }

    /* renamed from: h */
    public int m167282h(String str, boolean z11, RequestListener requestListener) {
        synchronized (this.f106038b) {
            try {
                if (TextUtils.isEmpty(str)) {
                    DebugLog.LogE("respath is null. please set respath before startlisten");
                    return ErrorCode.ERROR_IVW_INVALID_RESOURCE;
                }
                String strGenerateResourcePath = !z11 ? ResourceUtil.generateResourcePath(this.f106037a, ResourceUtil.RESOURCE_TYPE.path, this.f150163p.m169181c("ivw_config_path", null)) : null;
                z743z z743zVar = this.f150162o;
                if (z743zVar != null) {
                    z743zVar.m113265a();
                    this.f150162o = null;
                }
                this.f150162o = new z743z(this.f106037a);
                JSONObject jSONObjectM113262c = z743z.m113262c(str, strGenerateResourcePath);
                if (jSONObjectM113262c == null) {
                    DebugLog.LogE("ivw invalid resource");
                    return ErrorCode.ERROR_IVW_INVALID_RESOURCE;
                }
                String str2 = (String) jSONObjectM113262c.remove(f150153q);
                if (TextUtils.isEmpty(str2) || str2.equals(str)) {
                    this.f150159l = null;
                    this.f150163p.m169182e("ivw_config_path");
                    this.f150163p.m169182e("cfg_threshold");
                } else {
                    this.f150159l = str2;
                    this.f150160m = this.f150163p.m169181c("cfg_threshold", null);
                }
                C35111a.m139290a("SendRequest", null);
                DebugLog.LogD(jSONObjectM113262c.toString());
                return this.f150162o.m113264a(jSONObjectM113262c, new c(z11, requestListener));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isListening() {
        boolean zMo113294c;
        synchronized (this.f106038b) {
            zMo113294c = mo113294c();
        }
        return zMo113294c;
    }

    public int startListening(WakeuperListener wakeuperListener) {
        int iM167280f;
        synchronized (this.f106038b) {
            try {
                this.f150155h = this.mSessionParams.m154855u("ivw_res_path");
                this.f150158k = this.mSessionParams.m154855u("ivw_threshold");
                this.f150156i = null;
                if (!TextUtils.isEmpty(this.f150155h)) {
                    int iIndexOf = this.f150155h.indexOf(";");
                    if (iIndexOf <= 0 || this.f150155h.length() <= iIndexOf) {
                        this.f150157j = this.f150155h;
                    } else {
                        this.f150156i = this.f150155h.substring(0, iIndexOf);
                        this.f150157j = this.f150155h.substring(iIndexOf + 1);
                    }
                }
                if (m167285u()) {
                    this.f150159l = ResourceUtil.generateResourcePath(this.f106037a, ResourceUtil.RESOURCE_TYPE.path, this.f150163p.m169181c("ivw_config_path", null));
                    C41833f c41833f = this.f150163p;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jM169180b = c41833f.m169180b("ivw_query_last_time", 0L);
                    long jM154839b = this.mSessionParams.m154839b("ivw_query_period", 86400000L);
                    DebugLog.LogD("query ivw res period: " + jM154839b);
                    if (jCurrentTimeMillis - jM169180b >= jM154839b) {
                        String str = m167284t() ? this.f150159l : this.f150157j;
                        DebugLog.LogD("begin resource query res path: " + str);
                        m167282h(str, false, null);
                        c41833f.m169184h("ivw_query_last_time", jCurrentTimeMillis);
                    } else if (jCurrentTimeMillis == jM169180b) {
                        c41833f.m169184h("ivw_query_last_time", jCurrentTimeMillis);
                    }
                }
                iM167280f = m167280f(wakeuperListener);
            } finally {
                return iM167280f;
            }
        }
        return iM167280f;
    }

    public void stopListening() {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((z986z) this.f106039c).m113280a(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: t */
    public final boolean m167284t() {
        if (TextUtils.isEmpty(this.f150159l)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f150155h)) {
            return true;
        }
        return z743z.m113261b(z743z.m113260b(this.f150159l, ""), z743z.m113260b(this.f150157j, ""));
    }

    /* renamed from: u */
    public final boolean m167285u() {
        int iM154838a = this.mSessionParams.m154838a(SpeechConstant.IVW_NET_MODE, 0);
        if (2 != iM154838a) {
            return 4 == iM154838a && C41831d.m169173d(this.f106037a);
        }
        return true;
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c == null) {
                    DebugLog.LogD("writeAudio error, no active session.");
                    return ErrorCode.ERROR_ENGINE_CALL_FAIL;
                }
                if (bArr != null && bArr.length > 0) {
                    if (bArr.length < i12 + i11) {
                        DebugLog.LogD("writeAudio error,buffer length < length.");
                        return 10109;
                    }
                    if (-1 != ((z986z) this.f106039c).getAudioSource()) {
                        return 10106;
                    }
                    return ((z986z) this.f106039c).mo113273a(bArr, i11, i12);
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return 10109;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41331b(Context context) {
        super(context);
        this.f150154g = false;
        this.f150155h = null;
        this.f150156i = null;
        this.f150157j = null;
        this.f150158k = null;
        this.f150159l = null;
        this.f150160m = null;
        this.f150161n = false;
        this.f150162o = null;
        this.f150163p = null;
        this.f150163p = C41833f.m169177d(this.f106037a);
    }
}
