package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39443r;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34505f1<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130440b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.f1$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130441a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130442b;

        /* renamed from: c */
        public Subscription f130443c;

        /* renamed from: d */
        public boolean f130444d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130443c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130444d) {
                return;
            }
            this.f130444d = true;
            this.f130441a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130444d) {
                C41128a.m166350Y(th2);
            } else {
                this.f130444d = true;
                this.f130441a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130444d) {
                return;
            }
            this.f130441a.onNext(t11);
            try {
                if (this.f130442b.test(t11)) {
                    this.f130444d = true;
                    this.f130443c.cancel();
                    this.f130441a.onComplete();
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130443c.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130443c, subscription)) {
                this.f130443c = subscription;
                this.f130441a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130443c.request(j11);
        }

        public a(Subscriber<? super T> subscriber, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130441a = subscriber;
            this.f130442b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130440b));
    }

    public C34505f1(AbstractC34821j<T> abstractC34821j, InterfaceC39443r<? super T> interfaceC39443r) {
        super(abstractC34821j);
        this.f130440b = interfaceC39443r;
    }
}
