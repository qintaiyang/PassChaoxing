package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;
import r40.InterfaceC39443r;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34500e<T> extends AbstractC34356i0<Boolean> implements InterfaceC40178b<Boolean> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130423a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130424b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.e$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f130425a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130426b;

        /* renamed from: c */
        public Subscription f130427c;

        /* renamed from: d */
        public boolean f130428d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130427c.cancel();
            this.f130427c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130427c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130428d) {
                return;
            }
            this.f130428d = true;
            this.f130427c = SubscriptionHelper.CANCELLED;
            this.f130425a.onSuccess(Boolean.TRUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130428d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130428d = true;
            this.f130427c = SubscriptionHelper.CANCELLED;
            this.f130425a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130428d) {
                return;
            }
            try {
                if (this.f130426b.test(t11)) {
                    return;
                }
                this.f130428d = true;
                this.f130427c.cancel();
                this.f130427c = SubscriptionHelper.CANCELLED;
                this.f130425a.onSuccess(Boolean.FALSE);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130427c.cancel();
                this.f130427c = SubscriptionHelper.CANCELLED;
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130427c, subscription)) {
                this.f130427c = subscription;
                this.f130425a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130425a = interfaceC34826l0;
            this.f130426b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f130423a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, this.f130424b));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<Boolean> mo138200c() {
        return C41128a.m166341P(new FlowableAll(this.f130423a, this.f130424b));
    }

    public C34500e(AbstractC34821j<T> abstractC34821j, InterfaceC39443r<? super T> interfaceC39443r) {
        this.f130423a = abstractC34821j;
        this.f130424b = interfaceC39443r;
    }
}
