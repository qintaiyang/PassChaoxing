package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34541u0<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final Publisher<T> f130629a;

    /* renamed from: b */
    public final R f130630b;

    /* renamed from: c */
    public final InterfaceC39428c<R, ? super T, R> f130631c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.u0$a */
    public static final class a<T, R> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super R> f130632a;

        /* renamed from: b */
        public final InterfaceC39428c<R, ? super T, R> f130633b;

        /* renamed from: c */
        public R f130634c;

        /* renamed from: d */
        public Subscription f130635d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130635d.cancel();
            this.f130635d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130635d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            R r11 = this.f130634c;
            if (r11 != null) {
                this.f130634c = null;
                this.f130635d = SubscriptionHelper.CANCELLED;
                this.f130632a.onSuccess(r11);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130634c == null) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130634c = null;
            this.f130635d = SubscriptionHelper.CANCELLED;
            this.f130632a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            R r11 = this.f130634c;
            if (r11 != null) {
                try {
                    this.f130634c = (R) C34394a.m138170g(this.f130633b.apply(r11, t11), "The reducer returned a null value");
                } catch (Throwable th2) {
                    C34348a.m137958b(th2);
                    this.f130635d.cancel();
                    onError(th2);
                }
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130635d, subscription)) {
                this.f130635d = subscription;
                this.f130632a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super R> interfaceC34826l0, InterfaceC39428c<R, ? super T, R> interfaceC39428c, R r11) {
            this.f130632a = interfaceC34826l0;
            this.f130634c = r11;
            this.f130633b = interfaceC39428c;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        this.f130629a.subscribe(new a(interfaceC34826l0, this.f130631c, this.f130630b));
    }

    public C34541u0(Publisher<T> publisher, R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        this.f130629a = publisher;
        this.f130630b = r11;
        this.f130631c = interfaceC39428c;
    }
}
