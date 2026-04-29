package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27188u0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C27140a1 f102322a;

    /* renamed from: b */
    public final /* synthetic */ C27190v0 f102323b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27188u0(C27190v0 c27190v0, C27140a1 c27140a1) {
        this.f102323b = c27190v0;
        this.f102322a = c27140a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f102323b.f102328c) {
            try {
                InterfaceC27170l0 interfaceC27170l0 = this.f102323b.f102327b;
                if (interfaceC27170l0 != null) {
                    this.f102322a.m109261b();
                    ((C27196y0) interfaceC27170l0).f102339a.countDown();
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
