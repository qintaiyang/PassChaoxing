package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39443r;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34734c<T> extends AbstractC40645a<T> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131676a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f131677b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.c$a */
    public static abstract class a<T> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final InterfaceC39443r<? super T> f131678a;

        /* renamed from: b */
        public Subscription f131679b;

        /* renamed from: c */
        public boolean f131680c;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f131679b.cancel();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j11) {
            this.f131679b.request(j11);
        }

        public a(InterfaceC39443r<? super T> interfaceC39443r) {
            this.f131678a = interfaceC39443r;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t11) {
            if (!tryOnNext(t11) && !this.f131680c) {
                this.f131679b.request(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.c$b */
    public static final class b<T> extends a<T> {

        /* renamed from: d */
        public final InterfaceC40177a<? super T> f131681d;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131680c) {
                return;
            }
            this.f131680c = true;
            this.f131681d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131680c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131680c = true;
                this.f131681d.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131679b, subscription)) {
                this.f131679b = subscription;
                this.f131681d.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (!this.f131680c) {
                try {
                    if (this.f131678a.test(t11)) {
                        return this.f131681d.tryOnNext(t11);
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    onError(th2);
                }
            }
            return false;
        }

        public b(InterfaceC40177a<? super T> interfaceC40177a, InterfaceC39443r<? super T> interfaceC39443r) {
            super(interfaceC39443r);
            this.f131681d = interfaceC40177a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.c$c */
    public static final class c<T> extends a<T> {

        /* renamed from: d */
        public final Subscriber<? super T> f131682d;

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131680c) {
                return;
            }
            this.f131680c = true;
            this.f131682d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131680c) {
                C41128a.m166350Y(th2);
            } else {
                this.f131680c = true;
                this.f131682d.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131679b, subscription)) {
                this.f131679b = subscription;
                this.f131682d.onSubscribe(this);
            }
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (!this.f131680c) {
                try {
                    if (this.f131678a.test(t11)) {
                        this.f131682d.onNext(t11);
                        return true;
                    }
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    cancel();
                    onError(th2);
                }
            }
            return false;
        }

        public c(Subscriber<? super T> subscriber, InterfaceC39443r<? super T> interfaceC39443r) {
            super(interfaceC39443r);
            this.f131682d = subscriber;
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131676a.mo138371F();
    }

    public C34734c(AbstractC40645a<T> abstractC40645a, InterfaceC39443r<? super T> interfaceC39443r) {
        this.f131676a = abstractC40645a;
        this.f131677b = interfaceC39443r;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super T>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            Subscriber<? super T> subscriber = subscriberArr[i11];
            if (subscriber instanceof InterfaceC40177a) {
                subscriberArr2[i11] = new b((InterfaceC40177a) subscriber, this.f131677b);
            } else {
                subscriberArr2[i11] = new c(subscriber, this.f131677b);
            }
        }
        this.f131676a.mo138372Q(subscriberArr2);
    }
}
