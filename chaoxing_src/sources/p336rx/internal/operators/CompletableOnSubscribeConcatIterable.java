package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.internal.subscriptions.SequentialSubscription;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcatIterable implements C6839b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C6839b> f20851a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC6841d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC6841d actual;

        /* renamed from: sd */
        final SequentialSubscription f20852sd = new SequentialSubscription();
        final Iterator<? extends C6839b> sources;

        public void next() {
            if (!this.f20852sd.isUnsubscribed() && getAndIncrement() == 0) {
                Iterator<? extends C6839b> it = this.sources;
                while (!this.f20852sd.isUnsubscribed()) {
                    try {
                        if (!it.hasNext()) {
                            this.actual.onCompleted();
                            return;
                        }
                        try {
                            C6839b next = it.next();
                            if (next == null) {
                                this.actual.onError(new NullPointerException("The completable returned is null"));
                                return;
                            } else {
                                next.m22465G0(this);
                                if (decrementAndGet() == 0) {
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            this.actual.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        this.actual.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20852sd.replace(interfaceC7141m);
        }

        public ConcatInnerSubscriber(InterfaceC6841d interfaceC6841d, Iterator<? extends C6839b> it) {
            this.actual = interfaceC6841d;
            this.sources = it;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            next();
        }
    }

    public CompletableOnSubscribeConcatIterable(Iterable<? extends C6839b> iterable) {
        this.f20851a = iterable;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23140f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23140f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Iterator<? extends C6839b> it = this.f20851a.iterator();
            if (it == null) {
                interfaceC6841d.onSubscribe(C7167e.m23968e());
                interfaceC6841d.onError(new NullPointerException("The iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ConcatInnerSubscriber concatInnerSubscriber = new ConcatInnerSubscriber(interfaceC6841d, it);
                interfaceC6841d.onSubscribe(concatInnerSubscriber.f20852sd);
                concatInnerSubscriber.next();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th) {
            interfaceC6841d.onSubscribe(C7167e.m23968e());
            interfaceC6841d.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
