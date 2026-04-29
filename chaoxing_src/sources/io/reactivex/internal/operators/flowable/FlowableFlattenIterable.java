package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import r40.InterfaceC39440o;
import t40.InterfaceC40188l;
import t40.InterfaceC40191o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractC34488a<T, R> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> f130145b;

    /* renamed from: c */
    public final int f130146c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements InterfaceC34831o<T> {
        private static final long serialVersionUID = -3096000382929934955L;
        volatile boolean cancelled;
        int consumed;
        Iterator<? extends R> current;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        int fusionMode;
        final int limit;
        final InterfaceC39440o<? super T, ? extends Iterable<? extends R>> mapper;
        final int prefetch;
        InterfaceC40191o<T> queue;
        Subscription upstream;
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        @Override // t40.InterfaceC40191o
        public void clear() {
            this.current = null;
            this.queue.clear();
        }

        @Override // t40.InterfaceC40187k
        public int requestFusion(int i11) {
            return ((i11 & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public boolean checkTerminated(boolean z11, boolean z12, Subscriber<?> subscriber, InterfaceC40191o<?> interfaceC40191o) {
            if (this.cancelled) {
                this.current = null;
                interfaceC40191o.clear();
                return true;
            }
            if (!z11) {
                return false;
            }
            if (this.error.get() == null) {
                if (!z12) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            Throwable thM138444c = ExceptionHelper.m138444c(this.error);
            this.current = null;
            interfaceC40191o.clear();
            subscriber.onError(thM138444c);
            return true;
        }

        public void consumedOne(boolean z11) {
            if (z11) {
                int i11 = this.consumed + 1;
                if (i11 != this.limit) {
                    this.consumed = i11;
                } else {
                    this.consumed = 0;
                    this.upstream.request(i11);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x0129 A[PHI: r6
  0x0129: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0081, B:68:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<?> subscriber = this.downstream;
            InterfaceC40191o<T> interfaceC40191o = this.queue;
            boolean z11 = this.fusionMode != 1;
            Iterator<? extends R> it = this.current;
            int iAddAndGet = 1;
            while (true) {
                if (it == null) {
                    boolean z12 = this.done;
                    try {
                        T tPoll = interfaceC40191o.poll();
                        if (checkTerminated(z12, tPoll == null, subscriber, interfaceC40191o)) {
                            return;
                        }
                        if (tPoll != null) {
                            try {
                                it = this.mapper.apply(tPoll).iterator();
                                if (it.hasNext()) {
                                    this.current = it;
                                } else {
                                    consumedOne(z11);
                                    it = null;
                                }
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                this.upstream.cancel();
                                ExceptionHelper.m138442a(this.error, th2);
                                subscriber.onError(ExceptionHelper.m138444c(this.error));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        C34348a.m137958b(th3);
                        this.upstream.cancel();
                        ExceptionHelper.m138442a(this.error, th3);
                        Throwable thM138444c = ExceptionHelper.m138444c(this.error);
                        this.current = null;
                        interfaceC40191o.clear();
                        subscriber.onError(thM138444c);
                        return;
                    }
                }
                if (it != null) {
                    long j11 = this.requested.get();
                    long j12 = 0;
                    while (true) {
                        if (j12 == j11) {
                            break;
                        }
                        if (checkTerminated(this.done, false, subscriber, interfaceC40191o)) {
                            return;
                        }
                        try {
                            subscriber.onNext((Object) C34394a.m138170g(it.next(), "The iterator returned a null value"));
                            if (checkTerminated(this.done, false, subscriber, interfaceC40191o)) {
                                return;
                            }
                            j12++;
                            try {
                                if (!it.hasNext()) {
                                    consumedOne(z11);
                                    this.current = null;
                                    it = null;
                                    break;
                                }
                            } catch (Throwable th4) {
                                C34348a.m137958b(th4);
                                this.current = null;
                                this.upstream.cancel();
                                ExceptionHelper.m138442a(this.error, th4);
                                subscriber.onError(ExceptionHelper.m138444c(this.error));
                                return;
                            }
                        } catch (Throwable th5) {
                            C34348a.m137958b(th5);
                            this.current = null;
                            this.upstream.cancel();
                            ExceptionHelper.m138442a(this.error, th5);
                            subscriber.onError(ExceptionHelper.m138444c(this.error));
                            return;
                        }
                    }
                    if (j12 == j11) {
                        if (checkTerminated(this.done, interfaceC40191o.isEmpty() && it == null, subscriber, interfaceC40191o)) {
                            return;
                        }
                    }
                    if (j12 != 0 && j11 != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j12);
                    }
                    if (it != null) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // t40.InterfaceC40191o
        public boolean isEmpty() {
            return this.current == null && this.queue.isEmpty();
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
            if (this.done || !ExceptionHelper.m138442a(this.error, th2)) {
                C41128a.m166350Y(th2);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            if (this.fusionMode != 0 || this.queue.offer(t11)) {
                drain();
            } else {
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC40188l) {
                    InterfaceC40188l interfaceC40188l = (InterfaceC40188l) subscription;
                    int iRequestFusion = interfaceC40188l.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = interfaceC40188l;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // t40.InterfaceC40191o
        @InterfaceC38910f
        public R poll() throws Exception {
            Iterator<? extends R> it = this.current;
            while (true) {
                if (it == null) {
                    T tPoll = this.queue.poll();
                    if (tPoll != null) {
                        it = this.mapper.apply(tPoll).iterator();
                        if (it.hasNext()) {
                            this.current = it;
                            break;
                        }
                        it = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R r11 = (R) C34394a.m138170g(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.current = null;
            }
            return r11;
        }

        public FlattenIterableSubscriber(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o, int i11) {
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
            this.prefetch = i11;
            this.limit = i11 - (i11 >> 2);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this.requested, j11);
                drain();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        AbstractC34821j<T> abstractC34821j = this.f130373a;
        if (!(abstractC34821j instanceof Callable)) {
            abstractC34821j.subscribe((InterfaceC34831o) new FlattenIterableSubscriber(subscriber, this.f130145b, this.f130146c));
            return;
        }
        try {
            Object objCall = ((Callable) abstractC34821j).call();
            if (objCall == null) {
                EmptySubscription.complete(subscriber);
                return;
            }
            try {
                FlowableFromIterable.m138201g(subscriber, this.f130145b.apply(objCall).iterator());
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptySubscription.error(th2, subscriber);
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            EmptySubscription.error(th3, subscriber);
        }
    }

    public FlowableFlattenIterable(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends Iterable<? extends R>> interfaceC39440o, int i11) {
        super(abstractC34821j);
        this.f130145b = interfaceC39440o;
        this.f130146c = i11;
    }
}
