package com.iflytek.cloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.speech.SpeechUnderstanderAidl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41330a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechUnderstander extends z743z {

    /* renamed from: e */
    protected static SpeechUnderstander f105887e;

    /* renamed from: a */
    private C41330a f105888a;

    /* renamed from: b */
    private SpeechUnderstanderAidl f105889b;

    /* renamed from: c */
    private InitListener f105890c;

    /* renamed from: d */
    private Handler f105891d = new z895z(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class z235z implements SpeechUnderstanderListener {
        /* renamed from: a */
        public static /* synthetic */ com.iflytek.speech.SpeechUnderstanderListener m113231a(z235z z235zVar) {
            throw null;
        }
    }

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
            if (SpeechUnderstander.this.f105890c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                SpeechUnderstander.this.f105890c.onInit(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static synchronized SpeechUnderstander createUnderstander(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105887e == null && SpeechUtility.getUtility() != null) {
                    f105887e = new SpeechUnderstander(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105887e;
    }

    public static SpeechUnderstander getUnderstander() {
        return f105887e;
    }

    /* renamed from: a */
    public void m113230a(Context context) {
        SpeechUnderstanderAidl speechUnderstanderAidl;
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility == null || !utility.m113238c() || utility.getEngineMode() == z743z.z895z.MSC) {
            if (this.f105890c == null || (speechUnderstanderAidl = this.f105889b) == null) {
                return;
            }
            speechUnderstanderAidl.destory();
            this.f105889b = null;
            return;
        }
        SpeechUnderstanderAidl speechUnderstanderAidl2 = this.f105889b;
        if (speechUnderstanderAidl2 != null && !speechUnderstanderAidl2.isAvailable()) {
            this.f105889b.destory();
            this.f105889b = null;
        }
        this.f105889b = new SpeechUnderstanderAidl(context.getApplicationContext(), this.f105890c);
    }

    public void cancel() {
        C41330a c41330a = this.f105888a;
        if (c41330a != null && c41330a.m167268f()) {
            this.f105888a.m167265c(false);
            return;
        }
        SpeechUnderstanderAidl speechUnderstanderAidl = this.f105889b;
        if (speechUnderstanderAidl == null || !speechUnderstanderAidl.isUnderstanding()) {
            DebugLog.LogE("SpeechUnderstander cancel failed, is not running");
        } else {
            this.f105889b.cancel(z235z.m113231a(null));
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        SpeechUnderstanderAidl speechUnderstanderAidl = this.f105889b;
        if (speechUnderstanderAidl != null) {
            speechUnderstanderAidl.destory();
        }
        synchronized (this) {
            this.f105889b = null;
        }
        C41330a c41330a = this.f105888a;
        boolean zM167266d = c41330a != null ? c41330a.m167266d() : true;
        if (!zM167266d || !(zM167266d = super.destroy())) {
            return zM167266d;
        }
        synchronized (z743z.sSync) {
            f105887e = null;
        }
        return zM167266d;
    }

    public boolean isUnderstanding() {
        C41330a c41330a = this.f105888a;
        if (c41330a != null && c41330a.m167268f()) {
            return true;
        }
        SpeechUnderstanderAidl speechUnderstanderAidl = this.f105889b;
        return speechUnderstanderAidl != null && speechUnderstanderAidl.isUnderstanding();
    }

    public int startUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) {
        DebugLog.LogD("start engine mode = " + getStartMode("nlu", this.f105889b).toString());
        C41330a c41330a = this.f105888a;
        if (c41330a == null) {
            return 21001;
        }
        c41330a.m167267e(this.mSessionParams);
        return this.f105888a.m167263a(speechUnderstanderListener);
    }

    public void stopUnderstanding() {
        C41330a c41330a = this.f105888a;
        if (c41330a != null && c41330a.m167268f()) {
            this.f105888a.m167269g();
            return;
        }
        SpeechUnderstanderAidl speechUnderstanderAidl = this.f105889b;
        if (speechUnderstanderAidl == null || !speechUnderstanderAidl.isUnderstanding()) {
            DebugLog.LogD("SpeechUnderstander stopUnderstanding, is not understanding");
        } else {
            this.f105889b.stopUnderstanding(z235z.m113231a(null));
        }
    }

    public int writeAudio(byte[] bArr, int i11, int i12) {
        C41330a c41330a = this.f105888a;
        if (c41330a != null && c41330a.m167268f()) {
            return this.f105888a.m167264b(bArr, i11, i12);
        }
        SpeechUnderstanderAidl speechUnderstanderAidl = this.f105889b;
        if (speechUnderstanderAidl != null && speechUnderstanderAidl.isUnderstanding()) {
            return this.f105889b.writeAudio(bArr, i11, i12);
        }
        DebugLog.LogD("SpeechUnderstander writeAudio, is not understanding");
        return ErrorCode.ERROR_ENGINE_CALL_FAIL;
    }

    public SpeechUnderstander(Context context, InitListener initListener) {
        this.f105888a = null;
        this.f105889b = null;
        this.f105890c = null;
        this.f105890c = initListener;
        this.f105888a = new C41330a(context);
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null && utility.m113238c() && utility.getEngineMode() != z743z.z895z.MSC) {
            this.f105889b = new SpeechUnderstanderAidl(context.getApplicationContext(), initListener);
        } else if (initListener != null) {
            Message.obtain(this.f105891d, 0, 0, 0, null).sendToTarget();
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
