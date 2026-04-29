package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34528o<T> extends AbstractC34356i0<Long> implements InterfaceC40178b<Long> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130577a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.o$a */
    public static final class a implements InterfaceC34831o<Object>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Long> f130578a;

        /* renamed from: b */
        public Subscription f130579b;

        /* renamed from: c */
        public long f130580c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130579b.cancel();
            this.f130579b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130579b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130579b = SubscriptionHelper.CANCELLED;
            this.f130578a.onSuccess(Long.valueOf(this.f130580c));
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130579b = SubscriptionHelper.CANCELLED;
            this.f130578a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f130580c++;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130579b, subscription)) {
                this.f130579b = subscription;
                this.f130578a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super Long> interfaceC34826l0) {
            this.f130578a = interfaceC34826l0;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Long> interfaceC34826l0) {
        this.f130577a.subscribe((InterfaceC34831o) new a(interfaceC34826l0));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<Long> mo138200c() {
        return C41128a.m166341P(new FlowableCount(this.f130577a));
    }

    public C34528o(AbstractC34821j<T> abstractC34821j) {
        this.f130577a = abstractC34821j;
    }
}
