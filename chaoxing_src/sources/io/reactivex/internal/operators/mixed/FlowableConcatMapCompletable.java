package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40190n;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableConcatMapCompletable<T> extends AbstractC34329a {

    /* renamed from: a */
    public final AbstractC34821j<T> f130883a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends InterfaceC34351g> f130884b;

    /* renamed from: c */
    public final ErrorMode f130885c;

    /* renamed from: d */
    public final int f130886d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements InterfaceC34831o<T>, InterfaceC34340b {
        private static final long serialVersionUID = 3610901111000061034L;
        volatile boolean active;
        int consumed;
        volatile boolean disposed;
        volatile boolean done;
        final InterfaceC34337d downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
        final InterfaceC39440o<? super T, ? extends InterfaceC34351g> mapper;
        final int prefetch;
        final InterfaceC40190n<T> queue;
        Subscription upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class ConcatMapInnerObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d {
            private static final long serialVersionUID = 5638352172918776687L;
            final ConcatMapCompletableObserver<?> parent;

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                this.parent.innerError(th2);
            }

            public ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.parent = concatMapCompletableObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                DisposableHelper.replace(this, interfaceC34340b);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.disposed = true;
            this.upstream.cancel();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void innerComplete() {
            this.active = false;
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
            if (this.errorMode != ErrorMode.IMMEDIATE) {
                this.active = false;
                drain();
                return;
            }
            this.upstream.cancel();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!this.errors.addThrowable(th2)) {
                C41128a.m166350Y(th2);
                return;
            }
            if (this.errorMode != ErrorMode.IMMEDIATE) {
                this.done = true;
                drain();
                return;
            }
            this.inner.dispose();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.f132029a) {
                this.downstream.onError(thTerminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.queue.offer(t11)) {
                drain();
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("Queue full?!"));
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

        public ConcatMapCompletableObserver(InterfaceC34337d interfaceC34337d, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, ErrorMode errorMode, int i11) {
            this.downstream = interfaceC34337d;
            this.mapper = interfaceC39440o;
            this.errorMode = errorMode;
            this.prefetch = i11;
            this.queue = new SpscArrayQueue(i11);
        }

        public void drain() {
            boolean z11;
            if (getAndIncrement() == 0) {
                while (!this.disposed) {
                    if (!this.active) {
                        if (this.errorMode == ErrorMode.BOUNDARY && this.errors.get() != null) {
                            this.queue.clear();
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                        boolean z12 = this.done;
                        T tPoll = this.queue.poll();
                        if (tPoll == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z12 && z11) {
                            Throwable thTerminate = this.errors.terminate();
                            if (thTerminate != null) {
                                this.downstream.onError(thTerminate);
                                return;
                            } else {
                                this.downstream.onComplete();
                                return;
                            }
                        }
                        if (!z11) {
                            int i11 = this.prefetch;
                            int i12 = i11 - (i11 >> 1);
                            int i13 = this.consumed + 1;
                            if (i13 == i12) {
                                this.consumed = 0;
                                this.upstream.request(i12);
                            } else {
                                this.consumed = i13;
                            }
                            try {
                                InterfaceC34351g interfaceC34351g = (InterfaceC34351g) C34394a.m138170g(this.mapper.apply(tPoll), "The mapper returned a null CompletableSource");
                                this.active = true;
                                interfaceC34351g.mo137903d(this.inner);
                            } catch (Throwable th2) {
                                C34348a.m137958b(th2);
                                this.queue.clear();
                                this.upstream.cancel();
                                this.errors.addThrowable(th2);
                                this.downstream.onError(this.errors.terminate());
                                return;
                            }
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130883a.subscribe((InterfaceC34831o) new ConcatMapCompletableObserver(interfaceC34337d, this.f130884b, this.f130885c, this.f130886d));
    }

    public FlowableConcatMapCompletable(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, ErrorMode errorMode, int i11) {
        this.f130883a = abstractC34821j;
        this.f130884b = interfaceC39440o;
        this.f130885c = errorMode;
        this.f130886d = i11;
    }
}
