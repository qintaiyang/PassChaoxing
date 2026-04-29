package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.t4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31246t4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f120244a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC31247t5 f120245b;

    /* renamed from: c */
    public final /* synthetic */ boolean f120246c;

    /* renamed from: d */
    public final /* synthetic */ C31249t7 f120247d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31246t4(C31249t7 c31249t7, String str, InterfaceC31247t5 interfaceC31247t5, boolean z11) {
        this.f120247d = c31249t7;
        this.f120244a = str;
        this.f120245b = interfaceC31247t5;
        this.f120246c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (C31249t7.class) {
            try {
                RunnableC31248t6 runnableC31248t6 = (RunnableC31248t6) this.f120247d.f120251a.get(this.f120244a);
                if (runnableC31248t6 != null) {
                    runnableC31248t6.m126825a(this.f120245b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                RunnableC31248t6 runnableC31248t62 = new RunnableC31248t6(this.f120244a, new C31245t3(this));
                runnableC31248t62.m126825a(this.f120245b);
                this.f120247d.f120251a.put(this.f120244a, runnableC31248t62);
                if (this.f120246c) {
                    runnableC31248t62.run();
                } else {
                    AbstractC31172m7.m126775a(runnableC31248t62);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }
}
