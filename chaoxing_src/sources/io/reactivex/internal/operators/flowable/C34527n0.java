package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34527n0<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final Publisher<T> f130571a;

    /* renamed from: b */
    public final T f130572b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.n0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f130573a;

        /* renamed from: b */
        public final T f130574b;

        /* renamed from: c */
        public Subscription f130575c;

        /* renamed from: d */
        public T f130576d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130575c.cancel();
            this.f130575c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130575c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130575c = SubscriptionHelper.CANCELLED;
            T t11 = this.f130576d;
            if (t11 != null) {
                this.f130576d = null;
                this.f130573a.onSuccess(t11);
                return;
            }
            T t12 = this.f130574b;
            if (t12 != null) {
                this.f130573a.onSuccess(t12);
            } else {
                this.f130573a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130575c = SubscriptionHelper.CANCELLED;
            this.f130576d = null;
            this.f130573a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130576d = t11;
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130575c, subscription)) {
                this.f130575c = subscription;
                this.f130573a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, T t11) {
            this.f130573a = interfaceC34826l0;
            this.f130574b = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f130571a.subscribe(new a(interfaceC34826l0, this.f130572b));
    }

    public C34527n0(Publisher<T> publisher, T t11) {
        this.f130571a = publisher;
        this.f130572b = t11;
    }
}
