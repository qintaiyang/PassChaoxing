package x861x;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.GrammarListener;
import com.iflytek.cloud.LexiconListener;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.isr.z235z;
import com.iflytek.cloud.msc.isr.z895z;
import com.iflytek.cloud.msc.isr.z986z;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.FileUtil;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.AudioDetector;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C41832e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41337h extends z963z {

    /* renamed from: g */
    public boolean f150208g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$a */
    public final class a implements LexiconListener {

        /* renamed from: a */
        public LexiconListener f150209a;

        /* renamed from: b */
        public Handler f150210b = new HandlerC42328a(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: x861x.h$a$a, reason: collision with other inner class name */
        public class HandlerC42328a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42328a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.f150209a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 == 1) {
                        a.this.f150209a.onLexiconUpdated((String) message.obj, null);
                    }
                } else {
                    a.this.f150209a.onLexiconUpdated(null, (SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(LexiconListener lexiconListener) {
            this.f150209a = null;
            this.f150209a = lexiconListener;
        }

        @Override // com.iflytek.cloud.LexiconListener
        public void onLexiconUpdated(String str, SpeechError speechError) {
            if (speechError != null) {
                this.f150210b.sendMessage(this.f150210b.obtainMessage(0, speechError));
            } else {
                this.f150210b.sendMessage(this.f150210b.obtainMessage(1, str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$b */
    public final class b implements GrammarListener {

        /* renamed from: a */
        public GrammarListener f150213a;

        /* renamed from: b */
        public Handler f150214b = new a(Looper.getMainLooper());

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
                if (b.this.f150213a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 == 1) {
                        b.this.f150213a.onBuildFinish((String) message.obj, null);
                    }
                } else {
                    b.this.f150213a.onBuildFinish(null, (SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(GrammarListener grammarListener) {
            this.f150213a = null;
            this.f150213a = grammarListener;
        }

        @Override // com.iflytek.cloud.GrammarListener
        public void onBuildFinish(String str, SpeechError speechError) {
            if (speechError != null) {
                this.f150214b.sendMessage(this.f150214b.obtainMessage(0, speechError));
            } else {
                this.f150214b.sendMessage(this.f150214b.obtainMessage(1, str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: x861x.h$c */
    public final class c implements RecognizerListener {

        /* renamed from: a */
        public RecognizerListener f150217a;

        /* renamed from: b */
        public boolean f150218b = false;

        /* renamed from: c */
        public Handler f150219c = new a(Looper.getMainLooper());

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
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (c.this.f150217a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 == 4) {
                                    RecognizerListener recognizerListener = c.this.f150217a;
                                    RecognizerResult recognizerResult = (RecognizerResult) message.obj;
                                    if (message.arg1 == 1) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    recognizerListener.onResult(recognizerResult, z11);
                                    if (!c.this.f150218b) {
                                        C41337h.this.m167314f("ui_frs");
                                        c.this.f150218b = true;
                                    }
                                    if (1 == message.arg1) {
                                        C41337h.this.m167314f("ui_lrs");
                                    }
                                } else if (i11 == 6) {
                                    Message message2 = (Message) message.obj;
                                    c.this.f150217a.onEvent(message2.what, message2.arg1, message2.arg2, (Bundle) message2.obj);
                                }
                            } else {
                                c.this.f150217a.onEndOfSpeech();
                            }
                        } else {
                            c.this.f150217a.onBeginOfSpeech();
                        }
                    } else {
                        c.this.f150217a.onVolumeChanged(message.arg1, (byte[]) message.obj);
                    }
                } else {
                    c.this.f150217a.onError((SpeechError) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(RecognizerListener recognizerListener) {
            this.f150217a = null;
            this.f150217a = recognizerListener;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
            DebugLog.LogD("onBeginOfSpeech");
            this.f150219c.sendMessage(this.f150219c.obtainMessage(2, 0, 0, null));
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
            this.f150219c.sendMessage(this.f150219c.obtainMessage(3, 0, 0, null));
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            C41337h.this.m167316h();
            this.f150219c.sendMessage(this.f150219c.obtainMessage(0, speechError));
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
            Message message = new Message();
            message.what = i11;
            message.arg1 = i12;
            message.arg2 = i13;
            message.obj = bundle;
            this.f150219c.sendMessage(this.f150219c.obtainMessage(6, 0, 0, message));
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) {
            if (z11) {
                C41337h.this.m167316h();
            }
            this.f150219c.sendMessage(this.f150219c.obtainMessage(4, !z11 ? 0 : 1, 0, recognizerResult));
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bArr) {
            this.f150219c.sendMessage(this.f150219c.obtainMessage(1, i11, 0, bArr));
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z
    public void cancel(boolean z11) {
        synchronized (this.f106038b) {
            m167316h();
            super.cancel(z11);
        }
    }

    /* renamed from: f */
    public void m167314f(String str) {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((z235z) this.f106039c).getPerfLog().m113298a(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public boolean m167315g() {
        return TextUtils.isEmpty(this.mSessionParams.m154840c("bos_dispose")) ? "meta".equalsIgnoreCase(this.mSessionParams.m154840c(AudioDetector.VAD_ENGINE)) : this.mSessionParams.m154847j("bos_dispose", false);
    }

    /* renamed from: h */
    public void m167316h() {
        if (this.f106039c != null) {
            String strM154840c = this.f106039c.getParam().m154840c(SpeechConstant.ASR_AUDIO_PATH);
            if (!TextUtils.isEmpty(strM154840c) && FileUtil.saveFile(((z235z) this.f106039c).m113247a(), strM154840c)) {
                FileUtil.formatPcm(this.f106039c.getParam().m154841d(SpeechConstant.AUDIO_FORMAT, null), strM154840c, this.f106039c.getParam().m154838a("sample_rate", this.f106039c.mSampleRate));
            }
        }
        C41832e.m169176c(this.f106037a, Boolean.valueOf(this.f150208g), null);
    }

    public int startListening(RecognizerListener recognizerListener) {
        int errorCode;
        synchronized (this.f106038b) {
            try {
                try {
                    this.f150208g = this.mSessionParams.m154847j(SpeechConstant.KEY_REQUEST_FOCUS, true);
                    errorCode = 0;
                    if (this.f106039c != null && this.f106039c.isRunning()) {
                        this.f106039c.cancel(this.mSessionParams.m154847j(SpeechConstant.ASR_INTERRUPT_ERROR, false));
                    }
                    if (m167315g()) {
                        this.f106039c = new z986z(this.f106037a, this.mSessionParams, m113292a("iat"));
                    } else {
                        this.f106039c = new z235z(this.f106037a, this.mSessionParams, m113292a("iat"));
                    }
                    C41832e.m169175b(this.f106037a, Boolean.valueOf(this.f150208g), null);
                    ((z235z) this.f106039c).m113248a(new c(recognizerListener));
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

    public void stopListening() {
        synchronized (this.f106038b) {
            try {
                if (this.f106039c != null) {
                    ((z235z) this.f106039c).m113250a(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
                    if (((z235z) this.f106039c).getAudioSource() != -1) {
                        return 10106;
                    }
                    return ((z235z) this.f106039c).m113246a(bArr, i11, i12);
                }
                DebugLog.LogD("writeAudio error,buffer is null.");
                return 10109;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C41337h(Context context) {
        super(context);
        this.f150208g = false;
    }

    public int buildGrammar(String str, String str2, GrammarListener grammarListener) {
        if (TextUtils.isEmpty(str2)) {
            return 20009;
        }
        if (TextUtils.isEmpty(str) || grammarListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        new z895z().m113252a(str, str2, new b(grammarListener), this.mSessionParams);
        return 0;
    }

    public boolean isListening() {
        return mo113294c();
    }

    public int updateLexicon(String str, String str2, LexiconListener lexiconListener) {
        if (TextUtils.isEmpty(str2)) {
            return 20009;
        }
        if (TextUtils.isEmpty(str) || lexiconListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        z895z z895zVar = new z895z();
        this.mSessionParams.m154843f("subject", "uup", false);
        String parameter = getParameter(SpeechConstant.LEXICON_TYPE);
        if (TextUtils.isEmpty(parameter)) {
            parameter = str;
        }
        this.mSessionParams.m154843f("data_type", parameter, false);
        z895zVar.m113253a(str, str2, new a(lexiconListener), this.mSessionParams);
        return 0;
    }
}
