package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34831o;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import r40.InterfaceC39428c;
import t40.InterfaceC40178b;
import t40.InterfaceC40184h;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34539t0<T> extends AbstractC34860q<T> implements InterfaceC40184h<T>, InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130612a;

    /* renamed from: b */
    public final InterfaceC39428c<T, T, T> f130613b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.t0$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34876t<? super T> f130614a;

        /* renamed from: b */
        public final InterfaceC39428c<T, T, T> f130615b;

        /* renamed from: c */
        public T f130616c;

        /* renamed from: d */
        public Subscription f130617d;

        /* renamed from: e */
        public boolean f130618e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130617d.cancel();
            this.f130618e = true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130618e;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130618e) {
                return;
            }
            this.f130618e = true;
            T t11 = this.f130616c;
            if (t11 != null) {
                this.f130614a.onSuccess(t11);
            } else {
                this.f130614a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130618e) {
                C41128a.m166350Y(th2);
            } else {
                this.f130618e = true;
                this.f130614a.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130618e) {
                return;
            }
            T t12 = this.f130616c;
            if (t12 == null) {
                this.f130616c = t11;
                return;
            }
            try {
                this.f130616c = (T) C34394a.m138170g(this.f130615b.apply(t12, t11), "The reducer returned a null value");
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130617d.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130617d, subscription)) {
                this.f130617d = subscription;
                this.f130614a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34876t<? super T> interfaceC34876t, InterfaceC39428c<T, T, T> interfaceC39428c) {
            this.f130614a = interfaceC34876t;
            this.f130615b = interfaceC39428c;
        }
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new FlowableReduce(this.f130612a, this.f130613b));
    }

    @Override // t40.InterfaceC40184h
    public Publisher<T> source() {
        return this.f130612a;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        this.f130612a.subscribe((InterfaceC34831o) new a(interfaceC34876t, this.f130613b));
    }

    public C34539t0(AbstractC34821j<T> abstractC34821j, InterfaceC39428c<T, T, T> interfaceC39428c) {
        this.f130612a = abstractC34821j;
        this.f130613b = interfaceC39428c;
    }
}
