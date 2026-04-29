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
/* renamed from: io.reactivex.internal.operators.flowable.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34550z<T> extends AbstractC34356i0<T> implements InterfaceC40178b<T> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130677a;

    /* renamed from: b */
    public final long f130678b;

    /* renamed from: c */
    public final T f130679c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.z$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f130680a;

        /* renamed from: b */
        public final long f130681b;

        /* renamed from: c */
        public final T f130682c;

        /* renamed from: d */
        public Subscription f130683d;

        /* renamed from: e */
        public long f130684e;

        /* renamed from: f */
        public boolean f130685f;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130683d.cancel();
            this.f130683d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130683d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130683d = SubscriptionHelper.CANCELLED;
            if (this.f130685f) {
                return;
            }
            this.f130685f = true;
            T t11 = this.f130682c;
            if (t11 != null) {
                this.f130680a.onSuccess(t11);
            } else {
                this.f130680a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130685f) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130685f = true;
            this.f130683d = SubscriptionHelper.CANCELLED;
            this.f130680a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130685f) {
                return;
            }
            long j11 = this.f130684e;
            if (j11 != this.f130681b) {
                this.f130684e = j11 + 1;
                return;
            }
            this.f130685f = true;
            this.f130683d.cancel();
            this.f130683d = SubscriptionHelper.CANCELLED;
            this.f130680a.onSuccess(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130683d, subscription)) {
                this.f130683d = subscription;
                this.f130680a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0, long j11, T t11) {
            this.f130680a = interfaceC34826l0;
            this.f130681b = j11;
            this.f130682c = t11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f130677a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, this.f130678b, this.f130679c));
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<T> mo138200c() {
        return C41128a.m166341P(new FlowableElementAt(this.f130677a, this.f130678b, this.f130679c, true));
    }

    public C34550z(AbstractC34821j<T> abstractC34821j, long j11, T t11) {
        this.f130677a = abstractC34821j;
        this.f130678b = j11;
        this.f130679c = t11;
    }
}
