package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final long f130206b;

    /* renamed from: c */
    public final InterfaceC39426a f130207c;

    /* renamed from: d */
    public final BackpressureOverflowStrategy f130208d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = 3240706908776709697L;
        final long bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final Subscriber<? super T> downstream;
        Throwable error;
        final InterfaceC39426a onOverflow;
        final BackpressureOverflowStrategy strategy;
        Subscription upstream;
        final AtomicLong requested = new AtomicLong();
        final Deque<T> deque = new ArrayDeque();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                clear(this.deque);
            }
        }

        public void clear(Deque<T> deque) {
            synchronized (deque) {
                deque.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.done) {
                C41128a.m166350Y(th2);
                return;
            }
            this.error = th2;
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            boolean z11;
            boolean z12;
            if (this.done) {
                return;
            }
            Deque<T> deque = this.deque;
            synchronized (deque) {
                try {
                    z11 = false;
                    if (deque.size() == this.bufferSize) {
                        int i11 = C34465a.f130209a[this.strategy.ordinal()];
                        z12 = true;
                        if (i11 == 1) {
                            deque.pollLast();
                            deque.offer(t11);
                        } else if (i11 == 2) {
                            deque.poll();
                            deque.offer(t11);
                        }
                        z12 = false;
                        z11 = true;
                    } else {
                        deque.offer(t11);
                        z12 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z11) {
                if (!z12) {
                    drain();
                    return;
                } else {
                    this.upstream.cancel();
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            InterfaceC39426a interfaceC39426a = this.onOverflow;
            if (interfaceC39426a != null) {
                try {
                    interfaceC39426a.run();
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    this.upstream.cancel();
                    onError(th3);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public OnBackpressureBufferStrategySubscriber(Subscriber<? super T> subscriber, InterfaceC39426a interfaceC39426a, BackpressureOverflowStrategy backpressureOverflowStrategy, long j11) {
            this.downstream = subscriber;
            this.onOverflow = interfaceC39426a;
            this.strategy = backpressureOverflowStrategy;
            this.bufferSize = j11;
        }

        public void drain() {
            boolean zIsEmpty;
            T tPoll;
            boolean z11;
            if (getAndIncrement() == 0) {
                Deque<T> deque = this.deque;
                Subscriber<? super T> subscriber = this.downstream;
                int iAddAndGet = 1;
                do {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (j12 != j11) {
                        if (this.cancelled) {
                            clear(deque);
                            return;
                        }
                        boolean z12 = this.done;
                        synchronized (deque) {
                            tPoll = deque.poll();
                        }
                        if (tPoll == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z12) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                clear(deque);
                                subscriber.onError(th2);
                                return;
                            } else if (z11) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                        if (z11) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j12++;
                    }
                    if (j12 == j11) {
                        if (this.cancelled) {
                            clear(deque);
                            return;
                        }
                        boolean z13 = this.done;
                        synchronized (deque) {
                            zIsEmpty = deque.isEmpty();
                        }
                        if (z13) {
                            Throwable th3 = this.error;
                            if (th3 != null) {
                                clear(deque);
                                subscriber.onError(th3);
                                return;
                            } else if (zIsEmpty) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                    }
                    if (j12 != 0) {
                        C34806b.m138458e(this.requested, j12);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy$a */
    public static /* synthetic */ class C34465a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f130209a;

        static {
            int[] iArr = new int[BackpressureOverflowStrategy.values().length];
            f130209a = iArr;
            try {
                iArr[BackpressureOverflowStrategy.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f130209a[BackpressureOverflowStrategy.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new OnBackpressureBufferStrategySubscriber(subscriber, this.f130207c, this.f130208d, this.f130206b));
    }

    public FlowableOnBackpressureBufferStrategy(AbstractC34821j<T> abstractC34821j, long j11, InterfaceC39426a interfaceC39426a, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        super(abstractC34821j);
        this.f130206b = j11;
        this.f130207c = interfaceC39426a;
        this.f130208d = backpressureOverflowStrategy;
    }
}
