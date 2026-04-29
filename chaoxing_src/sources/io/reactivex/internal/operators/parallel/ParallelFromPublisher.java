package io.reactivex.internal.operators.parallel;

import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import v40.AbstractC40645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelFromPublisher<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f131636a;

    /* renamed from: b */
    public final int f131637b;

    /* renamed from: c */
    public final int f131638c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ParallelDispatcher<T> extends AtomicInteger implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        volatile boolean cancelled;
        volatile boolean done;
        final long[] emissions;
        Throwable error;
        int index;
        final int limit;
        final int prefetch;
        int produced;
        InterfaceC40191o<T> queue;
        final AtomicLongArray requests;
        int sourceMode;
        final AtomicInteger subscriberCount = new AtomicInteger();
        final Subscriber<? super T>[] subscribers;
        Subscription upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.parallel.ParallelFromPublisher$ParallelDispatcher$a */
        public final class C34730a implements Subscription {

            /* renamed from: a */
            public final int f131639a;

            /* renamed from: b */
            public final int f131640b;

            public C34730a(int i11, int i12) {
                this.f131639a = i11;
                this.f131640b = i12;
            }

            @Override // org.reactivestreams.Subscription
            public void cancel() {
                if (ParallelDispatcher.this.requests.compareAndSet(this.f131639a + this.f131640b, 0L, 1L)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i11 = this.f131640b;
                    parallelDispatcher.cancel(i11 + i11);
                }
            }

            @Override // org.reactivestreams.Subscription
            public void request(long j11) {
                long j12;
                if (SubscriptionHelper.validate(j11)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.requests;
                    do {
                        j12 = atomicLongArray.get(this.f131639a);
                        if (j12 != Long.MAX_VALUE) {
                        } else {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f131639a, j12, C34806b.m138456c(j12, j11)));
                    if (ParallelDispatcher.this.subscriberCount.get() == this.f131640b) {
                        ParallelDispatcher.this.drain();
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        public void cancel(int i11) {
            if (this.requests.decrementAndGet(i11) == 0) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void drainAsync() {
            Throwable th2;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            Subscriber<? super T>[] subscriberArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i11 = this.index;
            int i12 = this.produced;
            int iAddAndGet = 1;
            while (true) {
                int i13 = 0;
                int i14 = 0;
                while (!this.cancelled) {
                    boolean z11 = this.done;
                    if (z11 && (th2 = this.error) != null) {
                        interfaceC40191o.clear();
                        int length2 = subscriberArr.length;
                        while (i13 < length2) {
                            subscriberArr[i13].onError(th2);
                            i13++;
                        }
                        return;
                    }
                    boolean zIsEmpty = interfaceC40191o.isEmpty();
                    if (z11 && zIsEmpty) {
                        int length3 = subscriberArr.length;
                        while (i13 < length3) {
                            subscriberArr[i13].onComplete();
                            i13++;
                        }
                        return;
                    }
                    if (!zIsEmpty) {
                        long j11 = atomicLongArray.get(i11);
                        long j12 = jArr[i11];
                        if (j11 == j12 || atomicLongArray.get(length + i11) != 0) {
                            i14++;
                        } else {
                            try {
                                T tPoll = interfaceC40191o.poll();
                                if (tPoll != null) {
                                    subscriberArr[i11].onNext(tPoll);
                                    jArr[i11] = j12 + 1;
                                    i12++;
                                    if (i12 == this.limit) {
                                        this.upstream.request(i12);
                                        i12 = 0;
                                    }
                                    i14 = 0;
                                }
                            } catch (Throwable th3) {
                                C34348a.m137958b(th3);
                                this.upstream.cancel();
                                int length4 = subscriberArr.length;
                                while (i13 < length4) {
                                    subscriberArr[i13].onError(th3);
                                    i13++;
                                }
                                return;
                            }
                        }
                        i11++;
                        if (i11 == length) {
                            i11 = 0;
                        }
                        if (i14 == length) {
                        }
                    }
                    int i15 = get();
                    if (i15 == iAddAndGet) {
                        this.index = i11;
                        this.produced = i12;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i15;
                    }
                }
                interfaceC40191o.clear();
                return;
            }
        }

        public void drainSync() {
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            Subscriber<? super T>[] subscriberArr = this.subscribers;
            AtomicLongArray atomicLongArray = this.requests;
            long[] jArr = this.emissions;
            int length = jArr.length;
            int i11 = this.index;
            int iAddAndGet = 1;
            while (true) {
                int i12 = 0;
                int i13 = 0;
                while (!this.cancelled) {
                    if (interfaceC40191o.isEmpty()) {
                        int length2 = subscriberArr.length;
                        while (i12 < length2) {
                            subscriberArr[i12].onComplete();
                            i12++;
                        }
                        return;
                    }
                    long j11 = atomicLongArray.get(i11);
                    long j12 = jArr[i11];
                    if (j11 == j12 || atomicLongArray.get(length + i11) != 0) {
                        i13++;
                    } else {
                        try {
                            T tPoll = interfaceC40191o.poll();
                            if (tPoll == null) {
                                int length3 = subscriberArr.length;
                                while (i12 < length3) {
                                    subscriberArr[i12].onComplete();
                                    i12++;
                                }
                                return;
                            }
                            subscriberArr[i11].onNext(tPoll);
                            jArr[i11] = j12 + 1;
                            i13 = 0;
                        } catch (Throwable th2) {
                            C34348a.m137958b(th2);
                            this.upstream.cancel();
                            int length4 = subscriberArr.length;
                            while (i12 < length4) {
                                subscriberArr[i12].onError(th2);
                                i12++;
                            }
                            return;
                        }
                    }
                    i11++;
                    if (i11 == length) {
                        i11 = 0;
                    }
                    if (i13 == length) {
                        int i14 = get();
                        if (i14 == iAddAndGet) {
                            this.index = i11;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i14;
                        }
                    }
                }
                interfaceC40191o.clear();
                return;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.sourceMode != 0 || this.queue.offer(t11)) {
                drain();
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("Queue is full?"));
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        setupSubscribers();
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        setupSubscribers();
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                setupSubscribers();
                subscription.request(this.prefetch);
            }
        }

        public void setupSubscribers() {
            Subscriber<? super T>[] subscriberArr = this.subscribers;
            int length = subscriberArr.length;
            int i11 = 0;
            while (i11 < length && !this.cancelled) {
                int i12 = i11 + 1;
                this.subscriberCount.lazySet(i12);
                subscriberArr[i11].onSubscribe(new C34730a(i11, length));
                i11 = i12;
            }
        }

        public ParallelDispatcher(Subscriber<? super T>[] subscriberArr, int i11) {
            this.subscribers = subscriberArr;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
            int length = subscriberArr.length;
            int i12 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i12 + 1);
            this.requests = atomicLongArray;
            atomicLongArray.lazySet(i12, length);
            this.emissions = new long[length];
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.sourceMode == 1) {
                drainSync();
            } else {
                drainAsync();
            }
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131637b;
    }

    public ParallelFromPublisher(Publisher<? extends T> publisher, int i11, int i12) {
        this.f131636a = publisher;
        this.f131637b = i11;
        this.f131638c = i12;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super T>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        this.f131636a.subscribe(new ParallelDispatcher(subscriberArr, this.f131638c));
    }
}
