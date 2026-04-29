package p336rx.subscriptions;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7163a implements InterfaceC7141m {

    /* renamed from: b */
    public static final InterfaceC6862a f22494b = new a();

    /* renamed from: a */
    public final AtomicReference<InterfaceC6862a> f22495a;

    public C7163a() {
        this.f22495a = new AtomicReference<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subscriptions.a$a */
    public static class a implements InterfaceC6862a {
        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C7163a m23952a() {
        return new C7163a();
    }

    /* renamed from: b */
    public static C7163a m23953b(InterfaceC6862a interfaceC6862a) {
        return new C7163a(interfaceC6862a);
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22495a.get() == f22494b;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        InterfaceC6862a andSet;
        InterfaceC6862a interfaceC6862a = this.f22495a.get();
        InterfaceC6862a interfaceC6862a2 = f22494b;
        if (interfaceC6862a == interfaceC6862a2 || (andSet = this.f22495a.getAndSet(interfaceC6862a2)) == null || andSet == interfaceC6862a2) {
            return;
        }
        andSet.call();
    }

    public C7163a(InterfaceC6862a interfaceC6862a) {
        this.f22495a = new AtomicReference<>(interfaceC6862a);
    }
}
