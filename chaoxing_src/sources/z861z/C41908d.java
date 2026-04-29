package z861z;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechEvent;
import com.iflytek.cloud.SynthesizerListener;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import m90.C37700a;
import x743x.C41324a;
import x743x.C41325b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z861z.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41908d extends z963z {

    /* renamed from: g */
    public C41324a f152124g;

    /* renamed from: h */
    public C41325b f152125h;

    /* renamed from: i */
    public SynthesizerListener f152126i;

    /* renamed from: j */
    public SynthesizerListener f152127j;

    /* renamed from: k */
    public c f152128k;

    /* renamed from: l */
    public int f152129l;

    /* renamed from: m */
    public boolean f152130m;

    /* renamed from: n */
    public boolean f152131n;

    /* renamed from: o */
    public boolean f152132o;

    /* renamed from: p */
    public String f152133p;

    /* renamed from: q */
    public SpeechError f152134q;

    /* renamed from: r */
    public InterfaceC41905a f152135r;

    /* renamed from: s */
    public C41324a.d f152136s;

    /* renamed from: t */
    public Handler f152137t;

    /* renamed from: u */
    public boolean f152138u;

    /* renamed from: v */
    public final Handler f152139v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$a */
    public class a implements C41324a.d {
        @Override // x743x.C41324a.d
        /* renamed from: a */
        public void mo167220a() {
            if (C41908d.this.f152126i != null) {
                Message.obtain(C41908d.this.f152137t, 4).sendToTarget();
            }
        }

        public a() {
        }

        @Override // x743x.C41324a.d
        /* renamed from: b */
        public void mo167222b() {
            Message.obtain(C41908d.this.f152137t, 6, null).sendToTarget();
        }

        @Override // x743x.C41324a.d
        /* renamed from: c */
        public void mo167223c() {
            if (C41908d.this.f152126i != null) {
                Message.obtain(C41908d.this.f152137t, 3).sendToTarget();
            }
        }

        @Override // x743x.C41324a.d
        public void onError(SpeechError speechError) {
            Message.obtain(C41908d.this.f152137t, 6, speechError).sendToTarget();
            if (C41908d.this.f152124g != null) {
                C41908d.this.f152124g.m167207F();
            }
            C41908d.this.cancel(false);
        }

        @Override // x743x.C41324a.d
        /* renamed from: a */
        public void mo167221a(int i11, int i12, int i13) {
            Message.obtain(C41908d.this.f152137t, 5, i11, i12, Integer.valueOf(i13)).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$b */
    public class b implements InterfaceC41905a {

        /* renamed from: a */
        public final /* synthetic */ String f152141a;

        public b(String str) {
            this.f152141a = str;
        }

        @Override // z861z.InterfaceC41905a
        /* renamed from: a */
        public void mo169439a(ArrayList<byte[]> arrayList, int i11, int i12, int i13, String str) throws SpeechError, IOException {
            if (((z963z) C41908d.this).f106039c != null && ((z963z) C41908d.this).f106039c.getParam().m154847j(SpeechConstant.TTS_DATA_NOTIFY, false) && C41908d.this.f152127j != null && arrayList != null) {
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    byte[] bArr = arrayList.get(i14);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray(SpeechEvent.KEY_EVENT_TTS_BUFFER, bArr);
                    if (C41908d.this.f152138u) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 21001;
                        messageObtain.arg1 = 0;
                        messageObtain.arg2 = 0;
                        messageObtain.obj = bundle;
                        Message.obtain(C41908d.this.f152139v, 7, 0, 0, messageObtain).sendToTarget();
                    } else {
                        C41908d.this.f152127j.onEvent(21001, 0, 0, bundle);
                    }
                }
            }
            try {
                C41908d.this.f152125h.m167226c(arrayList, i11, i12, i13);
                if (C41908d.this.f152127j != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("percent", i11);
                    bundle2.putInt("begpos", i12);
                    bundle2.putInt("endpos", i13);
                    bundle2.putString("spellinfo", str);
                    if (C41908d.this.f152138u) {
                        Message.obtain(C41908d.this.f152139v, 2, bundle2).sendToTarget();
                    } else {
                        C41908d.this.f152127j.onBufferProgress(i11, i12, i13, str);
                    }
                }
                if (i11 >= 100) {
                    if (((z963z) C41908d.this).f106039c == null || !((z963z) C41908d.this).f106039c.getParam().m154847j(SpeechConstant.TTS_DATA_NOTIFY, false)) {
                        String strM154841d = ((z963z) C41908d.this).f106039c != null ? ((z963z) C41908d.this).f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null) : null;
                        if (C41908d.this.f152125h.m167238o() == 0) {
                            throw new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
                        }
                        if (!C41908d.this.f152125h.m167230g(strM154841d)) {
                            throw new IOException();
                        }
                    } else {
                        String strM154841d2 = ((z963z) C41908d.this).f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null);
                        if (!TextUtils.isEmpty(this.f152141a) && !C41908d.this.f152125h.m167230g(strM154841d2)) {
                            throw new IOException();
                        }
                    }
                    if (C41908d.this.f152127j != null) {
                        if (C41908d.this.f152138u) {
                            Message.obtain(C41908d.this.f152139v, 6, null).sendToTarget();
                        } else {
                            C41908d.this.f152127j.onCompleted(null);
                        }
                    }
                }
            } catch (IOException e11) {
                DebugLog.LogE(e11);
                if (C41908d.this.f152127j != null) {
                    if (C41908d.this.f152138u) {
                        Message.obtain(C41908d.this.f152139v, 6, new SpeechError(20010)).sendToTarget();
                    } else {
                        try {
                            C41908d.this.f152127j.onCompleted(new SpeechError(20010));
                        } catch (Exception unused) {
                        }
                    }
                }
                if (((z963z) C41908d.this).f106039c != null) {
                    ((z963z) C41908d.this).f106039c.cancel(false);
                }
            }
        }

        @Override // z861z.InterfaceC41905a
        public void onCompleted(SpeechError speechError) {
            if (C41908d.this.f152127j == null || speechError == null) {
                return;
            }
            if (C41908d.this.f152138u) {
                Message.obtain(C41908d.this.f152139v, 6, speechError).sendToTarget();
            } else {
                C41908d.this.f152127j.onCompleted(speechError);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$c */
    public interface c {
        /* renamed from: a */
        void mo167300a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$d */
    public class d implements InterfaceC41905a {
        public d() {
        }

        @Override // z861z.InterfaceC41905a
        /* renamed from: a */
        public void mo169439a(ArrayList<byte[]> arrayList, int i11, int i12, int i13, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("percent", i11);
            bundle.putInt("begpos", i12);
            bundle.putInt("endpos", i13);
            bundle.putString("spellinfo", str);
            if (C41908d.this.f152126i != null) {
                Message.obtain(C41908d.this.f152137t, 2, bundle).sendToTarget();
            }
            try {
                C41908d.this.f152125h.m167226c(arrayList, i11, i12, i13);
                C41908d.this.m169476u();
            } catch (IOException e11) {
                DebugLog.LogE(e11);
                C41908d.this.f152134q = new SpeechError(20010);
                Message.obtain(C41908d.this.f152137t, 6, C41908d.this.f152134q).sendToTarget();
                C41908d.this.cancel(false);
            }
        }

        @Override // z861z.InterfaceC41905a
        public void onCompleted(SpeechError speechError) {
            C41908d c41908d = C41908d.this;
            c41908d.f152134q = speechError;
            if (speechError == null) {
                c41908d.f152132o = true;
                C41908d.this.f152125h.m167230g(((z963z) c41908d).f106039c != null ? ((z963z) C41908d.this).f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null) : null);
                if (C41908d.this.f152128k != null) {
                    C41908d.this.f152128k.mo167300a();
                    DebugLog.LogD("onCompleted NextSession pause");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("session_id", ((z963z) C41908d.this).f106039c.getSessionID());
            Message.obtain(C41908d.this.f152137t, 7, bundle).sendToTarget();
            if (C41908d.this.f152126i == null || speechError == null) {
                return;
            }
            Message.obtain(C41908d.this.f152137t, 6, speechError).sendToTarget();
            if (C41908d.this.f152124g != null) {
                C41908d.this.f152124g.m167207F();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z861z.d$e */
    public class e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Message message2;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e11) {
                DebugLog.LogE("SpeakSession mUiHandler error:" + e11);
            }
            if (C41908d.this.f152127j == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 2) {
                if (i11 != 6) {
                    if (i11 == 7 && (message2 = (Message) message.obj) != null) {
                        C41908d.this.f152127j.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                    }
                } else {
                    C41908d.this.f152127j.onCompleted((SpeechError) message.obj);
                }
            } else {
                Bundle bundle = (Bundle) message.obj;
                C41908d.this.f152127j.onBufferProgress(bundle.getInt("percent"), bundle.getInt("begpos"), bundle.getInt("endpos"), bundle.getString("spellinfo"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z861z.d$f */
    public class f extends Handler {

        /* renamed from: a */
        private int f152145a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f(Looper looper) {
            super(looper);
            this.f152145a = 0;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e11) {
                DebugLog.LogE("SpeakSession mUiHandler error:" + e11);
            }
            if (C41908d.this.f152126i == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            switch (message.what) {
                case 1:
                    DebugLog.LogD("tts-onSpeakBegin");
                    C41908d.this.f152126i.onSpeakBegin();
                    break;
                case 2:
                    Bundle bundle = (Bundle) message.obj;
                    int i11 = bundle.getInt("percent");
                    int i12 = bundle.getInt("begpos");
                    int i13 = bundle.getInt("endpos");
                    String string = bundle.getString("spellinfo");
                    if (C41908d.this.f152126i != null) {
                        DebugLog.LogI("tts-onBufferProgress percent: " + i11 + ", beg: " + i12 + ", endpos: " + i13 + ", spell: " + string);
                        C41908d.this.f152126i.onBufferProgress(i11, i12, i13, string);
                        break;
                    }
                    break;
                case 3:
                    DebugLog.LogD("tts-onSpeakPaused");
                    C41908d.this.f152126i.onSpeakPaused();
                    break;
                case 4:
                    DebugLog.LogD("tts-onSpeakResumed");
                    C41908d.this.f152126i.onSpeakResumed();
                    break;
                case 5:
                    int iIntValue = ((Integer) message.obj).intValue();
                    if (C41908d.this.f152126i != null) {
                        if (this.f152145a != iIntValue) {
                            DebugLog.LogD("tts-onSpeakProgress percent: " + message.arg1 + ", begpos: " + message.arg2 + ", endpos: " + iIntValue);
                            this.f152145a = iIntValue;
                        }
                        C41908d.this.f152126i.onSpeakProgress(message.arg1, message.arg2, iIntValue);
                        break;
                    }
                    break;
                case 6:
                    DebugLog.LogD("tts-onCompleted");
                    C41908d.this.f152126i.onCompleted((SpeechError) message.obj);
                    break;
                case 7:
                    C41908d.this.f152126i.onEvent(20001, 0, 0, (Bundle) message.obj);
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public synchronized int m169470g(String str, C37700a c37700a, SynthesizerListener synthesizerListener, boolean z11, String str2) {
        int errorCode;
        try {
            try {
                try {
                    DebugLog.LogD("tts start:" + System.currentTimeMillis());
                    this.f152126i = synthesizerListener;
                    this.f152133p = str;
                    setParameter(c37700a);
                    int iM154838a = c37700a.m154838a("stream_type", 3);
                    boolean zM154847j = c37700a.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                    errorCode = 0;
                    if (z11) {
                        this.f152124g = new C41324a(this.f106037a, iM154838a, zM154847j, C37700a.m154836p(this.mSessionParams.m154855u(SpeechConstant.TTS_FADING), false), C37700a.m154836p(this.mSessionParams.m154855u("tts_buf_fading"), false));
                    }
                    this.f106039c = new HandlerC41907c(this.f106037a, c37700a, m113292a("tts"));
                    this.f152125h = new C41325b(this.f106037a, this.f106039c.getSampleRate(), Math.max(1, c37700a.m154838a("tts_min_audio_len", 0) / 1000) + (str != null ? str.length() : 0), str2, c37700a.m154838a("tts_proc_scale", 100));
                    this.f152125h.m167227d(C37700a.m154836p(this.mSessionParams.m154855u("end_with_null"), true));
                    this.f152129l = c37700a.m154838a(SpeechConstant.TTS_BUFFER_TIME, 0);
                    DebugLog.LogD("minPlaySec:" + this.f152129l);
                    this.f152130m = false;
                    ((HandlerC41907c) this.f106039c).m169446a(str, this.f152135r);
                    this.f152131n = true;
                } catch (SpeechError e11) {
                    errorCode = e11.getErrorCode();
                    DebugLog.LogE(e11);
                }
            } catch (Throwable th2) {
                DebugLog.LogE(th2);
                errorCode = ErrorCode.ERROR_UNKNOWN;
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return errorCode;
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        DebugLog.LogD("SpeakSession cancel notifyError:" + z11);
        if (isSpeaking()) {
            SynthesizerListener synthesizerListener = this.f152126i;
            if (synthesizerListener != null) {
                synthesizerListener.onEvent(21002, 0, 0, null);
            }
            SynthesizerListener synthesizerListener2 = this.f152127j;
            if (synthesizerListener2 != null) {
                synthesizerListener2.onEvent(21002, 0, 0, null);
            }
            if (z11) {
                SpeechError speechError = new SpeechError(ErrorCode.ERROR_INTERRUPT);
                if (this.f152126i != null) {
                    DebugLog.LogD("tts-onCompleted-cancel");
                    Message.obtain(this.f152137t, 6, speechError).sendToTarget();
                }
                SynthesizerListener synthesizerListener3 = this.f152127j;
                if (synthesizerListener3 != null) {
                    if (this.f152138u) {
                        Message.obtain(this.f152139v, 6, speechError).sendToTarget();
                    } else {
                        synthesizerListener3.onCompleted(speechError);
                    }
                }
            }
        }
        this.f152126i = null;
        this.f152127j = null;
        super.cancel(false);
        C41324a c41324a = this.f152124g;
        if (c41324a != null) {
            c41324a.m167207F();
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z, com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        synchronized (this.f106038b) {
            cancel(false);
        }
        return true;
    }

    /* renamed from: f */
    public int m169469f(String str, String str2, C37700a c37700a, SynthesizerListener synthesizerListener) {
        try {
            this.f152138u = c37700a.m154847j("message_main_thread", true);
            this.f152127j = synthesizerListener;
            this.f106039c = new HandlerC41907c(this.f106037a, c37700a, m113292a("tts"));
            this.f152125h = new C41325b(this.f106037a, this.f106039c.getSampleRate(), Math.max(1, c37700a.m154838a("tts_min_audio_len", 0) / 1000) + (str != null ? str.length() : 0), str2, c37700a.m154838a("tts_proc_scale", 100));
            ((HandlerC41907c) this.f106039c).m169446a(str, new b(str2));
            return 0;
        } catch (SpeechError e11) {
            int errorCode = e11.getErrorCode();
            DebugLog.LogE(e11);
            return errorCode;
        } catch (Throwable th2) {
            DebugLog.LogE(th2);
            return ErrorCode.ERROR_UNKNOWN;
        }
    }

    /* renamed from: i */
    public void m169471i(SynthesizerListener synthesizerListener) {
        this.f152126i = synthesizerListener;
    }

    /* renamed from: k */
    public void m169473k(c cVar) {
        this.f152128k = cVar;
    }

    /* renamed from: p */
    public int m169474p() {
        C41324a c41324a;
        if (this.f152125h == null || (c41324a = this.f152124g) == null) {
            return 4;
        }
        return c41324a.m167212o();
    }

    public void pauseSpeaking() {
        C41324a c41324a;
        if (this.f152125h == null || (c41324a = this.f152124g) == null) {
            return;
        }
        c41324a.m167213r();
    }

    public void resumeSpeaking() {
        C41324a c41324a;
        if (this.f152125h != null && (c41324a = this.f152124g) != null) {
            c41324a.m167216w();
        } else {
            this.f152124g = new C41324a(this.f106037a);
            m169476u();
        }
    }

    /* renamed from: s */
    public void m169475s() {
        if (this.f152132o) {
            return;
        }
        m169470g(this.f152133p, this.mSessionParams, null, false, this.mSessionParams.m154840c("tts_next_audio_path"));
    }

    /* renamed from: u */
    public final void m169476u() {
        if (this.f152130m || this.f152124g == null || !this.f152125h.m167235l(this.f152129l)) {
            return;
        }
        this.f152130m = true;
        this.f152124g.m167210j(this.f152125h, this.f152136s);
        if (this.f152126i != null) {
            Message.obtain(this.f152137t, 1).sendToTarget();
        }
    }

    public C41908d(Context context) {
        super(context);
        this.f152124g = null;
        this.f152125h = null;
        this.f152126i = null;
        this.f152127j = null;
        this.f152128k = null;
        this.f152129l = 0;
        this.f152130m = false;
        this.f152131n = false;
        this.f152132o = false;
        this.f152133p = null;
        this.f152134q = null;
        this.f152135r = new d();
        this.f152136s = new a();
        this.f152137t = new f(Looper.getMainLooper());
        this.f152138u = true;
        this.f152139v = new e(Looper.getMainLooper());
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    /* renamed from: c */
    public boolean mo113294c() {
        return super.mo113294c();
    }

    public boolean isSpeaking() {
        if (mo113294c()) {
            return true;
        }
        if (m169474p() != 4 && m169474p() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public void m169472j(String str, C37700a c37700a) {
        setParameter(c37700a);
        this.f152133p = str;
    }
}
