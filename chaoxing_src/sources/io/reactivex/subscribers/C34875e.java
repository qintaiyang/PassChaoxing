package io.reactivex.subscribers;

import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.NotificationLite;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.subscribers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34875e<T> implements InterfaceC34831o<T>, Subscription {

    /* renamed from: g */
    public static final int f132259g = 4;

    /* renamed from: a */
    public final Subscriber<? super T> f132260a;

    /* renamed from: b */
    public final boolean f132261b;

    /* renamed from: c */
    public Subscription f132262c;

    /* renamed from: d */
    public boolean f132263d;

    /* renamed from: e */
    public C34805a<Object> f132264e;

    /* renamed from: f */
    public volatile boolean f132265f;

    public C34875e(Subscriber<? super T> subscriber) {
        this(subscriber, false);
    }

    /* renamed from: a */
    public void m138794a() {
        C34805a<Object> c34805a;
        do {
            synchronized (this) {
                try {
                    c34805a = this.f132264e;
                    if (c34805a == null) {
                        this.f132263d = false;
                        return;
                    }
                    this.f132264e = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (!c34805a.m138449b(this.f132260a));
    }

    public C34875e(Subscriber<? super T> subscriber, boolean z11) {
        this.f132260a = subscriber;
        this.f132261b = z11;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f132262c.cancel();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132265f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132265f) {
                    return;
                }
                if (!this.f132263d) {
                    this.f132265f = true;
                    this.f132263d = true;
                    this.f132260a.onComplete();
                } else {
                    C34805a<Object> c34805a = this.f132264e;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132264e = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.complete());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f132265f) {
            C41128a.m166350Y(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z11 = true;
                if (!this.f132265f) {
                    if (this.f132263d) {
                        this.f132265f = true;
                        C34805a<Object> c34805a = this.f132264e;
                        if (c34805a == null) {
                            c34805a = new C34805a<>(4);
                            this.f132264e = c34805a;
                        }
                        Object objError = NotificationLite.error(th2);
                        if (this.f132261b) {
                            c34805a.m138450c(objError);
                        } else {
                            c34805a.m138453f(objError);
                        }
                        return;
                    }
                    this.f132265f = true;
                    this.f132263d = true;
                    z11 = false;
                }
                if (z11) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f132260a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (this.f132265f) {
            return;
        }
        if (t11 == null) {
            this.f132262c.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f132265f) {
                    return;
                }
                if (!this.f132263d) {
                    this.f132263d = true;
                    this.f132260a.onNext(t11);
                    m138794a();
                } else {
                    C34805a<Object> c34805a = this.f132264e;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132264e = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.next(t11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.f132262c, subscription)) {
            this.f132262c = subscription;
            this.f132260a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        this.f132262c.request(j11);
    }
}
