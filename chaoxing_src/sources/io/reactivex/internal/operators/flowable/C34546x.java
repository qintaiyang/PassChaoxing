package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import r40.InterfaceC39442q;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34546x<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super Subscription> f130656b;

    /* renamed from: c */
    public final InterfaceC39442q f130657c;

    /* renamed from: d */
    public final InterfaceC39426a f130658d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.x$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130659a;

        /* renamed from: b */
        public final InterfaceC39432g<? super Subscription> f130660b;

        /* renamed from: c */
        public final InterfaceC39442q f130661c;

        /* renamed from: d */
        public final InterfaceC39426a f130662d;

        /* renamed from: e */
        public Subscription f130663e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription = this.f130663e;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f130663e = subscriptionHelper;
                try {
                    this.f130662d.run();
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    C41128a.m166350Y(th2);
                }
                subscription.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130663e != SubscriptionHelper.CANCELLED) {
                this.f130659a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130663e != SubscriptionHelper.CANCELLED) {
                this.f130659a.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130659a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            try {
                this.f130660b.accept(subscription);
                if (SubscriptionHelper.validate(this.f130663e, subscription)) {
                    this.f130663e = subscription;
                    this.f130659a.onSubscribe(this);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                subscription.cancel();
                this.f130663e = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th2, this.f130659a);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            try {
                this.f130661c.accept(j11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(th2);
            }
            this.f130663e.request(j11);
        }

        public a(Subscriber<? super T> subscriber, InterfaceC39432g<? super Subscription> interfaceC39432g, InterfaceC39442q interfaceC39442q, InterfaceC39426a interfaceC39426a) {
            this.f130659a = subscriber;
            this.f130660b = interfaceC39432g;
            this.f130662d = interfaceC39426a;
            this.f130661c = interfaceC39442q;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130656b, this.f130657c, this.f130658d));
    }

    public C34546x(AbstractC34821j<T> abstractC34821j, InterfaceC39432g<? super Subscription> interfaceC39432g, InterfaceC39442q interfaceC39442q, InterfaceC39426a interfaceC39426a) {
        super(abstractC34821j);
        this.f130656b = interfaceC39432g;
        this.f130657c = interfaceC39442q;
        this.f130658d = interfaceC39426a;
    }
}
