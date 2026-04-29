package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39429d;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableSequenceEqual<T> extends AbstractC34821j<Boolean> {

    /* renamed from: a */
    public final Publisher<? extends T> f130288a;

    /* renamed from: b */
    public final Publisher<? extends T> f130289b;

    /* renamed from: c */
    public final InterfaceC39429d<? super T, ? super T> f130290c;

    /* renamed from: d */
    public final int f130291d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements InterfaceC34477a {
        private static final long serialVersionUID = -6178010334400373240L;
        final InterfaceC39429d<? super T, ? super T> comparer;
        final AtomicThrowable error;
        final EqualSubscriber<T> first;
        final EqualSubscriber<T> second;

        /* renamed from: v1 */
        T f130292v1;

        /* renamed from: v2 */
        T f130293v2;
        final AtomicInteger wip;

        public void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.InterfaceC34477a
        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                InterfaceC40191o<T> interfaceC40191o = this.first.queue;
                InterfaceC40191o<T> interfaceC40191o2 = this.second.queue;
                if (interfaceC40191o != null && interfaceC40191o2 != null) {
                    while (!isCancelled()) {
                        if (this.error.get() != null) {
                            cancelAndClear();
                            this.downstream.onError(this.error.terminate());
                            return;
                        }
                        boolean z11 = this.first.done;
                        T tPoll = this.f130292v1;
                        if (tPoll == null) {
                            try {
                                tPoll = interfaceC40191o.poll();
                                this.f130292v1 = tPoll;
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                cancelAndClear();
                                this.error.addThrowable(th2);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                        boolean z12 = tPoll == null;
                        boolean z13 = this.second.done;
                        T tPoll2 = this.f130293v2;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = interfaceC40191o2.poll();
                                this.f130293v2 = tPoll2;
                            } catch (Throwable th3) {
                                C34348a.m137958b(th3);
                                cancelAndClear();
                                this.error.addThrowable(th3);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                        boolean z14 = tPoll2 == null;
                        if (z11 && z13 && z12 && z14) {
                            complete(Boolean.TRUE);
                            return;
                        }
                        if (z11 && z13 && z12 != z14) {
                            cancelAndClear();
                            complete(Boolean.FALSE);
                            return;
                        }
                        if (!z12 && !z14) {
                            try {
                                if (!this.comparer.test(tPoll, tPoll2)) {
                                    cancelAndClear();
                                    complete(Boolean.FALSE);
                                    return;
                                } else {
                                    this.f130292v1 = null;
                                    this.f130293v2 = null;
                                    this.first.request();
                                    this.second.request();
                                }
                            } catch (Throwable th4) {
                                C34348a.m137958b(th4);
                                cancelAndClear();
                                this.error.addThrowable(th4);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                    }
                    this.first.clear();
                    this.second.clear();
                    return;
                }
                if (isCancelled()) {
                    this.first.clear();
                    this.second.clear();
                    return;
                } else if (this.error.get() != null) {
                    cancelAndClear();
                    this.downstream.onError(this.error.terminate());
                    return;
                }
                iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.InterfaceC34477a
        public void innerError(Throwable th2) {
            if (this.error.addThrowable(th2)) {
                drain();
            } else {
                C41128a.m166350Y(th2);
            }
        }

        public void subscribe(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
            publisher.subscribe(this.first);
            publisher2.subscribe(this.second);
        }

        public EqualCoordinator(Subscriber<? super Boolean> subscriber, int i11, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
            super(subscriber);
            this.comparer = interfaceC39429d;
            this.wip = new AtomicInteger();
            this.first = new EqualSubscriber<>(this, i11);
            this.second = new EqualSubscriber<>(this, i11);
            this.error = new AtomicThrowable();
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.first.cancel();
            this.second.cancel();
            if (this.wip.getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        volatile boolean done;
        final int limit;
        final InterfaceC34477a parent;
        final int prefetch;
        long produced;
        volatile InterfaceC40191o<T> queue;
        int sourceMode;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        public void clear() {
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            if (interfaceC40191o != null) {
                interfaceC40191o.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.innerError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.sourceMode != 0 || this.queue.offer(t11)) {
                this.parent.drain();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        public void request() {
            if (this.sourceMode != 1) {
                long j11 = this.produced + 1;
                if (j11 < this.limit) {
                    this.produced = j11;
                } else {
                    this.produced = 0L;
                    get().request(j11);
                }
            }
        }

        public EqualSubscriber(InterfaceC34477a interfaceC34477a, int i11) {
            this.parent = interfaceC34477a;
            this.limit = i11 - (i11 >> 2);
            this.prefetch = i11;
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription)) {
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                subscription.request(this.prefetch);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableSequenceEqual$a */
    public interface InterfaceC34477a {
        void drain();

        void innerError(Throwable th2);
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super Boolean> subscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(subscriber, this.f130291d, this.f130290c);
        subscriber.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f130288a, this.f130289b);
    }

    public FlowableSequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        this.f130288a = publisher;
        this.f130289b = publisher2;
        this.f130290c = interfaceC39429d;
        this.f130291d = i11;
    }
}
