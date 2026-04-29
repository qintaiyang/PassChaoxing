package com.hihonor.push.sdk;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hihonor.push.sdk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC27151e implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C27189v f102248a;

    /* renamed from: b */
    public final /* synthetic */ C27169l f102249b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC27151e(C27169l c27169l, C27189v c27189v) {
        this.f102249b = c27169l;
        this.f102248a = c27189v;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!this.f102249b.f102284b) {
            this.f102249b.f102284b = true;
            this.f102249b.getClass();
            this.f102249b.f102283a = new WeakReference<>(this.f102248a.f102324a);
            this.f102249b.f102285c = this.f102248a.f102325b;
            this.f102249b.f102286d = new C27183s(this.f102248a.f102324a);
            if (this.f102249b.f102285c) {
                C27169l c27169l = this.f102249b;
                c27169l.m109300a(new RunnableC27154f(c27169l, null, true), (HonorPushCallback<?>) null);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
