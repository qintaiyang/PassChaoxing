package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6986i implements C6839b.j0 {

    /* renamed from: a */
    public final C6839b[] f21462a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i$a */
    public class a implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21463a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f21464b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6841d f21465c;

        /* renamed from: d */
        public final /* synthetic */ AtomicInteger f21466d;

        public a(C7164b c7164b, AtomicBoolean atomicBoolean, InterfaceC6841d interfaceC6841d, AtomicInteger atomicInteger) {
            this.f21463a = c7164b;
            this.f21464b = atomicBoolean;
            this.f21465c = interfaceC6841d;
            this.f21466d = atomicInteger;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            if (this.f21466d.decrementAndGet() == 0 && this.f21464b.compareAndSet(false, true)) {
                this.f21465c.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f21463a.unsubscribe();
            if (this.f21464b.compareAndSet(false, true)) {
                this.f21465c.onError(th);
            } else {
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21463a.m23955a(interfaceC7141m);
        }
    }

    public C6986i(C6839b[] c6839bArr) {
        this.f21462a = c6839bArr;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23402f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23402f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        AtomicInteger atomicInteger = new AtomicInteger(this.f21462a.length + 1);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        interfaceC6841d.onSubscribe(c7164b);
        for (C6839b c6839b : this.f21462a) {
            if (c7164b.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (c6839b == null) {
                c7164b.unsubscribe();
                Throwable nullPointerException = new NullPointerException("A completable source is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    interfaceC6841d.onError(nullPointerException);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C5874c.m19755I(nullPointerException);
            }
            c6839b.m22465G0(new a(c7164b, atomicBoolean, interfaceC6841d, atomicInteger));
        }
        if (atomicInteger.decrementAndGet() == 0 && atomicBoolean.compareAndSet(false, true)) {
            interfaceC6841d.onCompleted();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
