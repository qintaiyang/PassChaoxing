package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39672h;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.schedulers.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39874j implements InterfaceC39645a {

    /* renamed from: a */
    public final InterfaceC39645a f145464a;

    /* renamed from: b */
    public final AbstractC39672h.a f145465b;

    /* renamed from: c */
    public final long f145466c;

    public C39874j(InterfaceC39645a interfaceC39645a, AbstractC39672h.a aVar, long j11) {
        this.f145464a = interfaceC39645a;
        this.f145465b = aVar;
        this.f145466c = j11;
    }

    @Override // p933rx.functions.InterfaceC39645a
    public void call() throws InterruptedException {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f145465b.isUnsubscribed()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        long jNow = this.f145466c - this.f145465b.now();
        if (jNow > 0) {
            try {
                Thread.sleep(jNow);
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                C39630a.m161400c(e11);
            }
        }
        if (this.f145465b.isUnsubscribed()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.f145464a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
