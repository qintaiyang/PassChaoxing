package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableScanSeed<T, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39428c<R, ? super T, R> f130286b;

    /* renamed from: c */
    public final Callable<R> f130287c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = -1776795561228106469L;
        final InterfaceC39428c<R, ? super T, R> accumulator;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        Throwable error;
        final int limit;
        final int prefetch;
        final InterfaceC40190n<R> queue;
        final AtomicLong requested;
        Subscription upstream;
        R value;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.downstream;
            InterfaceC40190n<R> interfaceC40190n = this.queue;
            int i11 = this.limit;
            int i12 = this.consumed;
            int iAddAndGet = 1;
            do {
                long j11 = this.requested.get();
                long j12 = 0;
                while (j12 != j11) {
                    if (this.cancelled) {
                        interfaceC40190n.clear();
                        return;
                    }
                    boolean z11 = this.done;
                    if (z11 && (th2 = this.error) != null) {
                        interfaceC40190n.clear();
                        subscriber.onError(th2);
                        return;
                    }
                    R rPoll = interfaceC40190n.poll();
                    boolean z12 = rPoll == null;
                    if (z11 && z12) {
                        subscriber.onComplete();
                        return;
                    }
                    if (z12) {
                        break;
                    }
                    subscriber.onNext(rPoll);
                    j12++;
                    i12++;
                    if (i12 == i11) {
                        this.upstream.request(i11);
                        i12 = 0;
                    }
                }
                if (j12 == j11 && this.done) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        interfaceC40190n.clear();
                        subscriber.onError(th3);
                        return;
                    } else if (interfaceC40190n.isEmpty()) {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j12 != 0) {
                    C34806b.m138458e(this.requested, j12);
                }
                this.consumed = i12;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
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
            if (this.done) {
                return;
            }
            try {
                R r11 = (R) C34394a.m138170g(this.accumulator.apply(this.value, t11), "The accumulator returned a null value");
                this.value = r11;
                this.queue.offer(r11);
                drain();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch - 1);
            }
        }

        public ScanSeedSubscriber(Subscriber<? super R> subscriber, InterfaceC39428c<R, ? super T, R> interfaceC39428c, R r11, int i11) {
            this.downstream = subscriber;
            this.accumulator = interfaceC39428c;
            this.value = r11;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i11);
            this.queue = spscArrayQueue;
            spscArrayQueue.offer(r11);
            this.requested = new AtomicLong();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        try {
            this.f130373a.subscribe((InterfaceC34831o) new ScanSeedSubscriber(subscriber, this.f130286b, C34394a.m138170g(this.f130287c.call(), "The seed supplied is null"), AbstractC34821j.bufferSize()));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptySubscription.error(th2, subscriber);
        }
    }

    public FlowableScanSeed(AbstractC34821j<T> abstractC34821j, Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        super(abstractC34821j);
        this.f130286b = interfaceC39428c;
        this.f130287c = callable;
    }
}
