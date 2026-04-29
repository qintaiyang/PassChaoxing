package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.l9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31163l9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC31233s2 f120071a;

    /* renamed from: b */
    public final /* synthetic */ int f120072b;

    /* renamed from: c */
    public final /* synthetic */ String f120073c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31163l9(C31067d1 c31067d1, int i11, String str) {
        this.f120071a = c31067d1;
        this.f120072b = i11;
        this.f120073c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f120071a.mo126699a(this.f120072b, this.f120073c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
