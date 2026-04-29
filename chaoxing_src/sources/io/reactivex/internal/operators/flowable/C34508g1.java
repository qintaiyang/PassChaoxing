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
/* renamed from: io.reactivex.internal.operators.flowable.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34508g1<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130452b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.g1$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130453a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130454b;

        /* renamed from: c */
        public Subscription f130455c;

        /* renamed from: d */
        public boolean f130456d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130455c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130456d) {
                return;
            }
            this.f130456d = true;
            this.f130453a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130456d) {
                C41128a.m166350Y(th2);
            } else {
                this.f130456d = true;
                this.f130453a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130456d) {
                return;
            }
            try {
                if (this.f130454b.test(t11)) {
                    this.f130453a.onNext(t11);
                    return;
                }
                this.f130456d = true;
                this.f130455c.cancel();
                this.f130453a.onComplete();
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130455c.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130455c, subscription)) {
                this.f130455c = subscription;
                this.f130453a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130455c.request(j11);
        }

        public a(Subscriber<? super T> subscriber, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130453a = subscriber;
            this.f130454b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130452b));
    }

    public C34508g1(AbstractC34821j<T> abstractC34821j, InterfaceC39443r<? super T> interfaceC39443r) {
        super(abstractC34821j);
        this.f130452b = interfaceC39443r;
    }
}
