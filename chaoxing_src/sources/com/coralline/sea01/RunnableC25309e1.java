package com.coralline.sea01;

import com.coralline.sea01.C25351s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25309e1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC25349r0 f96348a;

    /* renamed from: b */
    public final /* synthetic */ C25355t0 f96349b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25309e1(C25301c1 c25301c1, InterfaceC25349r0 interfaceC25349r0, C25355t0 c25355t0) {
        this.f96348a = interfaceC25349r0;
        this.f96349b = c25355t0;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ((C25351s.b.a) this.f96348a).m103625a(this.f96349b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
