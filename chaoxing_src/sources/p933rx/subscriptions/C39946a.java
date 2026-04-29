package p933rx.subscriptions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39946a implements InterfaceC39924m {

    /* renamed from: b */
    public static final InterfaceC39645a f145718b = new a();

    /* renamed from: a */
    public final AtomicReference<InterfaceC39645a> f145719a;

    public C39946a() {
        this.f145719a = new AtomicReference<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subscriptions.a$a */
    public static class a implements InterfaceC39645a {
        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C39946a m162398a() {
        return new C39946a();
    }

    /* renamed from: b */
    public static C39946a m162399b(InterfaceC39645a interfaceC39645a) {
        return new C39946a(interfaceC39645a);
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145719a.get() == f145718b;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        InterfaceC39645a andSet;
        InterfaceC39645a interfaceC39645a = this.f145719a.get();
        InterfaceC39645a interfaceC39645a2 = f145718b;
        if (interfaceC39645a == interfaceC39645a2 || (andSet = this.f145719a.getAndSet(interfaceC39645a2)) == null || andSet == interfaceC39645a2) {
            return;
        }
        andSet.call();
    }

    public C39946a(InterfaceC39645a interfaceC39645a) {
        this.f145719a = new AtomicReference<>(interfaceC39645a);
    }
}
