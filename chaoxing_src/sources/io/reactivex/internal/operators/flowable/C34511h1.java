package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.schedulers.C34866d;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34511h1<T> extends AbstractC34488a<T, C34866d<T>> {

    /* renamed from: b */
    public final AbstractC34354h0 f130458b;

    /* renamed from: c */
    public final TimeUnit f130459c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.h1$a */
    public static final class a<T> implements InterfaceC34831o<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super C34866d<T>> f130460a;

        /* renamed from: b */
        public final TimeUnit f130461b;

        /* renamed from: c */
        public final AbstractC34354h0 f130462c;

        /* renamed from: d */
        public Subscription f130463d;

        /* renamed from: e */
        public long f130464e;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130463d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130460a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130460a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            long jMo137965e = this.f130462c.mo137965e(this.f130461b);
            long j11 = this.f130464e;
            this.f130464e = jMo137965e;
            this.f130460a.onNext(new C34866d(t11, jMo137965e - j11, this.f130461b));
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130463d, subscription)) {
                this.f130464e = this.f130462c.mo137965e(this.f130461b);
                this.f130463d = subscription;
                this.f130460a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
            this.f130463d.request(j11);
        }

        public a(Subscriber<? super C34866d<T>> subscriber, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.f130460a = subscriber;
            this.f130462c = abstractC34354h0;
            this.f130461b = timeUnit;
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super C34866d<T>> subscriber) {
        this.f130373a.subscribe((InterfaceC34831o) new a(subscriber, this.f130459c, this.f130458b));
    }

    public C34511h1(AbstractC34821j<T> abstractC34821j, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        super(abstractC34821j);
        this.f130458b = abstractC34354h0;
        this.f130459c = timeUnit;
    }
}
