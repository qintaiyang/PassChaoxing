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
/* renamed from: io.reactivex.internal.operators.flowable.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34551z0<T> extends AbstractC34860q<T> implements InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130686a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.z0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130687a;

        /* renamed from: b */
        public Subscription f130688b;

        /* renamed from: c */
        public boolean f130689c;

        /* renamed from: d */
        public T f130690d;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130688b.cancel();
            this.f130688b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130688b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130689c) {
                return;
            }
            this.f130689c = true;
            this.f130688b = SubscriptionHelper.CANCELLED;
            T t11 = this.f130690d;
            this.f130690d = null;
            if (t11 == null) {
                this.f130687a.onComplete();
            } else {
                this.f130687a.onSuccess(t11);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130689c) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130689c = true;
            this.f130688b = SubscriptionHelper.CANCELLED;
            this.f130687a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130689c) {
                return;
            }
            if (this.f130690d == null) {
                this.f130690d = t11;
                return;
            }
            this.f130689c = true;
            this.f130688b.cancel();
            this.f130688b = SubscriptionHelper.CANCELLED;
            this.f130687a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130688b, subscription)) {
                this.f130688b = subscription;
                this.f130687a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t) {
            this.f130687a = interfaceC34876t;
        }
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new FlowableSingle(this.f130686a, null, false));
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130686a.subscribe((InterfaceC34831o) new a(interfaceC34876t));
    }

    public C34551z0(AbstractC34821j<T> abstractC34821j) {
        this.f130686a = abstractC34821j;
    }
}
