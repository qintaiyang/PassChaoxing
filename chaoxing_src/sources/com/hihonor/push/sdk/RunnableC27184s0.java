package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27184s0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C27140a1 f102312a;

    /* renamed from: b */
    public final /* synthetic */ C27186t0 f102313b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27184s0(C27186t0 c27186t0, C27140a1 c27140a1) {
        this.f102313b = c27186t0;
        this.f102312a = c27140a1;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f102313b.f102318c) {
            try {
                InterfaceC27168k0<TResult> interfaceC27168k0 = this.f102313b.f102317b;
                if (interfaceC27168k0 != 0) {
                    interfaceC27168k0.mo109257a(this.f102312a);
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
