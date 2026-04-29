package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p001a0.AbstractC0000a;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableMergeWithMaybe<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC34879w<? extends T> f130197b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MergeWithObserver<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
        static final int OTHER_STATE_HAS_VALUE = 1;
        private static final long serialVersionUID = -4592979584110982903L;
        volatile boolean cancelled;
        int consumed;
        final Subscriber<? super T> downstream;
        long emitted;
        final int limit;
        volatile boolean mainDone;
        volatile int otherState;
        final int prefetch;
        volatile InterfaceC40190n<T> queue;
        T singleItem;
        final AtomicReference<Subscription> mainSubscription = new AtomicReference<>();
        final OtherObserver<T> otherObserver = new OtherObserver<>(this);
        final AtomicThrowable error = new AtomicThrowable();
        final AtomicLong requested = new AtomicLong();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class OtherObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<T> {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<T> parent;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.parent.otherComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.parent.otherError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(T t11) {
                this.parent.otherSuccess(t11);
            }

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.parent = mergeWithObserver;
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.setOnce(this, interfaceC34340b);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
            if (getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.mainDone = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (compareAndSet(0, 1)) {
                long j11 = this.emitted;
                if (this.requested.get() != j11) {
                    InterfaceC40190n<T> interfaceC40190n = this.queue;
                    if (interfaceC40190n == null || interfaceC40190n.isEmpty()) {
                        this.emitted = j11 + 1;
                        this.downstream.onNext(t11);
                        int i11 = this.consumed + 1;
                        if (i11 == this.limit) {
                            this.consumed = 0;
                            this.mainSubscription.get().request(i11);
                        } else {
                            this.consumed = i11;
                        }
                    } else {
                        interfaceC40190n.offer(t11);
                    }
                } else {
                    getOrCreateQueue().offer(t11);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                getOrCreateQueue().offer(t11);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void otherComplete() {
            this.otherState = 2;
            drain();
        }

        public void otherSuccess(T t11) {
            if (compareAndSet(0, 1)) {
                long j11 = this.emitted;
                if (this.requested.get() != j11) {
                    this.emitted = j11 + 1;
                    this.downstream.onNext(t11);
                    this.otherState = 2;
                } else {
                    this.singleItem = t11;
                    this.otherState = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.singleItem = t11;
                this.otherState = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public void drainLoop() {
            Subscriber<? super T> subscriber = this.downstream;
            long j11 = this.emitted;
            int i11 = this.consumed;
            int i12 = this.limit;
            int i13 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.requested.get();
                while (j11 != j12) {
                    if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    }
                    if (this.error.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        subscriber.onError(this.error.terminate());
                        return;
                    }
                    int i14 = this.otherState;
                    if (i14 == i13) {
                        T t11 = this.singleItem;
                        this.singleItem = null;
                        this.otherState = 2;
                        subscriber.onNext(t11);
                        j11++;
                    } else {
                        boolean z11 = this.mainDone;
                        InterfaceC40190n<T> interfaceC40190n = this.queue;
                        AbstractC0000a.b bVarPoll = interfaceC40190n != null ? interfaceC40190n.poll() : null;
                        boolean z12 = bVarPoll == null;
                        if (z11 && z12 && i14 == 2) {
                            this.queue = null;
                            subscriber.onComplete();
                            return;
                        } else {
                            if (z12) {
                                break;
                            }
                            subscriber.onNext(bVarPoll);
                            j11++;
                            i11++;
                            if (i11 == i12) {
                                this.mainSubscription.get().request(i12);
                                i11 = 0;
                            }
                            i13 = 1;
                        }
                    }
                }
                if (j11 == j12) {
                    if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    }
                    if (this.error.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        subscriber.onError(this.error.terminate());
                        return;
                    }
                    boolean z13 = this.mainDone;
                    InterfaceC40190n<T> interfaceC40190n2 = this.queue;
                    boolean z14 = interfaceC40190n2 == null || interfaceC40190n2.isEmpty();
                    if (z13 && z14 && this.otherState == 2) {
                        this.queue = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                this.emitted = j11;
                this.consumed = i11;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i13 = 1;
                }
            }
        }

        public InterfaceC40190n<T> getOrCreateQueue() {
            InterfaceC40190n<T> interfaceC40190n = this.queue;
            if (interfaceC40190n != null) {
                return interfaceC40190n;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(AbstractC34821j.bufferSize());
            this.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                DisposableHelper.dispose(this.otherObserver);
                drain();
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this.mainSubscription, subscription, this.prefetch);
        }

        public void otherError(Throwable th2) {
            if (!this.error.addThrowable(th2)) {
                C41128a.m166350Y(th2);
            } else {
                SubscriptionHelper.cancel(this.mainSubscription);
                drain();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            C34806b.m138454a(this.requested, j11);
            drain();
        }

        public MergeWithObserver(Subscriber<? super T> subscriber) {
            this.downstream = subscriber;
            int iBufferSize = AbstractC34821j.bufferSize();
            this.prefetch = iBufferSize;
            this.limit = iBufferSize - (iBufferSize >> 2);
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.onSubscribe(mergeWithObserver);
        this.f130373a.subscribe((InterfaceC34831o) mergeWithObserver);
        this.f130197b.subscribe(mergeWithObserver.otherObserver);
    }

    public FlowableMergeWithMaybe(AbstractC34821j<T> abstractC34821j, InterfaceC34879w<? extends T> interfaceC34879w) {
        super(abstractC34821j);
        this.f130197b = interfaceC34879w;
    }
}
