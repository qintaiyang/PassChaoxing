package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32497o;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.internal.util.atomic.C39904c;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39779k implements C39622b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C39622b> f144749a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k$a */
    public class a implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144750a;

        /* renamed from: b */
        public final /* synthetic */ Queue f144751b;

        /* renamed from: c */
        public final /* synthetic */ AtomicInteger f144752c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC39624d f144753d;

        public a(C39947b c39947b, Queue queue, AtomicInteger atomicInteger, InterfaceC39624d interfaceC39624d) {
            this.f144750a = c39947b;
            this.f144751b = queue;
            this.f144752c = atomicInteger;
            this.f144753d = interfaceC39624d;
        }

        /* renamed from: a */
        public void m161878a() {
            if (this.f144752c.decrementAndGet() == 0) {
                if (this.f144751b.isEmpty()) {
                    this.f144753d.onCompleted();
                } else {
                    this.f144753d.onError(C39764h.m161829g(this.f144751b));
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f144751b.offer(th2);
            m161878a();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144750a.m162401a(interfaceC39924m);
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            m161878a();
        }
    }

    public C39779k(Iterable<? extends C39622b> iterable) {
        this.f144749a = iterable;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161877f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161877f(InterfaceC39624d interfaceC39624d) {
        Queue c39904c;
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        interfaceC39624d.onSubscribe(c39947b);
        try {
            Iterator<? extends C39622b> it = this.f144749a.iterator();
            if (it == null) {
                interfaceC39624d.onError(new NullPointerException("The source iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(1);
            if (C32496n0.m132333f()) {
                c39904c = new C32497o();
            } else {
                c39904c = new C39904c();
            }
            Queue queue = c39904c;
            while (!c39947b.isUnsubscribed()) {
                try {
                    if (!it.hasNext()) {
                        if (atomicInteger.decrementAndGet() == 0) {
                            if (queue.isEmpty()) {
                                interfaceC39624d.onCompleted();
                            } else {
                                interfaceC39624d.onError(C39764h.m161829g(queue));
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (c39947b.isUnsubscribed()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        C39622b next = it.next();
                        if (c39947b.isUnsubscribed()) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (next == null) {
                            queue.offer(new NullPointerException("A completable source is null"));
                            if (atomicInteger.decrementAndGet() == 0) {
                                if (queue.isEmpty()) {
                                    interfaceC39624d.onCompleted();
                                } else {
                                    interfaceC39624d.onError(C39764h.m161829g(queue));
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        next.m160911G0(new a(c39947b, queue, atomicInteger, interfaceC39624d));
                    } catch (Throwable th2) {
                        queue.offer(th2);
                        if (atomicInteger.decrementAndGet() == 0) {
                            if (queue.isEmpty()) {
                                interfaceC39624d.onCompleted();
                            } else {
                                interfaceC39624d.onError(C39764h.m161829g(queue));
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th3) {
                    queue.offer(th3);
                    if (atomicInteger.decrementAndGet() == 0) {
                        if (queue.isEmpty()) {
                            interfaceC39624d.onCompleted();
                        } else {
                            interfaceC39624d.onError(C39764h.m161829g(queue));
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th4) {
            interfaceC39624d.onError(th4);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
