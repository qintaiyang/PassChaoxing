package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31100g1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119912a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC31101g2 f119913b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31100g1(AbstractC31101g2 abstractC31101g2, String str) {
        this.f119913b = abstractC31101g2;
        this.f119912a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC31101g2 abstractC31101g2 = this.f119913b;
        if (abstractC31101g2.f119916c != null) {
            EnumC31232s1 enumC31232s1 = abstractC31101g2.f119915b;
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Auto"), AbstractC31242t0.m126822a("onFailure ", enumC31232s1.name(), " message: ", this.f119912a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
