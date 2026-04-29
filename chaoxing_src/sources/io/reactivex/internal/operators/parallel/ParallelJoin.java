package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import t40.InterfaceC40190n;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParallelJoin<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final AbstractC40645a<? extends T> f131642a;

    /* renamed from: b */
    public final int f131643b;

    /* renamed from: c */
    public final boolean f131644c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = 8410034718427740355L;
        final int limit;
        final JoinSubscriptionBase<T> parent;
        final int prefetch;
        long produced;
        volatile InterfaceC40190n<T> queue;

        public InterfaceC40190n<T> getQueue() {
            InterfaceC40190n<T> interfaceC40190n = this.queue;
            if (interfaceC40190n != null) {
                return interfaceC40190n;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.prefetch);
            this.queue = spscArrayQueue;
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.parent.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.parent.onNext(this, t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            SubscriptionHelper.setOnce(this, subscription, this.prefetch);
        }

        public void request(long j11) {
            long j12 = this.produced + j11;
            if (j12 < this.limit) {
                this.produced = j12;
            } else {
                this.produced = 0L;
                get().request(j12);
            }
        }

        public void requestOne() {
            long j11 = this.produced + 1;
            if (j11 != this.limit) {
                this.produced = j11;
            } else {
                this.produced = 0L;
                get().request(j11);
            }
        }

        public JoinInnerSubscriber(JoinSubscriptionBase<T> joinSubscriptionBase, int i11) {
            this.parent = joinSubscriptionBase;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
        }

        public boolean cancel() {
            return SubscriptionHelper.cancel(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
        private static final long serialVersionUID = 6312374661811000451L;

        /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
        
            r16 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
        
            if (r13 == false) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            if (r15 == false) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        
            if (r15 == false) goto L90;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            boolean z11;
            long j11;
            T tPoll;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = this.subscribers;
            int length = joinInnerSubscriberArr.length;
            Subscriber<? super T> subscriber = this.downstream;
            int i11 = 1;
            while (true) {
                long j12 = this.requested.get();
                long j13 = 0;
                while (true) {
                    z11 = false;
                    if (j13 == j12) {
                        j11 = 0;
                        break;
                    }
                    if (!this.cancelled) {
                        Throwable th2 = this.errors.get();
                        if (th2 == null) {
                            boolean z12 = this.done.get() == 0;
                            int i12 = 0;
                            boolean z13 = true;
                            while (true) {
                                if (i12 >= joinInnerSubscriberArr.length) {
                                    break;
                                }
                                JoinInnerSubscriber<T> joinInnerSubscriber = joinInnerSubscriberArr[i12];
                                j11 = 0;
                                InterfaceC40190n<T> interfaceC40190n = joinInnerSubscriber.queue;
                                if (interfaceC40190n != null && (tPoll = interfaceC40190n.poll()) != null) {
                                    subscriber.onNext(tPoll);
                                    joinInnerSubscriber.requestOne();
                                    j13++;
                                    if (j13 == j12) {
                                        break;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                i12++;
                            }
                        } else {
                            cleanup();
                            subscriber.onError(th2);
                            return;
                        }
                    } else {
                        cleanup();
                        return;
                    }
                }
                if (j13 == j12) {
                    if (this.cancelled) {
                        cleanup();
                        return;
                    }
                    Throwable th3 = this.errors.get();
                    if (th3 != null) {
                        cleanup();
                        subscriber.onError(th3);
                        return;
                    }
                    boolean z14 = this.done.get() == 0;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length) {
                            InterfaceC40190n<T> interfaceC40190n2 = joinInnerSubscriberArr[i13].queue;
                            if (interfaceC40190n2 != null && !interfaceC40190n2.isEmpty()) {
                                break;
                            } else {
                                i13++;
                            }
                        } else {
                            z11 = true;
                            break;
                        }
                    }
                    if (z14 && z11) {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j13 != j11 && j12 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j13);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i11 && (iAddAndGet = addAndGet(-i11)) == 0) {
                    return;
                } else {
                    i11 = iAddAndGet;
                }
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onComplete() {
            this.done.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onError(Throwable th2) {
            if (this.errors.compareAndSet(null, th2)) {
                cancelAll();
                drain();
            } else if (th2 != this.errors.get()) {
                C41128a.m166350Y(th2);
            }
        }

        public JoinSubscription(Subscriber<? super T> subscriber, int i11, int i12) {
            super(subscriber, i11, i12);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onNext(JoinInnerSubscriber<T> joinInnerSubscriber, T t11) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(t11);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    joinInnerSubscriber.request(1L);
                } else if (!joinInnerSubscriber.getQueue().offer(t11)) {
                    cancelAll();
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    if (this.errors.compareAndSet(null, missingBackpressureException)) {
                        this.downstream.onError(missingBackpressureException);
                        return;
                    } else {
                        C41128a.m166350Y(missingBackpressureException);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!joinInnerSubscriber.getQueue().offer(t11)) {
                cancelAll();
                onError(new MissingBackpressureException("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription {
        private static final long serialVersionUID = 3100232009247827843L;
        volatile boolean cancelled;
        final Subscriber<? super T> downstream;
        final JoinInnerSubscriber<T>[] subscribers;
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicLong requested = new AtomicLong();
        final AtomicInteger done = new AtomicInteger();

        public abstract void drain();

        public abstract void onComplete();

        public abstract void onError(Throwable th2);

        public abstract void onNext(JoinInnerSubscriber<T> joinInnerSubscriber, T t11);

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                cleanup();
            }
        }

        public void cancelAll() {
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.subscribers) {
                joinInnerSubscriber.cancel();
            }
        }

        public void cleanup() {
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.subscribers) {
                joinInnerSubscriber.queue = null;
            }
        }

        public JoinSubscriptionBase(Subscriber<? super T> subscriber, int i11, int i12) {
            this.downstream = subscriber;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = new JoinInnerSubscriber[i11];
            for (int i13 = 0; i13 < i11; i13++) {
                joinInnerSubscriberArr[i13] = new JoinInnerSubscriber<>(this, i12);
            }
            this.subscribers = joinInnerSubscriberArr;
            this.done.lazySet(i11);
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
    public static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
        private static final long serialVersionUID = -5737965195918321883L;

        /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
        
            r16 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        
            if (r13 == false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        
            if (r15 == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            if (r18.errors.get() == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
        
            r3.onError(r18.errors.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0066, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0069, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
        
            if (r15 == false) goto L87;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drainLoop() {
            boolean z11;
            long j11;
            T tPoll;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = this.subscribers;
            int length = joinInnerSubscriberArr.length;
            Subscriber<? super T> subscriber = this.downstream;
            int i11 = 1;
            while (true) {
                long j12 = this.requested.get();
                long j13 = 0;
                while (true) {
                    z11 = false;
                    if (j13 == j12) {
                        j11 = 0;
                        break;
                    }
                    if (!this.cancelled) {
                        boolean z12 = this.done.get() == 0;
                        int i12 = 0;
                        boolean z13 = true;
                        while (true) {
                            if (i12 >= length) {
                                break;
                            }
                            JoinInnerSubscriber<T> joinInnerSubscriber = joinInnerSubscriberArr[i12];
                            j11 = 0;
                            InterfaceC40190n<T> interfaceC40190n = joinInnerSubscriber.queue;
                            if (interfaceC40190n != null && (tPoll = interfaceC40190n.poll()) != null) {
                                subscriber.onNext(tPoll);
                                joinInnerSubscriber.requestOne();
                                j13++;
                                if (j13 == j12) {
                                    break;
                                } else {
                                    z13 = false;
                                }
                            }
                            i12++;
                        }
                    } else {
                        cleanup();
                        return;
                    }
                }
                if (j13 == j12) {
                    if (this.cancelled) {
                        cleanup();
                        return;
                    }
                    boolean z14 = this.done.get() == 0;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length) {
                            InterfaceC40190n<T> interfaceC40190n2 = joinInnerSubscriberArr[i13].queue;
                            if (interfaceC40190n2 != null && !interfaceC40190n2.isEmpty()) {
                                break;
                            } else {
                                i13++;
                            }
                        } else {
                            z11 = true;
                            break;
                        }
                    }
                    if (z14 && z11) {
                        if (this.errors.get() != null) {
                            subscriber.onError(this.errors.terminate());
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j13 != j11 && j12 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j13);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i11 && (iAddAndGet = addAndGet(-i11)) == 0) {
                    return;
                } else {
                    i11 = iAddAndGet;
                }
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onComplete() {
            this.done.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onError(Throwable th2) {
            this.errors.addThrowable(th2);
            this.done.decrementAndGet();
            drain();
        }

        public JoinSubscriptionDelayError(Subscriber<? super T> subscriber, int i11, int i12) {
            super(subscriber, i11, i12);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            drainLoop();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public void onNext(JoinInnerSubscriber<T> joinInnerSubscriber, T t11) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(t11);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    joinInnerSubscriber.request(1L);
                } else if (!joinInnerSubscriber.getQueue().offer(t11)) {
                    joinInnerSubscriber.cancel();
                    this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                    this.done.decrementAndGet();
                    drainLoop();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                if (!joinInnerSubscriber.getQueue().offer(t11) && joinInnerSubscriber.cancel()) {
                    this.errors.addThrowable(new MissingBackpressureException("Queue full?!"));
                    this.done.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        JoinSubscriptionBase joinSubscriptionDelayError = this.f131644c ? new JoinSubscriptionDelayError(subscriber, this.f131642a.mo138371F(), this.f131643b) : new JoinSubscription(subscriber, this.f131642a.mo138371F(), this.f131643b);
        subscriber.onSubscribe(joinSubscriptionDelayError);
        this.f131642a.mo138372Q(joinSubscriptionDelayError.subscribers);
    }

    public ParallelJoin(AbstractC40645a<? extends T> abstractC40645a, int i11, boolean z11) {
        this.f131642a = abstractC40645a;
        this.f131643b = i11;
        this.f131644c = z11;
    }
}
