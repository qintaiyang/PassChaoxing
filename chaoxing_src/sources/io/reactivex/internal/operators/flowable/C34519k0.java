package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34519k0<T> extends AbstractC34329a implements InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130518a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.k0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34337d f130519a;

        /* renamed from: b */
        public Subscription f130520b;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130520b.cancel();
            this.f130520b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130520b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130520b = SubscriptionHelper.CANCELLED;
            this.f130519a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130520b = SubscriptionHelper.CANCELLED;
            this.f130519a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130520b, subscription)) {
                this.f130520b = subscription;
                this.f130519a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34337d interfaceC34337d) {
            this.f130519a = interfaceC34337d;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        this.f130518a.subscribe((InterfaceC34831o) new a(interfaceC34337d));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new C34516j0(this.f130518a));
    }

    public C34519k0(AbstractC34821j<T> abstractC34821j) {
        this.f130518a = abstractC34821j;
    }
}
