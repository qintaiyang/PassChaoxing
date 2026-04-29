package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C34806b;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableConcatMapMaybe<T, R> extends AbstractC34821j<R> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130887a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> f130888b;

    /* renamed from: c */
    public final ErrorMode f130889c;

    /* renamed from: d */
    public final int f130890d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements InterfaceC34831o<T>, Subscription {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        long emitted;
        final ErrorMode errorMode;
        R item;
        final InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> mapper;
        final int prefetch;
        final InterfaceC40190n<T> queue;
        volatile int state;
        Subscription upstream;
        final AtomicLong requested = new AtomicLong();
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34876t<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeSubscriber<?, R> parent;

            @Override // io.reactivex.InterfaceC34876t
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onError(Throwable th2) {
                this.parent.innerError(th2);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSuccess(R r11) {
                this.parent.innerSuccess(r11);
            }

            public ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.parent = concatMapMaybeSubscriber;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34876t
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        public void innerComplete() {
            this.state = 0;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            drain();
        }

        public void innerError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.state = 0;
            drain();
        }

        public void innerSuccess(R r11) {
            this.item = r11;
            this.state = 2;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.inner.dispose();
            }
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.queue.offer(t11)) {
                drain();
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            C34806b.m138454a(this.requested, j11);
            drain();
        }

        public ConcatMapMaybeSubscriber(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, int i11, ErrorMode errorMode) {
            this.downstream = subscriber;
            this.mapper = interfaceC39440o;
            this.prefetch = i11;
            this.errorMode = errorMode;
            this.queue = new SpscArrayQueue(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        
            r2.clear();
            r15.item = null;
            r0.onError(r3.terminate());
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.downstream;
                ErrorMode errorMode = this.errorMode;
                InterfaceC40190n<T> interfaceC40190n = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                AtomicLong atomicLong = this.requested;
                int i11 = this.prefetch;
                int i12 = i11 - (i11 >> 1);
                int iAddAndGet = 1;
                while (true) {
                    if (this.cancelled) {
                        interfaceC40190n.clear();
                        this.item = null;
                    } else {
                        int i13 = this.state;
                        if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i13 == 0))) {
                            break;
                        }
                        if (i13 == 0) {
                            boolean z12 = this.done;
                            T tPoll = interfaceC40190n.poll();
                            if (tPoll == null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z12 && z11) {
                                Throwable thTerminate = atomicThrowable.terminate();
                                if (thTerminate == null) {
                                    subscriber.onComplete();
                                    return;
                                } else {
                                    subscriber.onError(thTerminate);
                                    return;
                                }
                            }
                            if (!z11) {
                                int i14 = this.consumed + 1;
                                if (i14 == i12) {
                                    this.consumed = 0;
                                    this.upstream.request(i12);
                                } else {
                                    this.consumed = i14;
                                }
                                try {
                                    InterfaceC34879w interfaceC34879w = (InterfaceC34879w) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null MaybeSource");
                                    this.state = 1;
                                    interfaceC34879w.subscribe(this.inner);
                                } catch (Throwable th2) {
                                    C34348a.m137958b(th2);
                                    this.upstream.cancel();
                                    interfaceC40190n.clear();
                                    atomicThrowable.addThrowable(th2);
                                    subscriber.onError(atomicThrowable.terminate());
                                    return;
                                }
                            }
                        } else if (i13 == 2) {
                            long j11 = this.emitted;
                            if (j11 != atomicLong.get()) {
                                R r11 = this.item;
                                this.item = null;
                                subscriber.onNext(r11);
                                this.emitted = j11 + 1;
                                this.state = 0;
                            }
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super R> subscriber) {
        this.f130887a.subscribe((InterfaceC34831o) new ConcatMapMaybeSubscriber(subscriber, this.f130888b, this.f130890d, this.f130889c));
    }

    public FlowableConcatMapMaybe(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, ErrorMode errorMode, int i11) {
        this.f130887a = abstractC34821j;
        this.f130888b = interfaceC39440o;
        this.f130889c = errorMode;
        this.f130890d = i11;
    }
}
