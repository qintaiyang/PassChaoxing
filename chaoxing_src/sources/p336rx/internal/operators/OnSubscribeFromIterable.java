package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFromIterable<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final Iterable<? extends T> f20909a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IterableProducer<T> extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = -8730475647105475802L;

        /* renamed from: it */
        private final Iterator<? extends T> f20910it;

        /* renamed from: o */
        private final AbstractC7140l<? super T> f20911o;

        public void fastPath() {
            AbstractC7140l<? super T> abstractC7140l = this.f20911o;
            Iterator<? extends T> it = this.f20910it;
            while (!abstractC7140l.isUnsubscribed()) {
                try {
                    abstractC7140l.onNext(it.next());
                    if (abstractC7140l.isUnsubscribed()) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (abstractC7140l.isUnsubscribed()) {
                                return;
                            }
                            abstractC7140l.onCompleted();
                            return;
                        }
                    } catch (Throwable th) {
                        C6847a.m22957f(th, abstractC7140l);
                        return;
                    }
                } catch (Throwable th2) {
                    C6847a.m22957f(th2, abstractC7140l);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
        
            r9 = p336rx.internal.operators.C6946a.m23300i(r8, r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j9) {
            AbstractC7140l<? super T> abstractC7140l = this.f20911o;
            Iterator<? extends T> it = this.f20910it;
            do {
                long j10 = 0;
                while (true) {
                    if (j10 == j9) {
                        j9 = get();
                        if (j10 == j9) {
                            break;
                        }
                    } else {
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        try {
                            abstractC7140l.onNext(it.next());
                            if (abstractC7140l.isUnsubscribed()) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (abstractC7140l.isUnsubscribed()) {
                                        return;
                                    }
                                    abstractC7140l.onCompleted();
                                    return;
                                }
                                j10++;
                            } catch (Throwable th) {
                                C6847a.m22957f(th, abstractC7140l);
                                return;
                            }
                        } catch (Throwable th2) {
                            C6847a.m22957f(th2, abstractC7140l);
                            return;
                        }
                    }
                }
            } while (j9 != 0);
        }

        public IterableProducer(AbstractC7140l<? super T> abstractC7140l, Iterator<? extends T> it) {
            this.f20911o = abstractC7140l;
            this.f20910it = it;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (get() != Long.MAX_VALUE) {
                if (j9 == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                    fastPath();
                } else if (j9 > 0 && C6946a.m23293b(this, j9) == 0) {
                    slowPath(j9);
                }
            }
        }
    }

    public OnSubscribeFromIterable(Iterable<? extends T> iterable) {
        if (iterable != null) {
            this.f20909a = iterable;
            return;
        }
        throw new NullPointerException("iterable must not be null");
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23180f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23180f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Iterator<? extends T> it = this.f20909a.iterator();
            boolean zHasNext = it.hasNext();
            if (!abstractC7140l.isUnsubscribed()) {
                if (!zHasNext) {
                    abstractC7140l.onCompleted();
                } else {
                    abstractC7140l.setProducer(new IterableProducer(abstractC7140l, it));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
