package com.alipay.apmobilesecuritysdk.p116f;

import android.os.Process;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.apmobilesecuritysdk.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RunnableC4485c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C4484b f9625a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4485c(C4484b c4484b) {
        this.f9625a = c4484b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Process.setThreadPriority(0);
            while (!this.f9625a.f9624c.isEmpty()) {
                Runnable runnable = (Runnable) this.f9625a.f9624c.get(0);
                this.f9625a.f9624c.remove(0);
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            C4484b.m11967b(this.f9625a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
        C4484b.m11967b(this.f9625a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
