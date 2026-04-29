package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFromIterable<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final Iterable<? extends T> f144133a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IterableProducer<T> extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = -8730475647105475802L;

        /* renamed from: it */
        private final Iterator<? extends T> f144134it;

        /* renamed from: o */
        private final AbstractC39923l<? super T> f144135o;

        public void fastPath() {
            AbstractC39923l<? super T> abstractC39923l = this.f144135o;
            Iterator<? extends T> it = this.f144134it;
            while (!abstractC39923l.isUnsubscribed()) {
                try {
                    abstractC39923l.onNext(it.next());
                    if (abstractC39923l.isUnsubscribed()) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (abstractC39923l.isUnsubscribed()) {
                                return;
                            }
                            abstractC39923l.onCompleted();
                            return;
                        }
                    } catch (Throwable th2) {
                        C39630a.m161403f(th2, abstractC39923l);
                        return;
                    }
                } catch (Throwable th3) {
                    C39630a.m161403f(th3, abstractC39923l);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
        
            r9 = p933rx.internal.operators.C39729a.m161746i(r8, r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            AbstractC39923l<? super T> abstractC39923l = this.f144135o;
            Iterator<? extends T> it = this.f144134it;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11) {
                        j11 = get();
                        if (j12 == j11) {
                            break;
                        }
                    } else {
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        try {
                            abstractC39923l.onNext(it.next());
                            if (abstractC39923l.isUnsubscribed()) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (abstractC39923l.isUnsubscribed()) {
                                        return;
                                    }
                                    abstractC39923l.onCompleted();
                                    return;
                                }
                                j12++;
                            } catch (Throwable th2) {
                                C39630a.m161403f(th2, abstractC39923l);
                                return;
                            }
                        } catch (Throwable th3) {
                            C39630a.m161403f(th3, abstractC39923l);
                            return;
                        }
                    }
                }
            } while (j11 != 0);
        }

        public IterableProducer(AbstractC39923l<? super T> abstractC39923l, Iterator<? extends T> it) {
            this.f144135o = abstractC39923l;
            this.f144134it = it;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (get() != Long.MAX_VALUE) {
                if (j11 == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                    fastPath();
                } else if (j11 > 0 && C39729a.m161739b(this, j11) == 0) {
                    slowPath(j11);
                }
            }
        }
    }

    public OnSubscribeFromIterable(Iterable<? extends T> iterable) {
        if (iterable != null) {
            this.f144133a = iterable;
            return;
        }
        throw new NullPointerException("iterable must not be null");
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161626f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161626f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Iterator<? extends T> it = this.f144133a.iterator();
            boolean zHasNext = it.hasNext();
            if (!abstractC39923l.isUnsubscribed()) {
                if (!zHasNext) {
                    abstractC39923l.onCompleted();
                } else {
                    abstractC39923l.setProducer(new IterableProducer(abstractC39923l, it));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
