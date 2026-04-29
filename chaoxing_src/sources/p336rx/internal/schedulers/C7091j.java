package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC6889h;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.schedulers.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7091j implements InterfaceC6862a {

    /* renamed from: a */
    public final InterfaceC6862a f22240a;

    /* renamed from: b */
    public final AbstractC6889h.a f22241b;

    /* renamed from: c */
    public final long f22242c;

    public C7091j(InterfaceC6862a interfaceC6862a, AbstractC6889h.a aVar, long j9) {
        this.f22240a = interfaceC6862a;
        this.f22241b = aVar;
        this.f22242c = j9;
    }

    @Override // p336rx.functions.InterfaceC6862a
    public void call() throws InterruptedException {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f22241b.isUnsubscribed()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        long jNow = this.f22242c - this.f22241b.now();
        if (jNow > 0) {
            try {
                Thread.sleep(jNow);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                C6847a.m22954c(e10);
            }
        }
        if (this.f22241b.isUnsubscribed()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.f22240a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
