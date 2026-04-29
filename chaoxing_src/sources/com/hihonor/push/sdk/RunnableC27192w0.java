package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27192w0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C27140a1 f102331a;

    /* renamed from: b */
    public final /* synthetic */ C27194x0 f102332b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27192w0(C27194x0 c27194x0, C27140a1 c27140a1) {
        this.f102332b = c27194x0;
        this.f102331a = c27140a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f102332b.f102336c) {
            try {
                Object obj = this.f102332b.f102335b;
                if (obj != null) {
                    this.f102331a.m109262c();
                    ((C27196y0) obj).f102339a.countDown();
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
