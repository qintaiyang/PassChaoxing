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
/* renamed from: io.reactivex.internal.operators.flowable.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34503f<T> extends AbstractC34356i0<Boolean> implements InterfaceC40178b<Boolean> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130431a;

    /* renamed from: b */
    public final InterfaceC39443r<? super T> f130432b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.f$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super Boolean> f130433a;

        /* renamed from: b */
        public final InterfaceC39443r<? super T> f130434b;

        /* renamed from: c */
        public Subscription f130435c;

        /* renamed from: d */
        public boolean f130436d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130435c.cancel();
            this.f130435c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130435c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130436d) {
                return;
            }
            this.f130436d = true;
            this.f130435c = SubscriptionHelper.CANCELLED;
            this.f130433a.onSuccess(Boolean.FALSE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130436d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130436d = true;
            this.f130435c = SubscriptionHelper.CANCELLED;
            this.f130433a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130436d) {
                return;
            }
            try {
                if (this.f130434b.test(t11)) {
                    this.f130436d = true;
                    this.f130435c.cancel();
                    this.f130435c = SubscriptionHelper.CANCELLED;
                    this.f130433a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130435c.cancel();
                this.f130435c = SubscriptionHelper.CANCELLED;
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130435c, subscription)) {
                this.f130435c = subscription;
                this.f130433a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super Boolean> interfaceC34826l0, InterfaceC39443r<? super T> interfaceC39443r) {
            this.f130433a = interfaceC34826l0;
            this.f130434b = interfaceC39443r;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super Boolean> interfaceC34826l0) {
        this.f130431a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, this.f130432b));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<Boolean> mo138200c() {
        return C41128a.m166341P(new FlowableAny(this.f130431a, this.f130432b));
    }

    public C34503f(AbstractC34821j<T> abstractC34821j, InterfaceC39443r<? super T> interfaceC39443r) {
        this.f130431a = abstractC34821j;
        this.f130432b = interfaceC39443r;
    }
}
