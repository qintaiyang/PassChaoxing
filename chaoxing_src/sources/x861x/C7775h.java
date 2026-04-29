package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.GrammarListener;
import com.iflytek.cloud.LexiconListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.isr.z235z;
import com.iflytek.cloud.msc.isr.z895z;
import com.iflytek.cloud.msc.isr.z986z;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import z102z.C7872e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7775h extends z963z {

    /* renamed from: g */
    public boolean f23960g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$a */
    public final class a implements LexiconListener {

        /* renamed from: a */
        public LexiconListener f23961a;

        /* renamed from: b */
        public Handler f23962b = new HandlerC8036a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.h$a$a, reason: collision with other inner class name */
        public class HandlerC8036a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC8036a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f23961a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 == 1) {
                        a.this.f23961a.onLexiconUpdated((String) message.obj, (SpeechError) null);
                    }
                } else {
                    a.this.f23961a.onLexiconUpdated((String) null, (SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(LexiconListener lexiconListener) {
            this.f23961a = null;
            this.f23961a = lexiconListener;
        }

        public void onLexiconUpdated(String str, SpeechError speechError) {
            if (speechError != null) {
                this.f23962b.sendMessage(this.f23962b.obtainMessage(0, speechError));
            } else {
                this.f23962b.sendMessage(this.f23962b.obtainMessage(1, str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$b */
    public final class b implements GrammarListener {

        /* renamed from: a */
        public GrammarListener f23965a;

        /* renamed from: b */
        public Handler f23966b = new a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.h$b$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.f23965a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 == 1) {
                        b.this.f23965a.onBuildFinish((String) message.obj, (SpeechError) null);
                    }
                } else {
                    b.this.f23965a.onBuildFinish((String) null, (SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(GrammarListener grammarListener) {
            this.f23965a = null;
            this.f23965a = grammarListener;
        }

        public void onBuildFinish(String str, SpeechError speechError) {
            if (speechError != null) {
                this.f23966b.sendMessage(this.f23966b.obtainMessage(0, speechError));
            } else {
                this.f23966b.sendMessage(this.f23966b.obtainMessage(1, str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$c */
    public final class c implements RecognizerListener {

        /* renamed from: a */
        public RecognizerListener f23969a;

        /* renamed from: b */
        public boolean f23970b = false;

        /* renamed from: c */
        public Handler f23971c = new a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.h$c$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                boolean z9;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (c.this.f23969a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i9 = message.what;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 4) {
                                    RecognizerListener recognizerListener = c.this.f23969a;
                                    RecognizerResult recognizerResult = (RecognizerResult) message.obj;
                                    if (message.arg1 == 1) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    recognizerListener.onResult(recognizerResult, z9);
                                    if (!c.this.f23970b) {
                                        C7775h.this.m25553f("ui_frs");
                                        c.this.f23970b = true;
                                    }
                                    if (1 == message.arg1) {
                                        C7775h.this.m25553f("ui_lrs");
                                    }
                                } else if (i9 == 6) {
                                    Message message2 = (Message) message.obj;
                                    c.this.f23969a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                c.this.f23969a.onEndOfSpeech();
                            }
                        } else {
                            c.this.f23969a.onBeginOfSpeech();
                        }
                    } else {
                        c.this.f23969a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    c.this.f23969a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(RecognizerListener recognizerListener) {
            this.f23969a = null;
            this.f23969a = recognizerListener;
        }

        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f23971c.sendMessage(this.f23971c.obtainMessage(2, 0, 0, null));
        }

        public void onEndOfSpeech() {
            this.f23971c.sendMessage(this.f23971c.obtainMessage(3, 0, 0, null));
        }

        public void onError(SpeechError speechError) {
            C7775h.this.m25555h();
            this.f23971c.sendMessage(this.f23971c.obtainMessage(0, speechError));
        }

        public void onEvent(int i9, int i10, int i11, Bundle bundle) {
            Message message = new Message();
            message.what = i9;
            message.arg1 = i10;
            message.arg2 = i11;
            message.obj = bundle;
            this.f23971c.sendMessage(this.f23971c.obtainMessage(6, 0, 0, message));
        }

        public void onResult(RecognizerResult recognizerResult, boolean z9) {
            if (z9) {
                C7775h.this.m25555h();
            }
            this.f23971c.sendMessage(this.f23971c.obtainMessage(4, !z9 ? 0 : 1, 0, recognizerResult));
        }

        public void onVolumeChanged(int i9, byte[] bArr) {
            this.f23971c.sendMessage(this.f23971c.obtainMessage(1, i9, 0, bArr));
        }
    }

    public void cancel(boolean z9) {
        synchronized (((z963z) this).b) {
            m25555h();
            super.cancel(z9);
        }
    }

    /* renamed from: f */
    public void m25553f(String str) {
        synchronized (((z963z) this).b) {
            try {
                if (((z963z) this).c != null) {
                    ((z963z) this).c.getPerfLog().a(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public boolean m25554g() {
        return TextUtils.isEmpty(((z743z) this).mSessionParams.m20749c("bos_dispose")) ? "meta".equalsIgnoreCase(((z743z) this).mSessionParams.m20749c("vad_engine")) : ((z743z) this).mSessionParams.m20756j("bos_dispose", false);
    }

    /* renamed from: h */
    public void m25555h() {
        if (((z963z) this).c != null) {
            String strM20749c = ((z963z) this).c.getParam().m20749c("asr_audio_path");
            if (!TextUtils.isEmpty(strM20749c) && FileUtil.saveFile(((z963z) this).c.a(), strM20749c)) {
                FileUtil.formatPcm(((z963z) this).c.getParam().m20750d("audio_format", null), strM20749c, ((z963z) this).c.getParam().m20747a("sample_rate", ((z963z) this).c.mSampleRate));
            }
        }
        C7872e.m25988c(((z963z) this).a, Boolean.valueOf(this.f23960g), null);
    }

    public int startListening(RecognizerListener recognizerListener) {
        int errorCode;
        synchronized (((z963z) this).b) {
            try {
                try {
                    this.f23960g = ((z743z) this).mSessionParams.m20756j("request_audio_focus", true);
                    errorCode = 0;
                    if (((z963z) this).c != null && ((z963z) this).c.isRunning()) {
                        ((z963z) this).c.cancel(((z743z) this).mSessionParams.m20756j("asr_interrupt_error", false));
                    }
                    if (m25554g()) {
                        ((z963z) this).c = new z986z(((z963z) this).a, ((z743z) this).mSessionParams, a("iat"));
                    } else {
                        ((z963z) this).c = new z235z(((z963z) this).a, ((z743z) this).mSessionParams, a("iat"));
                    }
                    C7872e.m25987b(((z963z) this).a, Boolean.valueOf(this.f23960g), null);
                    ((z963z) this).c.a(new c(recognizerListener));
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
                    if (((z963z) this).c.getAudioSource() != -1) {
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

    public C7775h(Context context) {
        super(context);
        this.f23960g = false;
    }

    public int buildGrammar(String str, String str2, GrammarListener grammarListener) {
        if (TextUtils.isEmpty(str2)) {
            return IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_PACKETS;
        }
        if (TextUtils.isEmpty(str) || grammarListener == null) {
            return 20012;
        }
        new z895z().a(str, str2, new b(grammarListener), ((z743z) this).mSessionParams);
        return 0;
    }

    public boolean isListening() {
        return c();
    }

    public int updateLexicon(String str, String str2, LexiconListener lexiconListener) {
        if (TextUtils.isEmpty(str2)) {
            return IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_PACKETS;
        }
        if (TextUtils.isEmpty(str) || lexiconListener == null) {
            return 20012;
        }
        z895z z895zVar = new z895z();
        ((z743z) this).mSessionParams.m20752f("subject", "uup", false);
        String parameter = getParameter("lexicon_type");
        if (TextUtils.isEmpty(parameter)) {
            parameter = str;
        }
        ((z743z) this).mSessionParams.m20752f("data_type", parameter, false);
        z895zVar.a(str, str2, new a(lexiconListener), ((z743z) this).mSessionParams);
        return 0;
    }
}
