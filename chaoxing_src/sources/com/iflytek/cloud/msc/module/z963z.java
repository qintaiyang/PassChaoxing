package com.iflytek.cloud.msc.module;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import z102z.C41833f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class z963z extends z743z {

    /* renamed from: a */
    protected Context f106037a;

    /* renamed from: b */
    protected Object f106038b = new Object();

    /* renamed from: c */
    protected volatile com.iflytek.cloud.msc.module.z895z f106039c = null;

    /* renamed from: d */
    protected volatile HandlerThread f106040d = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z implements SpeechListener {

        /* renamed from: a */
        private SpeechListener f106041a;

        /* renamed from: b */
        private Handler f106042b = new HandlerC42216z895z(Looper.getMainLooper());

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.iflytek.cloud.msc.module.z963z$z895z$z895z, reason: collision with other inner class name */
        public class HandlerC42216z895z extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC42216z895z(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (z895z.this.f106041a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                DebugLog.LogD("SpeechListener onMsg = " + message.what);
                int i11 = message.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            z895z.this.f106041a.onCompleted((SpeechError) message.obj);
                        }
                    } else {
                        z895z.this.f106041a.onBufferReceived((byte[]) message.obj);
                    }
                } else {
                    z895z.this.f106041a.onEvent(message.arg1, (Bundle) message.obj);
                }
                super.handleMessage(message);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public z895z(SpeechListener speechListener) {
            this.f106041a = null;
            this.f106041a = speechListener;
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onBufferReceived(byte[] bArr) {
            this.f106042b.sendMessage(this.f106042b.obtainMessage(1, bArr));
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onCompleted(SpeechError speechError) {
            this.f106042b.sendMessage(this.f106042b.obtainMessage(2, speechError));
        }

        @Override // com.iflytek.cloud.SpeechListener
        public void onEvent(int i11, Bundle bundle) {
            this.f106042b.sendMessage(this.f106042b.obtainMessage(0, i11, 0, bundle));
        }
    }

    /* renamed from: a */
    public HandlerThread m113292a(String str) throws Throwable {
        this.f106040d = new HandlerThread(str);
        this.f106040d.start();
        return this.f106040d;
    }

    /* renamed from: c */
    public boolean mo113294c() {
        return this.f106039c != null && this.f106039c.isRunning();
    }

    public void cancel(boolean z11) {
        if (this.f106039c != null) {
            this.f106039c.cancel(z11);
        }
    }

    /* renamed from: d */
    public boolean mo113217d() {
        if (this.f106040d == null || !this.f106040d.isAlive()) {
            return true;
        }
        HandlerThread handlerThread = this.f106040d;
        this.f106040d = null;
        handlerThread.interrupt();
        return true;
    }

    @Override // com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        boolean zMo113217d;
        synchronized (this.f106038b) {
            try {
                if (mo113294c()) {
                    zMo113217d = false;
                    this.f106039c.cancel(false);
                } else {
                    zMo113217d = mo113217d();
                    DebugLog.LogS(m113293b() + "destory =" + zMo113217d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zMo113217d ? super.destroy() : zMo113217d;
    }

    public void finalize() throws Throwable {
        DebugLog.LogD(m113293b() + " finalize called");
        super.finalize();
    }

    public int getSampleRate() {
        return this.mSessionParams.m154838a("sample_rate", 16000);
    }

    public z963z(Context context) {
        this.f106037a = null;
        if (context != null) {
            C41833f.m169177d(context.getApplicationContext());
            this.f106037a = context.getApplicationContext();
            try {
                m113295e();
                return;
            } catch (Exception e11) {
                DebugLog.LogE(e11);
                return;
            }
        }
        this.f106037a = null;
    }

    /* renamed from: b */
    public String m113293b() {
        return getClass().toString();
    }

    /* renamed from: e */
    public void m113295e() throws Exception {
    }
}
