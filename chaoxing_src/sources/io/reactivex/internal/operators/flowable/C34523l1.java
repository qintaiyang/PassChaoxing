package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34523l1<T, U, V> extends AbstractC34488a<T, V> {

    /* renamed from: b */
    public final Iterable<U> f130551b;

    /* renamed from: c */
    public final InterfaceC39428c<? super T, ? super U, ? extends V> f130552c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.l1$a */
    public static final class a<T, U, V> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super V> f130553a;

        /* renamed from: b */
        public final Iterator<U> f130554b;

        /* renamed from: c */
        public final InterfaceC39428c<? super T, ? super U, ? extends V> f130555c;

        /* renamed from: d */
        public Subscription f130556d;

        /* renamed from: e */
        public boolean f130557e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130556d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130557e) {
                return;
            }
            this.f130557e = true;
            this.f130553a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130557e) {
                C41128a.m166350Y(th2);
            } else {
                this.f130557e = true;
                this.f130553a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130557e) {
                return;
            }
            try {
                try {
                    this.f130553a.onNext(C34394a.m138170g(this.f130555c.apply(t11, C34394a.m138170g(this.f130554b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.f130554b.hasNext()) {
                            return;
                        }
                        this.f130557e = true;
                        this.f130556d.cancel();
                        this.f130553a.onComplete();
                    } catch (Throwable th2) {
                        m138269a(th2);
                    }
                } catch (Throwable th3) {
                    m138269a(th3);
                }
            } catch (Throwable th4) {
                m138269a(th4);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130556d, subscription)) {
                this.f130556d = subscription;
                this.f130553a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130556d.request(j11);
        }

        public a(Subscriber<? super V> subscriber, Iterator<U> it, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
            this.f130553a = subscriber;
            this.f130554b = it;
            this.f130555c = interfaceC39428c;
        }

        /* renamed from: a */
        public void m138269a(Throwable th2) {
            C34348a.m137958b(th2);
            this.f130557e = true;
            this.f130556d.cancel();
            this.f130553a.onError(th2);
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super V> subscriber) {
        try {
            Iterator it = (Iterator) C34394a.m138170g(this.f130551b.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, it, this.f130552c));
                } else {
                    EmptySubscription.complete(subscriber);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                EmptySubscription.error(th2, subscriber);
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            EmptySubscription.error(th3, subscriber);
        }
    }

    public C34523l1(AbstractC34821j<T> abstractC34821j, Iterable<U> iterable, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
        super(abstractC34821j);
        this.f130551b = iterable;
        this.f130552c = interfaceC39428c;
    }
}
