package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.C34772a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import r40.InterfaceC39426a;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final int f130202b;

    /* renamed from: c */
    public final boolean f130203c;

    /* renamed from: d */
    public final boolean f130204d;

    /* renamed from: e */
    public final InterfaceC39426a f130205e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -2514538129242366402L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        final Subscriber<? super T> downstream;
        Throwable error;
        final InterfaceC39426a onOverflow;
        boolean outputFused;
        final InterfaceC40190n<T> queue;
        final AtomicLong requested = new AtomicLong();
        Subscription upstream;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            if ((i11 & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<? super T> subscriber) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (this.delayError) {
                if (!z12) {
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th3 = this.error;
            if (th3 != null) {
                this.queue.clear();
                subscriber.onError(th3);
                return true;
            }
            if (!z12) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.queue.clear();
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.error = th2;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th2);
            } else {
                drain();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.queue.offer(t11)) {
                if (this.outputFused) {
                    this.downstream.onNext(null);
                    return;
                } else {
                    drain();
                    return;
                }
            }
            this.upstream.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.onOverflow.run();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                missingBackpressureException.initCause(th2);
            }
            onError(missingBackpressureException);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public T poll() throws Exception {
            return this.queue.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (this.outputFused || !SubscriptionHelper.validate(j11)) {
                return;
            }
            C34806b.m138454a(this.requested, j11);
            drain();
        }

        public BackpressureBufferSubscriber(Subscriber<? super T> subscriber, int i11, boolean z11, boolean z12, InterfaceC39426a interfaceC39426a) {
            InterfaceC40190n<T> spscArrayQueue;
            this.downstream = subscriber;
            this.onOverflow = interfaceC39426a;
            this.delayError = z12;
            if (z11) {
                spscArrayQueue = new C34772a<>(i11);
            } else {
                spscArrayQueue = new SpscArrayQueue<>(i11);
            }
            this.queue = spscArrayQueue;
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                InterfaceC40190n<T> interfaceC40190n = this.queue;
                Subscriber<? super T> subscriber = this.downstream;
                int iAddAndGet = 1;
                while (!checkTerminated(this.done, interfaceC40190n.isEmpty(), subscriber)) {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (j12 != j11) {
                        boolean z12 = this.done;
                        T tPoll = interfaceC40190n.poll();
                        if (tPoll == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!checkTerminated(z12, z11, subscriber)) {
                            if (z11) {
                                break;
                            }
                            subscriber.onNext(tPoll);
                            j12++;
                        } else {
                            return;
                        }
                    }
                    if (j12 != j11 || !checkTerminated(this.done, interfaceC40190n.isEmpty(), subscriber)) {
                        if (j12 != 0 && j11 != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j12);
                        }
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new BackpressureBufferSubscriber(subscriber, this.f130202b, this.f130203c, this.f130204d, this.f130205e));
    }

    public FlowableOnBackpressureBuffer(AbstractC34821j<T> abstractC34821j, int i11, boolean z11, boolean z12, InterfaceC39426a interfaceC39426a) {
        super(abstractC34821j);
        this.f130202b = i11;
        this.f130203c = z11;
        this.f130204d = z12;
        this.f130205e = interfaceC39426a;
    }
}
