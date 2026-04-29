package io.reactivex.internal.operators.flowable;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34806b;
import io.reactivex.subscribers.AbstractC34872b;
import io.reactivex.subscribers.C34875e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableDebounce<T, U> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends Publisher<U>> f130110b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class DebounceSubscriber<T, U> extends AtomicLong implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = 6725975399620862591L;
        final InterfaceC39440o<? super T, ? extends Publisher<U>> debounceSelector;
        final AtomicReference<InterfaceC34340b> debouncer = new AtomicReference<>();
        boolean done;
        final Subscriber<? super T> downstream;
        volatile long index;
        Subscription upstream;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.flowable.FlowableDebounce$DebounceSubscriber$a */
        public static final class C34446a<T, U> extends AbstractC34872b<U> {

            /* renamed from: b */
            public final DebounceSubscriber<T, U> f130111b;

            /* renamed from: c */
            public final long f130112c;

            /* renamed from: d */
            public final T f130113d;

            /* renamed from: e */
            public boolean f130114e;

            /* renamed from: f */
            public final AtomicBoolean f130115f = new AtomicBoolean();

            /* renamed from: d */
            public void m138198d() {
                if (this.f130115f.compareAndSet(false, true)) {
                    this.f130111b.emit(this.f130112c, this.f130113d);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onComplete() {
                if (this.f130114e) {
                    return;
                }
                this.f130114e = true;
                m138198d();
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th2) {
                if (this.f130114e) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f130114e = true;
                    this.f130111b.onError(th2);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(U u11) {
                if (this.f130114e) {
                    return;
                }
                this.f130114e = true;
                m138786a();
                m138198d();
            }

            public C34446a(DebounceSubscriber<T, U> debounceSubscriber, long j11, T t11) {
                this.f130111b = debounceSubscriber;
                this.f130112c = j11;
                this.f130113d = t11;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.debouncer);
        }

        public void emit(long j11, T t11) {
            if (j11 == this.index) {
                if (get() != 0) {
                    this.downstream.onNext(t11);
                    C34806b.m138458e(this, 1L);
                } else {
                    cancel();
                    this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            InterfaceC34340b interfaceC34340b = this.debouncer.get();
            if (DisposableHelper.isDisposed(interfaceC34340b)) {
                return;
            }
            C34446a c34446a = (C34446a) interfaceC34340b;
            if (c34446a != null) {
                c34446a.m138198d();
            }
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.done) {
                return;
            }
            long j11 = this.index + 1;
            this.index = j11;
            InterfaceC34340b interfaceC34340b = this.debouncer.get();
            if (interfaceC34340b != null) {
                interfaceC34340b.dispose();
            }
            try {
                Publisher publisher = (Publisher) C34394a.m138170g(this.debounceSelector.apply(t11), "The publisher supplied is null");
                C34446a c34446a = new C34446a(this, j11, t11);
                if (C0959k.m1530a(this.debouncer, interfaceC34340b, c34446a)) {
                    publisher.subscribe(c34446a);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                this.downstream.onError(th2);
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

        public DebounceSubscriber(Subscriber<? super T> subscriber, InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
            this.downstream = subscriber;
            this.debounceSelector = interfaceC39440o;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            if (SubscriptionHelper.validate(j11)) {
                C34806b.m138454a(this, j11);
            }
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new DebounceSubscriber(new C34875e(subscriber), this.f130110b));
    }

    public FlowableDebounce(AbstractC34821j<T> abstractC34821j, InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
        super(abstractC34821j);
        this.f130110b = interfaceC39440o;
    }
}
