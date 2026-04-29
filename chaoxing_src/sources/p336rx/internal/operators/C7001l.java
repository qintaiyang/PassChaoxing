package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7001l implements C6839b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C6839b> f21557a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l$a */
    public class a implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21558a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f21559b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6841d f21560c;

        /* renamed from: d */
        public final /* synthetic */ AtomicInteger f21561d;

        public a(C7164b c7164b, AtomicBoolean atomicBoolean, InterfaceC6841d interfaceC6841d, AtomicInteger atomicInteger) {
            this.f21558a = c7164b;
            this.f21559b = atomicBoolean;
            this.f21560c = interfaceC6841d;
            this.f21561d = atomicInteger;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            if (this.f21561d.decrementAndGet() == 0 && this.f21559b.compareAndSet(false, true)) {
                this.f21560c.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f21558a.unsubscribe();
            if (this.f21559b.compareAndSet(false, true)) {
                this.f21560c.onError(th);
            } else {
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21558a.m23955a(interfaceC7141m);
        }
    }

    public C7001l(Iterable<? extends C6839b> iterable) {
        this.f21557a = iterable;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23439f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23439f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        interfaceC6841d.onSubscribe(c7164b);
        try {
            Iterator<? extends C6839b> it = this.f21557a.iterator();
            if (it == null) {
                interfaceC6841d.onError(new NullPointerException("The source iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            while (!c7164b.isUnsubscribed()) {
                try {
                    if (!it.hasNext()) {
                        if (atomicInteger.decrementAndGet() == 0 && atomicBoolean.compareAndSet(false, true)) {
                            interfaceC6841d.onCompleted();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (c7164b.isUnsubscribed()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        C6839b next = it.next();
                        if (c7164b.isUnsubscribed()) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (next == null) {
                            c7164b.unsubscribe();
                            Throwable nullPointerException = new NullPointerException("A completable source is null");
                            if (atomicBoolean.compareAndSet(false, true)) {
                                interfaceC6841d.onError(nullPointerException);
                            } else {
                                C5874c.m19755I(nullPointerException);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        next.m22465G0(new a(c7164b, atomicBoolean, interfaceC6841d, atomicInteger));
                    } catch (Throwable th) {
                        c7164b.unsubscribe();
                        if (atomicBoolean.compareAndSet(false, true)) {
                            interfaceC6841d.onError(th);
                        } else {
                            C5874c.m19755I(th);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th2) {
                    c7164b.unsubscribe();
                    if (atomicBoolean.compareAndSet(false, true)) {
                        interfaceC6841d.onError(th2);
                    } else {
                        C5874c.m19755I(th2);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th3) {
            interfaceC6841d.onError(th3);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
