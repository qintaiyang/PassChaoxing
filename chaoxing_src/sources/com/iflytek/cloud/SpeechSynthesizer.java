package com.iflytek.cloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.util.ResourceUtil;
import com.iflytek.speech.SpeechSynthesizerAidl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41334e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechSynthesizer extends z743z {

    /* renamed from: e */
    private static SpeechSynthesizer f105881e;

    /* renamed from: a */
    private C41334e f105882a;

    /* renamed from: b */
    private SpeechSynthesizerAidl f105883b;

    /* renamed from: c */
    InitListener f105884c;

    /* renamed from: d */
    private Handler f105885d = new z895z(Looper.getMainLooper());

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
            InitListener initListener = SpeechSynthesizer.this.f105884c;
            if (initListener == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                initListener.onInit(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static SpeechSynthesizer createSynthesizer(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105881e == null && SpeechUtility.getUtility() != null) {
                    f105881e = new SpeechSynthesizer(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105881e;
    }

    public static SpeechSynthesizer getSynthesizer() {
        return f105881e;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        SpeechSynthesizerAidl speechSynthesizerAidl = this.f105883b;
        if (speechSynthesizerAidl != null) {
            speechSynthesizerAidl.destory();
        }
        C41334e c41334e = this.f105882a;
        boolean zDestroy = c41334e != null ? c41334e.destroy() : true;
        if (zDestroy && (zDestroy = super.destroy())) {
            synchronized (z743z.sSync) {
                f105881e = null;
            }
            SpeechUtility utility = SpeechUtility.getUtility();
            if (utility != null) {
                DebugLog.LogD("Destory tts engine.");
                String parameter = getParameter(SpeechConstant.ENGINE_TYPE);
                if (parameter == null || !parameter.contains("xtts")) {
                    utility.setParameter(ResourceUtil.ENGINE_DESTROY, "engine_destroy=tts");
                    return zDestroy;
                }
                utility.setParameter(ResourceUtil.ENGINE_DESTROY, "engine_destroy=xtts");
                return zDestroy;
            }
        }
        return zDestroy;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public String getParameter(String str) {
        SpeechSynthesizerAidl speechSynthesizerAidl;
        if (SpeechConstant.LOCAL_SPEAKERS.equals(str) && (speechSynthesizerAidl = this.f105883b) != null) {
            return speechSynthesizerAidl.getParameter(str);
        }
        if (!SpeechConstant.TTS_PLAY_STATE.equals(str) || this.f105882a == null) {
            return super.getParameter(str);
        }
        return "" + this.f105882a.m167303h();
    }

    public boolean isSpeaking() {
        C41334e c41334e = this.f105882a;
        if (c41334e != null && c41334e.isSpeaking()) {
            return true;
        }
        SpeechSynthesizerAidl speechSynthesizerAidl = this.f105883b;
        return speechSynthesizerAidl != null && speechSynthesizerAidl.isSpeaking();
    }

    public void pauseSpeaking() {
        C41334e c41334e = this.f105882a;
        if (c41334e != null && c41334e.isSpeaking()) {
            this.f105882a.pauseSpeaking();
            return;
        }
        SpeechSynthesizerAidl speechSynthesizerAidl = this.f105883b;
        if (speechSynthesizerAidl != null) {
            speechSynthesizerAidl.isSpeaking();
        }
    }

    public void resumeSpeaking() {
        C41334e c41334e = this.f105882a;
        if (c41334e != null && c41334e.isSpeaking()) {
            this.f105882a.resumeSpeaking();
            return;
        }
        SpeechSynthesizerAidl speechSynthesizerAidl = this.f105883b;
        if (speechSynthesizerAidl != null) {
            speechSynthesizerAidl.isSpeaking();
        }
    }

    public int startSpeaking(String str, SynthesizerListener synthesizerListener) {
        DebugLog.LogD("stop all current session in new session");
        stopSpeaking();
        getStartMode("tts", this.f105883b);
        C41334e c41334e = this.f105882a;
        if (c41334e == null) {
            return 21001;
        }
        c41334e.setParameter(this.mSessionParams);
        this.mSessionParams.m154856v(SpeechConstant.NEXT_TEXT);
        return this.f105882a.startSpeaking(str, synthesizerListener);
    }

    public void stopSpeaking() {
        C41334e c41334e = this.f105882a;
        if (c41334e != null && c41334e.isSpeaking()) {
            this.f105882a.m167302g(false);
        }
        SpeechSynthesizerAidl speechSynthesizerAidl = this.f105883b;
        if (speechSynthesizerAidl != null) {
            speechSynthesizerAidl.isSpeaking();
        }
    }

    public int synthesizeToUri(String str, String str2, SynthesizerListener synthesizerListener) {
        C41334e c41334e = this.f105882a;
        if (c41334e == null) {
            return 21001;
        }
        c41334e.setParameter(this.mSessionParams);
        return this.f105882a.synthesizeToUri(str, str2, synthesizerListener);
    }

    public SpeechSynthesizer(Context context, InitListener initListener) {
        this.f105882a = null;
        this.f105883b = null;
        this.f105884c = null;
        this.f105884c = initListener;
        this.f105882a = new C41334e(context);
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null && utility.m113238c() && utility.getEngineMode() != z743z.z895z.MSC) {
            this.f105883b = new SpeechSynthesizerAidl(context.getApplicationContext(), initListener);
        } else {
            Message.obtain(this.f105885d, 0, 0, 0, null).sendToTarget();
        }
    }

    /* renamed from: a */
    public void m113228a(Context context) {
        SpeechSynthesizerAidl speechSynthesizerAidl;
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null && utility.m113238c() && utility.getEngineMode() != z743z.z895z.MSC) {
            SpeechSynthesizerAidl speechSynthesizerAidl2 = this.f105883b;
            if (speechSynthesizerAidl2 != null && !speechSynthesizerAidl2.isAvailable()) {
                this.f105883b.destory();
                this.f105883b = null;
            }
            this.f105883b = new SpeechSynthesizerAidl(context.getApplicationContext(), this.f105884c);
            return;
        }
        if (this.f105884c != null && (speechSynthesizerAidl = this.f105883b) != null) {
            speechSynthesizerAidl.destory();
            this.f105883b = null;
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }
}
