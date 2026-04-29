package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.internal.subscriptions.SequentialSubscription;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CompletableOnSubscribeConcatIterable implements C39622b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C39622b> f144075a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatInnerSubscriber extends AtomicInteger implements InterfaceC39624d {
        private static final long serialVersionUID = -7965400327305809232L;
        final InterfaceC39624d actual;

        /* renamed from: sd */
        final SequentialSubscription f144076sd = new SequentialSubscription();
        final Iterator<? extends C39622b> sources;

        public void next() {
            if (!this.f144076sd.isUnsubscribed() && getAndIncrement() == 0) {
                Iterator<? extends C39622b> it = this.sources;
                while (!this.f144076sd.isUnsubscribed()) {
                    try {
                        if (!it.hasNext()) {
                            this.actual.onCompleted();
                            return;
                        }
                        try {
                            C39622b next = it.next();
                            if (next == null) {
                                this.actual.onError(new NullPointerException("The completable returned is null"));
                                return;
                            } else {
                                next.m160911G0(this);
                                if (decrementAndGet() == 0) {
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            this.actual.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        this.actual.onError(th3);
                        return;
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.actual.onError(th2);
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144076sd.replace(interfaceC39924m);
        }

        public ConcatInnerSubscriber(InterfaceC39624d interfaceC39624d, Iterator<? extends C39622b> it) {
            this.actual = interfaceC39624d;
            this.sources = it;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            next();
        }
    }

    public CompletableOnSubscribeConcatIterable(Iterable<? extends C39622b> iterable) {
        this.f144075a = iterable;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161586f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161586f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Iterator<? extends C39622b> it = this.f144075a.iterator();
            if (it == null) {
                interfaceC39624d.onSubscribe(C39950e.m162414e());
                interfaceC39624d.onError(new NullPointerException("The iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ConcatInnerSubscriber concatInnerSubscriber = new ConcatInnerSubscriber(interfaceC39624d, it);
                interfaceC39624d.onSubscribe(concatInnerSubscriber.f144076sd);
                concatInnerSubscriber.next();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th2) {
            interfaceC39624d.onSubscribe(C39950e.m162414e());
            interfaceC39624d.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
