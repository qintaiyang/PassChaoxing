package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34548y<T> extends AbstractC34860q<T> implements InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130670a;

    /* renamed from: b */
    public final long f130671b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.y$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130672a;

        /* renamed from: b */
        public final long f130673b;

        /* renamed from: c */
        public Subscription f130674c;

        /* renamed from: d */
        public long f130675d;

        /* renamed from: e */
        public boolean f130676e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130674c.cancel();
            this.f130674c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130674c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130674c = SubscriptionHelper.CANCELLED;
            if (this.f130676e) {
                return;
            }
            this.f130676e = true;
            this.f130672a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130676e) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130676e = true;
            this.f130674c = SubscriptionHelper.CANCELLED;
            this.f130672a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130676e) {
                return;
            }
            long j11 = this.f130675d;
            if (j11 != this.f130673b) {
                this.f130675d = j11 + 1;
                return;
            }
            this.f130676e = true;
            this.f130674c.cancel();
            this.f130674c = SubscriptionHelper.CANCELLED;
            this.f130672a.onSuccess(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130674c, subscription)) {
                this.f130674c = subscription;
                this.f130672a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, long j11) {
            this.f130672a = interfaceC34876t;
            this.f130673b = j11;
        }
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new FlowableElementAt(this.f130670a, this.f130671b, null, false));
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130670a.subscribe((InterfaceC34831o) new a(interfaceC34876t, this.f130671b));
    }

    public C34548y(AbstractC34821j<T> abstractC34821j, long j11) {
        this.f130670a = abstractC34821j;
        this.f130671b = j11;
    }
}
