package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31099g0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ EnumC31232s1 f119909a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC31096f8 f119910b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC31101g2 f119911c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31099g0(AbstractC31101g2 abstractC31101g2, EnumC31232s1 enumC31232s1, AbstractC31096f8 abstractC31096f8) {
        this.f119911c = abstractC31101g2;
        this.f119909a = enumC31232s1;
        this.f119910b = abstractC31096f8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f119911c.f119916c != null) {
            EnumC31232s1 enumC31232s1 = this.f119909a;
            AbstractC31096f8 abstractC31096f8 = this.f119910b;
            abstractC31096f8.f119907a.f120075a = new C31067d1(enumC31232s1);
            abstractC31096f8.mo126728a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
