package z861z;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.speech.utils.analysis.Analysis;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SynthesizerListener;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import m90.C6252a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import x743x.C7762a;
import x743x.C7763b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z861z.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7935d extends z963z {

    /* renamed from: g */
    public C7762a f24832g;

    /* renamed from: h */
    public C7763b f24833h;

    /* renamed from: i */
    public SynthesizerListener f24834i;

    /* renamed from: j */
    public SynthesizerListener f24835j;

    /* renamed from: k */
    public c f24836k;

    /* renamed from: l */
    public int f24837l;

    /* renamed from: m */
    public boolean f24838m;

    /* renamed from: n */
    public boolean f24839n;

    /* renamed from: o */
    public boolean f24840o;

    /* renamed from: p */
    public String f24841p;

    /* renamed from: q */
    public SpeechError f24842q;

    /* renamed from: r */
    public InterfaceC7932a f24843r;

    /* renamed from: s */
    public C7762a.d f24844s;

    /* renamed from: t */
    public Handler f24845t;

    /* renamed from: u */
    public boolean f24846u;

    /* renamed from: v */
    public final Handler f24847v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$a */
    public class a implements C7762a.d {
        @Override // x743x.C7762a.d
        /* renamed from: a */
        public void mo25458a() {
            if (C7935d.this.f24834i != null) {
                Message.obtain(C7935d.this.f24845t, 4).sendToTarget();
            }
        }

        public a() {
        }

        @Override // x743x.C7762a.d
        /* renamed from: b */
        public void mo25460b() {
            Message.obtain(C7935d.this.f24845t, 6, null).sendToTarget();
        }

        @Override // x743x.C7762a.d
        /* renamed from: c */
        public void mo25461c() {
            if (C7935d.this.f24834i != null) {
                Message.obtain(C7935d.this.f24845t, 3).sendToTarget();
            }
        }

        @Override // x743x.C7762a.d
        public void onError(SpeechError speechError) {
            Message.obtain(C7935d.this.f24845t, 6, speechError).sendToTarget();
            if (C7935d.this.f24832g != null) {
                C7935d.this.f24832g.m25445F();
            }
            C7935d.this.cancel(false);
        }

        @Override // x743x.C7762a.d
        /* renamed from: a */
        public void mo25459a(int i9, int i10, int i11) {
            Message.obtain(C7935d.this.f24845t, 5, i9, i10, Integer.valueOf(i11)).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$b */
    public class b implements InterfaceC7932a {

        /* renamed from: a */
        public final /* synthetic */ String f24849a;

        public b(String str) {
            this.f24849a = str;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
        @Override // z861z.InterfaceC7932a
        /* renamed from: a */
        public void mo26276a(ArrayList<byte[]> arrayList, int i9, int i10, int i11, String str) throws SpeechError, IOException {
            if (((z963z) C7935d.this).c != null && ((z963z) C7935d.this).c.getParam().m20756j("tts_data_notify", false) && C7935d.this.f24835j != null && arrayList != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    byte[] bArr = arrayList.get(i12);
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("buffer", bArr);
                    if (C7935d.this.f24846u) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 21001;
                        messageObtain.arg1 = 0;
                        messageObtain.arg2 = 0;
                        messageObtain.obj = bundle;
                        Message.obtain(C7935d.this.f24847v, 7, 0, 0, messageObtain).sendToTarget();
                    } else {
                        C7935d.this.f24835j.onEvent(21001, 0, 0, bundle);
                    }
                }
            }
            try {
                C7935d.this.f24833h.m25464c(arrayList, i9, i10, i11);
                if (C7935d.this.f24835j != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("percent", i9);
                    bundle2.putInt("begpos", i10);
                    bundle2.putInt("endpos", i11);
                    bundle2.putString("spellinfo", str);
                    if (C7935d.this.f24846u) {
                        Message.obtain(C7935d.this.f24847v, 2, bundle2).sendToTarget();
                    } else {
                        C7935d.this.f24835j.onBufferProgress(i9, i10, i11, str);
                    }
                }
                if (i9 >= 100) {
                    if (((z963z) C7935d.this).c == null || !((z963z) C7935d.this).c.getParam().m20756j("tts_data_notify", false)) {
                        String strM20750d = ((z963z) C7935d.this).c != null ? ((z963z) C7935d.this).c.getParam().m20750d("audio_format", null) : null;
                        if (C7935d.this.f24833h.m25476o() == 0) {
                            throw new SpeechError(10118);
                        }
                        if (!C7935d.this.f24833h.m25468g(strM20750d)) {
                            throw new IOException();
                        }
                    } else {
                        String strM20750d2 = ((z963z) C7935d.this).c.getParam().m20750d("audio_format", null);
                        if (!TextUtils.isEmpty(this.f24849a) && !C7935d.this.f24833h.m25468g(strM20750d2)) {
                            throw new IOException();
                        }
                    }
                    if (C7935d.this.f24835j != null) {
                        if (C7935d.this.f24846u) {
                            Message.obtain(C7935d.this.f24847v, 6, null).sendToTarget();
                        } else {
                            C7935d.this.f24835j.onCompleted((SpeechError) null);
                        }
                    }
                }
            } catch (IOException e10) {
                DebugLog.LogE(e10);
                if (C7935d.this.f24835j != null) {
                    if (C7935d.this.f24846u) {
                        Message.obtain(C7935d.this.f24847v, 6, new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_CACHED_PACKETS)).sendToTarget();
                    } else {
                        try {
                            C7935d.this.f24835j.onCompleted(new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_CACHED_PACKETS));
                        } catch (Exception unused) {
                        }
                    }
                }
                if (((z963z) C7935d.this).c != null) {
                    ((z963z) C7935d.this).c.cancel(false);
                }
            }
        }

        @Override // z861z.InterfaceC7932a
        public void onCompleted(SpeechError speechError) {
            if (C7935d.this.f24835j == null || speechError == null) {
                return;
            }
            if (C7935d.this.f24846u) {
                Message.obtain(C7935d.this.f24847v, 6, speechError).sendToTarget();
            } else {
                C7935d.this.f24835j.onCompleted(speechError);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$c */
    public interface c {
        /* renamed from: a */
        void mo25538a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z861z.d$d */
    public class d implements InterfaceC7932a {
        public d() {
        }

        @Override // z861z.InterfaceC7932a
        /* renamed from: a */
        public void mo26276a(ArrayList<byte[]> arrayList, int i9, int i10, int i11, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("percent", i9);
            bundle.putInt("begpos", i10);
            bundle.putInt("endpos", i11);
            bundle.putString("spellinfo", str);
            if (C7935d.this.f24834i != null) {
                Message.obtain(C7935d.this.f24845t, 2, bundle).sendToTarget();
            }
            try {
                C7935d.this.f24833h.m25464c(arrayList, i9, i10, i11);
                C7935d.this.m26314u();
            } catch (IOException e10) {
                DebugLog.LogE(e10);
                C7935d.this.f24842q = new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_CACHED_PACKETS);
                Message.obtain(C7935d.this.f24845t, 6, C7935d.this.f24842q).sendToTarget();
                C7935d.this.cancel(false);
            }
        }

        @Override // z861z.InterfaceC7932a
        public void onCompleted(SpeechError speechError) {
            C7935d c7935d = C7935d.this;
            c7935d.f24842q = speechError;
            if (speechError == null) {
                c7935d.f24840o = true;
                C7935d.this.f24833h.m25468g(((z963z) c7935d).c != null ? ((z963z) C7935d.this).c.getParam().m20750d("audio_format", null) : null);
                if (C7935d.this.f24836k != null) {
                    C7935d.this.f24836k.mo25538a();
                    DebugLog.LogD("onCompleted NextSession pause");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("session_id", ((z963z) C7935d.this).c.getSessionID());
            Message.obtain(C7935d.this.f24845t, 7, bundle).sendToTarget();
            if (C7935d.this.f24834i == null || speechError == null) {
                return;
            }
            Message.obtain(C7935d.this.f24845t, 6, speechError).sendToTarget();
            if (C7935d.this.f24832g != null) {
                C7935d.this.f24832g.m25445F();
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
            } catch (Exception e10) {
                DebugLog.LogE("SpeakSession mUiHandler error:" + e10);
            }
            if (C7935d.this.f24835j == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 != 2) {
                if (i9 != 6) {
                    if (i9 == 7 && (message2 = (Message) message.obj) != null) {
                        C7935d.this.f24835j.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                    }
                } else {
                    C7935d.this.f24835j.onCompleted((SpeechError) message.obj);
                }
            } else {
                Bundle bundle = (Bundle) message.obj;
                C7935d.this.f24835j.onBufferProgress(bundle.getInt("percent"), bundle.getInt("begpos"), bundle.getInt("endpos"), bundle.getString("spellinfo"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z861z.d$f */
    public class f extends Handler {

        /* renamed from: a */
        private int f24853a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f(Looper looper) {
            super(looper);
            this.f24853a = 0;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (Exception e10) {
                DebugLog.LogE("SpeakSession mUiHandler error:" + e10);
            }
            if (C7935d.this.f24834i == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            switch (message.what) {
                case 1:
                    DebugLog.LogD("tts-onSpeakBegin");
                    C7935d.this.f24834i.onSpeakBegin();
                    break;
                case 2:
                    Bundle bundle = (Bundle) message.obj;
                    int i9 = bundle.getInt("percent");
                    int i10 = bundle.getInt("begpos");
                    int i11 = bundle.getInt("endpos");
                    String string = bundle.getString("spellinfo");
                    if (C7935d.this.f24834i != null) {
                        DebugLog.LogI("tts-onBufferProgress percent: " + i9 + ", beg: " + i10 + ", endpos: " + i11 + ", spell: " + string);
                        C7935d.this.f24834i.onBufferProgress(i9, i10, i11, string);
                        break;
                    }
                    break;
                case 3:
                    DebugLog.LogD("tts-onSpeakPaused");
                    C7935d.this.f24834i.onSpeakPaused();
                    break;
                case 4:
                    DebugLog.LogD("tts-onSpeakResumed");
                    C7935d.this.f24834i.onSpeakResumed();
                    break;
                case 5:
                    int iIntValue = ((Integer) message.obj).intValue();
                    if (C7935d.this.f24834i != null) {
                        if (this.f24853a != iIntValue) {
                            DebugLog.LogD("tts-onSpeakProgress percent: " + message.arg1 + ", begpos: " + message.arg2 + ", endpos: " + iIntValue);
                            this.f24853a = iIntValue;
                        }
                        C7935d.this.f24834i.onSpeakProgress(message.arg1, message.arg2, iIntValue);
                        break;
                    }
                    break;
                case 6:
                    DebugLog.LogD("tts-onCompleted");
                    C7935d.this.f24834i.onCompleted((SpeechError) message.obj);
                    break;
                case 7:
                    C7935d.this.f24834i.onEvent(IjkMediaPlayer.FFP_PROP_INT64_SELECTED_VIDEO_STREAM, 0, 0, (Bundle) message.obj);
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public synchronized int m26308g(String str, C6252a c6252a, SynthesizerListener synthesizerListener, boolean z9, String str2) {
        int errorCode;
        try {
            try {
                try {
                    DebugLog.LogD("tts start:" + System.currentTimeMillis());
                    this.f24834i = synthesizerListener;
                    this.f24841p = str;
                    setParameter(c6252a);
                    int iM20747a = c6252a.m20747a("stream_type", 3);
                    boolean zM20756j = c6252a.m20756j("request_audio_focus", true);
                    errorCode = 0;
                    if (z9) {
                        this.f24832g = new C7762a(((z963z) this).a, iM20747a, zM20756j, C6252a.m20745p(((z743z) this).mSessionParams.m20764u("tts_fading"), false), C6252a.m20745p(((z743z) this).mSessionParams.m20764u("tts_buf_fading"), false));
                    }
                    ((z963z) this).c = new C7934c(((z963z) this).a, c6252a, a(Analysis.Item.TYPE_TTS));
                    this.f24833h = new C7763b(((z963z) this).a, ((z963z) this).c.getSampleRate(), Math.max(1, c6252a.m20747a("tts_min_audio_len", 0) / 1000) + (str != null ? str.length() : 0), str2, c6252a.m20747a("tts_proc_scale", 100));
                    this.f24833h.m25465d(C6252a.m20745p(((z743z) this).mSessionParams.m20764u("end_with_null"), true));
                    this.f24837l = c6252a.m20747a("tts_buffer_time", 0);
                    DebugLog.LogD("minPlaySec:" + this.f24837l);
                    this.f24838m = false;
                    ((C7934c) ((z963z) this).c).m26283a(str, this.f24843r);
                    this.f24839n = true;
                } catch (SpeechError e10) {
                    errorCode = e10.getErrorCode();
                    DebugLog.LogE(e10);
                }
            } catch (Throwable th) {
                DebugLog.LogE(th);
                errorCode = 20999;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return errorCode;
    }

    public void cancel(boolean z9) {
        DebugLog.LogD("SpeakSession cancel notifyError:" + z9);
        if (isSpeaking()) {
            SynthesizerListener synthesizerListener = this.f24834i;
            if (synthesizerListener != null) {
                synthesizerListener.onEvent(21002, 0, 0, (Bundle) null);
            }
            SynthesizerListener synthesizerListener2 = this.f24835j;
            if (synthesizerListener2 != null) {
                synthesizerListener2.onEvent(21002, 0, 0, (Bundle) null);
            }
            if (z9) {
                SpeechError speechError = new SpeechError(20017);
                if (this.f24834i != null) {
                    DebugLog.LogD("tts-onCompleted-cancel");
                    Message.obtain(this.f24845t, 6, speechError).sendToTarget();
                }
                SynthesizerListener synthesizerListener3 = this.f24835j;
                if (synthesizerListener3 != null) {
                    if (this.f24846u) {
                        Message.obtain(this.f24847v, 6, speechError).sendToTarget();
                    } else {
                        synthesizerListener3.onCompleted(speechError);
                    }
                }
            }
        }
        this.f24834i = null;
        this.f24835j = null;
        super.cancel(false);
        C7762a c7762a = this.f24832g;
        if (c7762a != null) {
            c7762a.m25445F();
        }
    }

    public boolean destroy() {
        synchronized (((z963z) this).b) {
            cancel(false);
        }
        return true;
    }

    /* renamed from: f */
    public int m26307f(String str, String str2, C6252a c6252a, SynthesizerListener synthesizerListener) {
        try {
            this.f24846u = c6252a.m20756j("message_main_thread", true);
            this.f24835j = synthesizerListener;
            ((z963z) this).c = new C7934c(((z963z) this).a, c6252a, a(Analysis.Item.TYPE_TTS));
            this.f24833h = new C7763b(((z963z) this).a, ((z963z) this).c.getSampleRate(), Math.max(1, c6252a.m20747a("tts_min_audio_len", 0) / 1000) + (str != null ? str.length() : 0), str2, c6252a.m20747a("tts_proc_scale", 100));
            ((C7934c) ((z963z) this).c).m26283a(str, new b(str2));
            return 0;
        } catch (SpeechError e10) {
            int errorCode = e10.getErrorCode();
            DebugLog.LogE(e10);
            return errorCode;
        } catch (Throwable th) {
            DebugLog.LogE(th);
            return 20999;
        }
    }

    /* renamed from: i */
    public void m26309i(SynthesizerListener synthesizerListener) {
        this.f24834i = synthesizerListener;
    }

    /* renamed from: k */
    public void m26311k(c cVar) {
        this.f24836k = cVar;
    }

    /* renamed from: p */
    public int m26312p() {
        C7762a c7762a;
        if (this.f24833h == null || (c7762a = this.f24832g) == null) {
            return 4;
        }
        return c7762a.m25450o();
    }

    public void pauseSpeaking() {
        C7762a c7762a;
        if (this.f24833h == null || (c7762a = this.f24832g) == null) {
            return;
        }
        c7762a.m25451r();
    }

    public void resumeSpeaking() {
        C7762a c7762a;
        if (this.f24833h != null && (c7762a = this.f24832g) != null) {
            c7762a.m25454w();
        } else {
            this.f24832g = new C7762a(((z963z) this).a);
            m26314u();
        }
    }

    /* renamed from: s */
    public void m26313s() {
        if (this.f24840o) {
            return;
        }
        m26308g(this.f24841p, ((z743z) this).mSessionParams, null, false, ((z743z) this).mSessionParams.m20749c("tts_next_audio_path"));
    }

    /* renamed from: u */
    public final void m26314u() {
        if (this.f24838m || this.f24832g == null || !this.f24833h.m25473l(this.f24837l)) {
            return;
        }
        this.f24838m = true;
        this.f24832g.m25448j(this.f24833h, this.f24844s);
        if (this.f24834i != null) {
            Message.obtain(this.f24845t, 1).sendToTarget();
        }
    }

    public C7935d(Context context) {
        super(context);
        this.f24832g = null;
        this.f24833h = null;
        this.f24834i = null;
        this.f24835j = null;
        this.f24836k = null;
        this.f24837l = 0;
        this.f24838m = false;
        this.f24839n = false;
        this.f24840o = false;
        this.f24841p = null;
        this.f24842q = null;
        this.f24843r = new d();
        this.f24844s = new a();
        this.f24845t = new f(Looper.getMainLooper());
        this.f24846u = true;
        this.f24847v = new e(Looper.getMainLooper());
    }

    /* renamed from: c */
    public boolean m26306c() {
        return super.c();
    }

    public boolean isSpeaking() {
        if (m26306c()) {
            return true;
        }
        if (m26312p() != 4 && m26312p() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public void m26310j(String str, C6252a c6252a) {
        setParameter(c6252a);
        this.f24841p = str;
    }
}
