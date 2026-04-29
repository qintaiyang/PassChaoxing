package com.iflytek.cloud;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.speech.TextUnderstanderAidl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import x861x.C41333d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TextUnderstander extends z743z {

    /* renamed from: e */
    private static TextUnderstander f105899e;

    /* renamed from: a */
    private C41333d f105900a;

    /* renamed from: b */
    private TextUnderstanderAidl f105901b;

    /* renamed from: c */
    private InitListener f105902c;

    /* renamed from: d */
    private Handler f105903d = new z895z(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class z235z implements TextUnderstanderListener {
        /* renamed from: a */
        public static /* synthetic */ com.iflytek.speech.TextUnderstanderListener m113241a(z235z z235zVar) {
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
            if (TextUnderstander.this.f105902c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                TextUnderstander.this.f105902c.onInit(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    public static synchronized TextUnderstander createTextUnderstander(Context context, InitListener initListener) {
        synchronized (z743z.sSync) {
            try {
                if (f105899e == null && SpeechUtility.getUtility() != null) {
                    f105899e = new TextUnderstander(context, initListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f105899e;
    }

    public static TextUnderstander getTextUnderstander() {
        return f105899e;
    }

    /* renamed from: a */
    public void m113240a(Context context) {
        TextUnderstanderAidl textUnderstanderAidl;
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility == null || !utility.m113238c() || utility.getEngineMode() == z743z.z895z.MSC) {
            if (this.f105902c == null || (textUnderstanderAidl = this.f105901b) == null) {
                return;
            }
            textUnderstanderAidl.destory();
            this.f105901b = null;
            return;
        }
        TextUnderstanderAidl textUnderstanderAidl2 = this.f105901b;
        if (textUnderstanderAidl2 != null && !textUnderstanderAidl2.isAvailable()) {
            this.f105901b.destory();
            this.f105901b = null;
        }
        this.f105901b = new TextUnderstanderAidl(context.getApplicationContext(), this.f105902c);
    }

    public void cancel() {
        C41333d c41333d = this.f105900a;
        if (c41333d != null) {
            c41333d.cancel(false);
            return;
        }
        TextUnderstanderAidl textUnderstanderAidl = this.f105901b;
        if (textUnderstanderAidl != null) {
            textUnderstanderAidl.cancel(z235z.m113241a(null));
        } else {
            DebugLog.LogE("TextUnderstander cancel failed, is not running");
        }
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        TextUnderstanderAidl textUnderstanderAidl = this.f105901b;
        if (textUnderstanderAidl != null) {
            textUnderstanderAidl.destory();
        }
        C41333d c41333d = this.f105900a;
        boolean zDestroy = c41333d != null ? c41333d.destroy() : true;
        if (!zDestroy || !(zDestroy = super.destroy())) {
            return zDestroy;
        }
        this.f105901b = null;
        synchronized (z743z.sSync) {
            f105899e = null;
        }
        return zDestroy;
    }

    public boolean isUnderstanding() {
        C41333d c41333d = this.f105900a;
        if (c41333d != null && c41333d.isUnderstanding()) {
            return true;
        }
        TextUnderstanderAidl textUnderstanderAidl = this.f105901b;
        return textUnderstanderAidl != null && textUnderstanderAidl.isUnderstanding();
    }

    public int understandText(String str, TextUnderstanderListener textUnderstanderListener) {
        DebugLog.LogD("start engine mode = " + getStartMode("nlu", this.f105901b).toString());
        C41333d c41333d = this.f105900a;
        if (c41333d == null) {
            return 21001;
        }
        c41333d.setParameter(this.mSessionParams);
        return this.f105900a.understandText(str, textUnderstanderListener);
    }

    public TextUnderstander(Context context, InitListener initListener) {
        this.f105900a = null;
        this.f105901b = null;
        this.f105902c = null;
        this.f105902c = initListener;
        if (MSC.isLoaded()) {
            this.f105900a = new C41333d(context);
        }
        SpeechUtility utility = SpeechUtility.getUtility();
        if (utility != null && utility.m113238c() && utility.getEngineMode() != z743z.z895z.MSC) {
            this.f105901b = new TextUnderstanderAidl(context.getApplicationContext(), initListener);
        } else if (initListener != null) {
            Message.obtain(this.f105903d, 0, 0, 0, null).sendToTarget();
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
