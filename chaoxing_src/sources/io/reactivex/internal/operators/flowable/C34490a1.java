package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34490a1<T> extends AbstractC34356i0<T> implements InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130374a;

    /* renamed from: b */
    public final T f130375b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.a1$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f130376a;

        /* renamed from: b */
        public final T f130377b;

        /* renamed from: c */
        public Subscription f130378c;

        /* renamed from: d */
        public boolean f130379d;

        /* renamed from: e */
        public T f130380e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130378c.cancel();
            this.f130378c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130378c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130379d) {
                return;
            }
            this.f130379d = true;
            this.f130378c = SubscriptionHelper.CANCELLED;
            T t11 = this.f130380e;
            this.f130380e = null;
            if (t11 == null) {
                t11 = this.f130377b;
            }
            if (t11 != null) {
                this.f130376a.onSuccess(t11);
            } else {
                this.f130376a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130379d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130379d = true;
            this.f130378c = SubscriptionHelper.CANCELLED;
            this.f130376a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130379d) {
                return;
            }
            if (this.f130380e == null) {
                this.f130380e = t11;
                return;
            }
            this.f130379d = true;
            this.f130378c.cancel();
            this.f130378c = SubscriptionHelper.CANCELLED;
            this.f130376a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130378c, subscription)) {
                this.f130378c = subscription;
                this.f130376a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, T t11) {
            this.f130376a = interfaceC34826l0;
            this.f130377b = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f130374a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, this.f130375b));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new FlowableSingle(this.f130374a, this.f130375b, true));
    }

    public C34490a1(AbstractC34821j<T> abstractC34821j, T t11) {
        this.f130374a = abstractC34821j;
        this.f130375b = t11;
    }
}
