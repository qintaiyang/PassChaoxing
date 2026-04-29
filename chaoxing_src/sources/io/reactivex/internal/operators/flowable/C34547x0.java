package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34547x0<T> extends AbstractC34488a<T, T> {

    /* renamed from: b */
    public final InterfaceC39428c<T, T, T> f130664b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.x0$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130665a;

        /* renamed from: b */
        public final InterfaceC39428c<T, T, T> f130666b;

        /* renamed from: c */
        public Subscription f130667c;

        /* renamed from: d */
        public T f130668d;

        /* renamed from: e */
        public boolean f130669e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130667c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130669e) {
                return;
            }
            this.f130669e = true;
            this.f130665a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130669e) {
                C41128a.m166350Y(th2);
            } else {
                this.f130669e = true;
                this.f130665a.onError(th2);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130669e) {
                return;
            }
            Subscriber<? super T> subscriber = this.f130665a;
            T t12 = this.f130668d;
            if (t12 == null) {
                this.f130668d = t11;
                subscriber.onNext(t11);
                return;
            }
            try {
                ?? r42 = (T) C34394a.m138170g(this.f130666b.apply(t12, t11), "The value returned by the accumulator is null");
                this.f130668d = r42;
                subscriber.onNext(r42);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130667c.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130667c, subscription)) {
                this.f130667c = subscription;
                this.f130665a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130667c.request(j11);
        }

        public a(Subscriber<? super T> subscriber, InterfaceC39428c<T, T, T> interfaceC39428c) {
            this.f130665a = subscriber;
            this.f130666b = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130664b));
    }

    public C34547x0(AbstractC34821j<T> abstractC34821j, InterfaceC39428c<T, T, T> interfaceC39428c) {
        super(abstractC34821j);
        this.f130664b = interfaceC39428c;
    }
}
