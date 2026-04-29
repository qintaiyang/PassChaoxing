package io.reactivex.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subscribers.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34874d<T> implements InterfaceC34831o<T>, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f132256a;

    /* renamed from: b */
    public Subscription f132257b;

    /* renamed from: c */
    public boolean f132258c;

    /* renamed from: b */
    public void m138793b() {
        this.f132258c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132256a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f132256a.onError(nullPointerException);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(nullPointerException, th3));
        }
    }

    /* renamed from: a */
    public void m138792a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132256a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f132256a.onError(nullPointerException);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                C41128a.m166350Y(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(nullPointerException, th3));
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        try {
            this.f132257b.cancel();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132258c) {
            return;
        }
        this.f132258c = true;
        if (this.f132257b == null) {
            m138792a();
            return;
        }
        try {
            this.f132256a.onComplete();
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f132258c) {
            C41128a.m166350Y(th2);
            return;
        }
        this.f132258c = true;
        if (this.f132257b != null) {
            if (th2 == null) {
                th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f132256a.onError(th2);
                return;
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                C41128a.m166350Y(new CompositeException(th2, th3));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f132256a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f132256a.onError(new CompositeException(th2, nullPointerException));
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                C41128a.m166350Y(new CompositeException(th2, nullPointerException, th4));
            }
        } catch (Throwable th5) {
            C34348a.m137958b(th5);
            C41128a.m166350Y(new CompositeException(th2, nullPointerException, th5));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (this.f132258c) {
            return;
        }
        if (this.f132257b == null) {
            m138793b();
            return;
        }
        if (t11 == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f132257b.cancel();
                onError(nullPointerException);
                return;
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                onError(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        try {
            this.f132256a.onNext(t11);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            try {
                this.f132257b.cancel();
                onError(th3);
            } catch (Throwable th4) {
                C34348a.m137958b(th4);
                onError(new CompositeException(th3, th4));
            }
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f132257b, subscription)) {
            this.f132257b = subscription;
            try {
                this.f132256a.onSubscribe(this);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f132258c = true;
                try {
                    subscription.cancel();
                    C41128a.m166350Y(th2);
                } catch (Throwable th3) {
                    C34348a.m137958b(th3);
                    C41128a.m166350Y(new CompositeException(th2, th3));
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        try {
            this.f132257b.request(j11);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            try {
                this.f132257b.cancel();
                C41128a.m166350Y(th2);
            } catch (Throwable th3) {
                C34348a.m137958b(th3);
                C41128a.m166350Y(new CompositeException(th2, th3));
            }
        }
    }

    public C34874d(Subscriber<? super T> subscriber) {
        this.f132256a = subscriber;
    }
}
