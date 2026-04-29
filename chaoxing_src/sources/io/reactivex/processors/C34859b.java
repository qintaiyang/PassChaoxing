package io.reactivex.processors;

import io.reactivex.internal.util.C34805a;
import io.reactivex.internal.util.NotificationLite;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38910f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.processors.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34859b<T> extends AbstractC34858a<T> {

    /* renamed from: a */
    public final AbstractC34858a<T> f132157a;

    /* renamed from: b */
    public boolean f132158b;

    /* renamed from: c */
    public C34805a<Object> f132159c;

    /* renamed from: d */
    public volatile boolean f132160d;

    /* renamed from: l */
    public void m138662l() {
        C34805a<Object> c34805a;
        while (true) {
            synchronized (this) {
                try {
                    c34805a = this.f132159c;
                    if (c34805a == null) {
                        this.f132158b = false;
                        return;
                    }
                    this.f132159c = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c34805a.m138449b(this.f132157a);
        }
    }

    @Override // io.reactivex.processors.AbstractC34858a
    @InterfaceC38910f
    /* renamed from: g */
    public Throwable mo138594g() {
        return this.f132157a.mo138594g();
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: h */
    public boolean mo138595h() {
        return this.f132157a.mo138595h();
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: i */
    public boolean mo138596i() {
        return this.f132157a.mo138596i();
    }

    @Override // io.reactivex.processors.AbstractC34858a
    /* renamed from: j */
    public boolean mo138597j() {
        return this.f132157a.mo138597j();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f132160d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132160d) {
                    return;
                }
                this.f132160d = true;
                if (!this.f132158b) {
                    this.f132158b = true;
                    this.f132157a.onComplete();
                    return;
                }
                C34805a<Object> c34805a = this.f132159c;
                if (c34805a == null) {
                    c34805a = new C34805a<>(4);
                    this.f132159c = c34805a;
                }
                c34805a.m138450c(NotificationLite.complete());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th2) {
        if (this.f132160d) {
            C41128a.m166350Y(th2);
            return;
        }
        synchronized (this) {
            try {
                boolean z11 = true;
                if (!this.f132160d) {
                    this.f132160d = true;
                    if (this.f132158b) {
                        C34805a<Object> c34805a = this.f132159c;
                        if (c34805a == null) {
                            c34805a = new C34805a<>(4);
                            this.f132159c = c34805a;
                        }
                        c34805a.m138453f(NotificationLite.error(th2));
                        return;
                    }
                    this.f132158b = true;
                    z11 = false;
                }
                if (z11) {
                    C41128a.m166350Y(th2);
                } else {
                    this.f132157a.onError(th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t11) {
        if (this.f132160d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f132160d) {
                    return;
                }
                if (!this.f132158b) {
                    this.f132158b = true;
                    this.f132157a.onNext(t11);
                    m138662l();
                } else {
                    C34805a<Object> c34805a = this.f132159c;
                    if (c34805a == null) {
                        c34805a = new C34805a<>(4);
                        this.f132159c = c34805a;
                    }
                    c34805a.m138450c(NotificationLite.next(t11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        boolean z11 = true;
        if (!this.f132160d) {
            synchronized (this) {
                try {
                    if (!this.f132160d) {
                        if (this.f132158b) {
                            C34805a<Object> c34805a = this.f132159c;
                            if (c34805a == null) {
                                c34805a = new C34805a<>(4);
                                this.f132159c = c34805a;
                            }
                            c34805a.m138450c(NotificationLite.subscription(subscription));
                            return;
                        }
                        this.f132158b = true;
                        z11 = false;
                    }
                } finally {
                }
            }
        }
        if (z11) {
            subscription.cancel();
        } else {
            this.f132157a.onSubscribe(subscription);
            m138662l();
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f132157a.subscribe(subscriber);
    }

    public C34859b(AbstractC34858a<T> abstractC34858a) {
        this.f132157a = abstractC34858a;
    }
}
