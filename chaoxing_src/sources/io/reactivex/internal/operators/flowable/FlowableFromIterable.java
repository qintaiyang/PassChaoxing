package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import p40.InterfaceC38910f;
import t40.InterfaceC40177a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableFromIterable<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Iterable<? extends T> f130148a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        volatile boolean cancelled;

        /* renamed from: it */
        Iterator<? extends T> f130149it;
        boolean once;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        @Override // t40.InterfaceC40191o
        public final void clear() {
            this.f130149it = null;
        }

        public abstract void fastPath();

        public abstract void slowPath(long j11);

        @Override // t40.InterfaceC40191o
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f130149it;
            return it == null || !it.hasNext();
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public final T poll() {
            Iterator<? extends T> it = this.f130149it;
            if (it == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it.hasNext()) {
                return null;
            }
            return (T) C34394a.m138170g(this.f130149it.next(), "Iterator.next() returned a null value");
        }

        @Override // t40.InterfaceC40187k
        public final int requestFusion(int i11) {
            return i11 & 1;
        }

        public BaseRangeSubscription(Iterator<? extends T> it) {
            this.f130149it = it;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            if (SubscriptionHelper.validate(j11) && C34806b.m138454a(this, j11) == 0) {
                if (j11 == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final InterfaceC40177a<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() {
            Iterator<? extends T> it = this.f130149it;
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        interfaceC40177a.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    interfaceC40177a.tryOnNext(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.cancelled) {
                                return;
                            }
                            interfaceC40177a.onComplete();
                            return;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        interfaceC40177a.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    interfaceC40177a.onError(th3);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x005c, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            Iterator<? extends T> it = this.f130149it;
            InterfaceC40177a<? super T> interfaceC40177a = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11) {
                        j11 = get();
                        if (j12 == j11) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.cancelled) {
                                return;
                            }
                            if (next == null) {
                                interfaceC40177a.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zTryOnNext = interfaceC40177a.tryOnNext(next);
                            if (this.cancelled) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    interfaceC40177a.onComplete();
                                    return;
                                } else if (zTryOnNext) {
                                    j12++;
                                }
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                interfaceC40177a.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            interfaceC40177a.onError(th3);
                            return;
                        }
                    }
                }
            } while (j11 != 0);
        }

        public IteratorConditionalSubscription(InterfaceC40177a<? super T> interfaceC40177a, Iterator<? extends T> it) {
            super(it);
            this.downstream = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        final Subscriber<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() {
            Iterator<? extends T> it = this.f130149it;
            Subscriber<? super T> subscriber = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        subscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    subscriber.onNext(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.cancelled) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th2) {
                        C34348a.m137958b(th2);
                        subscriber.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    subscriber.onError(th3);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            Iterator<? extends T> it = this.f130149it;
            Subscriber<? super T> subscriber = this.downstream;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j11) {
                        j11 = get();
                        if (j12 == j11) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.cancelled) {
                                return;
                            }
                            if (next == null) {
                                subscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            subscriber.onNext(next);
                            if (this.cancelled) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    subscriber.onComplete();
                                    return;
                                }
                                j12++;
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                subscriber.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            C34348a.m137958b(th3);
                            subscriber.onError(th3);
                            return;
                        }
                    }
                }
            } while (j11 != 0);
        }

        public IteratorSubscription(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
            super(it);
            this.downstream = subscriber;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            m138201g(subscriber, this.f130148a.iterator());
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.f130148a = iterable;
    }

    /* renamed from: g */
    public static <T> void m138201g(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.complete(subscriber);
            } else if (subscriber instanceof InterfaceC40177a) {
                subscriber.onSubscribe(new IteratorConditionalSubscription((InterfaceC40177a) subscriber, it));
            } else {
                subscriber.onSubscribe(new IteratorSubscription(subscriber, it));
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }
}
