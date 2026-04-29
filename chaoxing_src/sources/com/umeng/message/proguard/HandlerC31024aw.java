package com.umeng.message.proguard;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.aw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HandlerC31024aw extends Handler {

    /* renamed from: a */
    public final /* synthetic */ C31053bo f119753a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC31024aw(C31053bo c31053bo, Looper looper) {
        super(looper);
        this.f119753a = c31053bo;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f119753a) {
            try {
                if (message.what == 1) {
                    C31053bo c31053bo = this.f119753a;
                    if (c31053bo.f119822e) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    long jElapsedRealtime = c31053bo.f119820c - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        this.f119753a.m126677b();
                    } else {
                        C31053bo c31053bo2 = this.f119753a;
                        if (jElapsedRealtime < c31053bo2.f119819b) {
                            c31053bo2.m126676a(jElapsedRealtime);
                            sendMessageDelayed(obtainMessage(1), jElapsedRealtime);
                        } else {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            this.f119753a.m126676a(jElapsedRealtime);
                            long jElapsedRealtime3 = (jElapsedRealtime2 + this.f119753a.f119819b) - SystemClock.elapsedRealtime();
                            while (jElapsedRealtime3 < 0) {
                                jElapsedRealtime3 += this.f119753a.f119819b;
                            }
                            sendMessageDelayed(obtainMessage(1), jElapsedRealtime3);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }
}
