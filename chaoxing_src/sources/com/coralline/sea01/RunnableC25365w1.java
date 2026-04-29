package com.coralline.sea01;

import com.coralline.sea01.AbstractC25368x1;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class RunnableC25365w1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC25368x1.a f96534a;

    /* renamed from: b */
    public final /* synthetic */ String f96535b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25365w1(AbstractC25368x1.a aVar, String str) {
        this.f96534a = aVar;
        this.f96535b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f96534a.m103694d(this.f96535b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
