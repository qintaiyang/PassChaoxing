package com.coralline.sea01;

import com.coralline.sea01.C25351s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25293a1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC25349r0 f96303a;

    /* renamed from: b */
    public final /* synthetic */ String f96304b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25293a1(C25373z0 c25373z0, InterfaceC25349r0 interfaceC25349r0, String str) {
        this.f96303a = interfaceC25349r0;
        this.f96304b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ((C25351s.b.a) this.f96303a).m103626a(this.f96304b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
