package io.reactivex.internal.operators.parallel;

import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39440o;
import t40.InterfaceC40177a;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.parallel.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34738g<T, R> extends AbstractC40645a<R> {

    /* renamed from: a */
    public final AbstractC40645a<T> f131699a;

    /* renamed from: b */
    public final InterfaceC39440o<? super T, ? extends R> f131700b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.g$a */
    public static final class a<T, R> implements InterfaceC40177a<T>, Subscription {

        /* renamed from: a */
        public final InterfaceC40177a<? super R> f131701a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f131702b;

        /* renamed from: c */
        public Subscription f131703c;

        /* renamed from: d */
        public boolean f131704d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131703c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131704d) {
                return;
            }
            this.f131704d = true;
            this.f131701a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131704d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131704d = true;
                this.f131701a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131704d) {
                return;
            }
            try {
                this.f131701a.onNext(C34394a.m138170g(this.f131702b.apply(t11), "The mapper returned a null value"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131703c, subscription)) {
                this.f131703c = subscription;
                this.f131701a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131703c.request(j11);
        }

        @Override // t40.InterfaceC40177a
        public boolean tryOnNext(T t11) {
            if (this.f131704d) {
                return false;
            }
            try {
                return this.f131701a.tryOnNext(C34394a.m138170g(this.f131702b.apply(t11), "The mapper returned a null value"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                onError(th2);
                return false;
            }
        }

        public a(InterfaceC40177a<? super R> interfaceC40177a, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
            this.f131701a = interfaceC40177a;
            this.f131702b = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.parallel.g$b */
    public static final class b<T, R> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f131705a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends R> f131706b;

        /* renamed from: c */
        public Subscription f131707c;

        /* renamed from: d */
        public boolean f131708d;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f131707c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131708d) {
                return;
            }
            this.f131708d = true;
            this.f131705a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131708d) {
                C41128a.m166350Y(th2);
            } else {
                this.f131708d = true;
                this.f131705a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131708d) {
                return;
            }
            try {
                this.f131705a.onNext(C34394a.m138170g(this.f131706b.apply(t11), "The mapper returned a null value"));
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131707c, subscription)) {
                this.f131707c = subscription;
                this.f131705a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f131707c.request(j11);
        }

        public b(Subscriber<? super R> subscriber, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
            this.f131705a = subscriber;
            this.f131706b = interfaceC39440o;
        }
    }

    @Override // v40.AbstractC40645a
    /* renamed from: F */
    public int mo138371F() {
        return this.f131699a.mo138371F();
    }

    public C34738g(AbstractC40645a<T> abstractC40645a, InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        this.f131699a = abstractC40645a;
        this.f131700b = interfaceC39440o;
    }

    @Override // v40.AbstractC40645a
    /* renamed from: Q */
    public void mo138372Q(Subscriber<? super R>[] subscriberArr) {
        if (!m165352U(subscriberArr)) {
            return;
        }
        int length = subscriberArr.length;
        Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
        for (int i11 = 0; i11 < length; i11++) {
            Subscriber<? super R> subscriber = subscriberArr[i11];
            if (subscriber instanceof InterfaceC40177a) {
                subscriberArr2[i11] = new a((InterfaceC40177a) subscriber, this.f131700b);
            } else {
                subscriberArr2[i11] = new b(subscriber, this.f131700b);
            }
        }
        this.f131699a.mo138372Q(subscriberArr2);
    }
}
