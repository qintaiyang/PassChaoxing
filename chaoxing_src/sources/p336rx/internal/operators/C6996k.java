package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5762o;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.internal.util.atomic.C7121c;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6996k implements C6839b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C6839b> f21525a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k$a */
    public class a implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21526a;

        /* renamed from: b */
        public final /* synthetic */ Queue f21527b;

        /* renamed from: c */
        public final /* synthetic */ AtomicInteger f21528c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6841d f21529d;

        public a(C7164b c7164b, Queue queue, AtomicInteger atomicInteger, InterfaceC6841d interfaceC6841d) {
            this.f21526a = c7164b;
            this.f21527b = queue;
            this.f21528c = atomicInteger;
            this.f21529d = interfaceC6841d;
        }

        /* renamed from: a */
        public void m23432a() {
            if (this.f21528c.decrementAndGet() == 0) {
                if (this.f21527b.isEmpty()) {
                    this.f21529d.onCompleted();
                } else {
                    this.f21529d.onError(C6981h.m23383g(this.f21527b));
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f21527b.offer(th);
            m23432a();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21526a.m23955a(interfaceC7141m);
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            m23432a();
        }
    }

    public C6996k(Iterable<? extends C6839b> iterable) {
        this.f21525a = iterable;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23431f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23431f(InterfaceC6841d interfaceC6841d) {
        Queue c7121c;
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        interfaceC6841d.onSubscribe(c7164b);
        try {
            Iterator<? extends C6839b> it = this.f21525a.iterator();
            if (it == null) {
                interfaceC6841d.onError(new NullPointerException("The source iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(1);
            if (C5761n0.m19315f()) {
                c7121c = new C5762o();
            } else {
                c7121c = new C7121c();
            }
            Queue queue = c7121c;
            while (!c7164b.isUnsubscribed()) {
                try {
                    if (!it.hasNext()) {
                        if (atomicInteger.decrementAndGet() == 0) {
                            if (queue.isEmpty()) {
                                interfaceC6841d.onCompleted();
                            } else {
                                interfaceC6841d.onError(C6981h.m23383g(queue));
                            }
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
                            queue.offer(new NullPointerException("A completable source is null"));
                            if (atomicInteger.decrementAndGet() == 0) {
                                if (queue.isEmpty()) {
                                    interfaceC6841d.onCompleted();
                                } else {
                                    interfaceC6841d.onError(C6981h.m23383g(queue));
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        next.m22465G0(new a(c7164b, queue, atomicInteger, interfaceC6841d));
                    } catch (Throwable th) {
                        queue.offer(th);
                        if (atomicInteger.decrementAndGet() == 0) {
                            if (queue.isEmpty()) {
                                interfaceC6841d.onCompleted();
                            } else {
                                interfaceC6841d.onError(C6981h.m23383g(queue));
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th2) {
                    queue.offer(th2);
                    if (atomicInteger.decrementAndGet() == 0) {
                        if (queue.isEmpty()) {
                            interfaceC6841d.onCompleted();
                        } else {
                            interfaceC6841d.onError(C6981h.m23383g(queue));
                        }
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
