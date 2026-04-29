package com.alipay.apmobilesecuritysdk.p083f;

import android.os.Process;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.apmobilesecuritysdk.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC3959c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3958b f7898a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC3959c(C3958b c3958b) {
        this.f7898a = c3958b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Process.setThreadPriority(0);
            while (!this.f7898a.f7897c.isEmpty()) {
                Runnable runnable = (Runnable) this.f7898a.f7897c.get(0);
                this.f7898a.f7897c.remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C3958b.m8685b(this.f7898a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th;
        }
        C3958b.m8685b(this.f7898a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
