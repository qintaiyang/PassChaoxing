package com.iflytek.cloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.ResourceUtil;
import com.iflytek.speech.SpeechRecognizerAidl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41337h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SpeechRecognizer extends z743z {

    /* renamed from: e */
    private static SpeechRecognizer f105875e;

    /* renamed from: a */
    private C41337h f105876a;

    /* renamed from: b */
    private SpeechRecognizerAidl f105877b;

    /* renamed from: c */
    private InitListener f105878c;

    /* renamed from: d */
    private Handler f105879d = new z895z(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class z895z extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public z895z(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (SpeechRecognizer.this.f105878c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                SpeechRecognizer.this.f105878c.onInit(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static synchronized SpeechRecognizer createRecognizer(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105875e == null && SpeechUtility.getUtility() != null) {
                    f105875e = new SpeechRecognizer(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105875e;
    }

    public static SpeechRecognizer getRecognizer() {
        return f105875e;
    }

    /* renamed from: a */
    public void m113227a(Context context) {
        SpeechRecognizerAidl speechRecognizerAidl;
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility == null || !utility.m113238c() || utility.getEngineMode() == z743z.z895z.MSC) {
            if (this.f105878c == null || (speechRecognizerAidl = this.f105877b) == null) {
                return;
            }
            speechRecognizerAidl.destory();
            this.f105877b = null;
            return;
        }
        SpeechRecognizerAidl speechRecognizerAidl2 = this.f105877b;
        if (speechRecognizerAidl2 != null && !speechRecognizerAidl2.isAvailable()) {
            this.f105877b.destory();
            this.f105877b = null;
        }
        this.f105877b = new SpeechRecognizerAidl(context.getApplicationContext(), this.f105878c);
    }

    public int buildGrammar(String str, String str2, GrammarListener grammarListener) {
        DebugLog.LogD("start engine mode = " + z743z.z895z.MSC.toString());
        C41337h c41337h = this.f105876a;
        if (c41337h == null) {
            return 21001;
        }
        c41337h.setParameter(this.mSessionParams);
        return this.f105876a.buildGrammar(str, str2, grammarListener);
    }

    public void cancel() {
        C41337h c41337h = this.f105876a;
        if (c41337h != null && c41337h.isListening()) {
            this.f105876a.cancel(false);
            return;
        }
        SpeechRecognizerAidl speechRecognizerAidl = this.f105877b;
        if (speechRecognizerAidl == null || !speechRecognizerAidl.isListening()) {
            DebugLog.LogE("SpeechRecognizer cancel failed, is not running");
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        SpeechRecognizerAidl speechRecognizerAidl = this.f105877b;
        if (speechRecognizerAidl != null) {
            speechRecognizerAidl.destory();
        }
        synchronized (this) {
            this.f105877b = null;
        }
        C41337h c41337h = this.f105876a;
        boolean zDestroy = c41337h != null ? c41337h.destroy() : true;
        if (zDestroy && (zDestroy = super.destroy())) {
            synchronized (z743z.sSync) {
                f105875e = null;
            }
            SpeechUtility utility = SpeechUtility.getUtility();
            if (utility != null) {
                DebugLog.LogD("Destory asr engine.");
                utility.setParameter(ResourceUtil.ENGINE_DESTROY, "engine_destroy=asr");
                return zDestroy;
            }
        }
        return zDestroy;
    }

    public boolean isListening() {
        C41337h c41337h = this.f105876a;
        if (c41337h != null && c41337h.isListening()) {
            return true;
        }
        SpeechRecognizerAidl speechRecognizerAidl = this.f105877b;
        return speechRecognizerAidl != null && speechRecognizerAidl.isListening();
    }

    public int startListening(RecognizerListener recognizerListener) {
        DebugLog.LogD("start engine mode = " + getStartMode("asr", this.f105877b).toString());
        C41337h c41337h = this.f105876a;
        if (c41337h == null) {
            return 21001;
        }
        c41337h.setParameter(this.mSessionParams);
        return this.f105876a.startListening(recognizerListener);
    }

    public void stopListening() {
        C41337h c41337h = this.f105876a;
        if (c41337h != null && c41337h.isListening()) {
            this.f105876a.stopListening();
            return;
        }
        SpeechRecognizerAidl speechRecognizerAidl = this.f105877b;
        if (speechRecognizerAidl == null || !speechRecognizerAidl.isListening()) {
            DebugLog.LogE("SpeechRecognizer stopListening failed, is not running");
        }
    }

    public int updateLexicon(String str, String str2, LexiconListener lexiconListener) {
        DebugLog.LogD("start engine mode = " + getStartMode("asr", this.f105877b).toString());
        C41337h c41337h = this.f105876a;
        if (c41337h == null) {
            return 21001;
        }
        c41337h.setParameter(this.mSessionParams);
        return this.f105876a.updateLexicon(str, str2, lexiconListener);
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        C41337h c41337h = this.f105876a;
        if (c41337h != null && c41337h.isListening()) {
            return this.f105876a.writeAudio(bArr, i11, i12);
        }
        SpeechRecognizerAidl speechRecognizerAidl = this.f105877b;
        if (speechRecognizerAidl != null && speechRecognizerAidl.isListening()) {
            return this.f105877b.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogE("SpeechRecognizer writeAudio failed, is not running");
        return ErrorCode.ERROR_ENGINE_CALL_FAIL;
    }

    public SpeechRecognizer(Context context, InitListener initListener) {
        this.f105876a = null;
        this.f105877b = null;
        this.f105878c = null;
        this.f105878c = initListener;
        this.f105876a = new C41337h(context);
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null && utility.m113238c() && utility.getEngineMode() != z743z.z895z.MSC) {
            this.f105877b = new SpeechRecognizerAidl(context.getApplicationContext(), initListener);
        } else if (initListener != null) {
            Message.obtain(this.f105879d, 0, 0, 0, null).sendToTarget();
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        return super.getParameter(str);
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }
}
