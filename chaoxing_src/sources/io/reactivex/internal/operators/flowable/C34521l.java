package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;
import r40.InterfaceC39427b;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34521l<T, U> extends AbstractC34356i0<U> implements InterfaceC40178b<U> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130543a;

    /* renamed from: b */
    public final Callable<? extends U> f130544b;

    /* renamed from: c */
    public final InterfaceC39427b<? super U, ? super T> f130545c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.l$a */
    public static final class a<T, U> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super U> f130546a;

        /* renamed from: b */
        public final InterfaceC39427b<? super U, ? super T> f130547b;

        /* renamed from: c */
        public final U f130548c;

        /* renamed from: d */
        public Subscription f130549d;

        /* renamed from: e */
        public boolean f130550e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130549d.cancel();
            this.f130549d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130549d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f130550e) {
                return;
            }
            this.f130550e = true;
            this.f130549d = SubscriptionHelper.CANCELLED;
            this.f130546a.onSuccess(this.f130548c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f130550e) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f130550e = true;
            this.f130549d = SubscriptionHelper.CANCELLED;
            this.f130546a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f130550e) {
                return;
            }
            try {
                this.f130547b.accept(this.f130548c, t11);
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                this.f130549d.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130549d, subscription)) {
                this.f130549d = subscription;
                this.f130546a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super U> interfaceC34826l0, U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
            this.f130546a = interfaceC34826l0;
            this.f130547b = interfaceC39427b;
            this.f130548c = u11;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super U> interfaceC34826l0) {
        try {
            this.f130543a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, C34394a.m138170g(this.f130544b.call(), "The initialSupplier returned a null value"), this.f130545c));
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<U> mo138200c() {
        return C41128a.m166341P(new FlowableCollect(this.f130543a, this.f130544b, this.f130545c));
    }

    public C34521l(AbstractC34821j<T> abstractC34821j, Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        this.f130543a = abstractC34821j;
        this.f130544b = callable;
        this.f130545c = interfaceC39427b;
    }
}
