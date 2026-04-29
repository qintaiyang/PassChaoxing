package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableUsing<T, D> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final Callable<? extends D> f130345a;

    /* renamed from: b */
    public final InterfaceC39440o<? super D, ? extends Publisher<? extends T>> f130346b;

    /* renamed from: c */
    public final InterfaceC39432g<? super D> f130347c;

    /* renamed from: d */
    public final boolean f130348d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class UsingSubscriber<T, D> extends AtomicBoolean implements InterfaceC34831o<T>, Subscription {
        private static final long serialVersionUID = 5904473792286235046L;
        final InterfaceC39432g<? super D> disposer;
        final Subscriber<? super T> downstream;
        final boolean eager;
        final D resource;
        Subscription upstream;

        public void disposeAfter() {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.eager) {
                this.downstream.onComplete();
                this.upstream.cancel();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
            this.upstream.cancel();
            this.downstream.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (!this.eager) {
                this.downstream.onError(th2);
                this.upstream.cancel();
                disposeAfter();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                    C34348a.m137958b(th);
                }
            } else {
                th = null;
            }
            this.upstream.cancel();
            if (th != null) {
                this.downstream.onError(new CompositeException(th2, th));
            } else {
                this.downstream.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.upstream.request(j11);
        }

        public UsingSubscriber(Subscriber<? super T> subscriber, D d11, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
            this.downstream = subscriber;
            this.resource = d11;
            this.disposer = interfaceC39432g;
            this.eager = z11;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            disposeAfter();
            this.upstream.cancel();
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            D dCall = this.f130345a.call();
            try {
                ((Publisher) C34394a.m138170g(this.f130346b.apply(dCall), "The sourceSupplier returned a null Publisher")).subscribe(new UsingSubscriber(subscriber, dCall, this.f130347c, this.f130348d));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                try {
                    this.f130347c.accept(dCall);
                    EmptySubscription.error(th2, subscriber);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    EmptySubscription.error(new CompositeException(th2, th3), subscriber);
                }
            }
        } catch (Throwable th4) {
            C34348a.m137958b(th4);
            EmptySubscription.error(th4, subscriber);
        }
    }

    public FlowableUsing(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends Publisher<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        this.f130345a = callable;
        this.f130346b = interfaceC39440o;
        this.f130347c = interfaceC39432g;
        this.f130348d = z11;
    }
}
