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
import io.reactivex.internal.util.ArrayListSupplier;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;
import t40.InterfaceC40178b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34514i1<T, U extends Collection<? super T>> extends AbstractC34356i0<U> implements InterfaceC40178b<U> {

    /* renamed from: a */
    public final AbstractC34821j<T> f130476a;

    /* renamed from: b */
    public final Callable<U> f130477b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.i1$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super U> f130478a;

        /* renamed from: b */
        public Subscription f130479b;

        /* renamed from: c */
        public U f130480c;

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            this.f130480c = null;
            this.f130479b = SubscriptionHelper.CANCELLED;
            this.f130478a.onError(th2);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f130479b.cancel();
            this.f130479b = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f130479b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f130479b = SubscriptionHelper.CANCELLED;
            this.f130478a.onSuccess(this.f130480c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            this.f130480c.add(t11);
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f130479b, subscription)) {
                this.f130479b = subscription;
                this.f130478a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super U> interfaceC34826l0, U u11) {
            this.f130478a = interfaceC34826l0;
            this.f130480c = u11;
        }
    }

    public C34514i1(AbstractC34821j<T> abstractC34821j) {
        this(abstractC34821j, ArrayListSupplier.asCallable());
    }

    public C34514i1(AbstractC34821j<T> abstractC34821j, Callable<U> callable) {
        this.f130476a = abstractC34821j;
        this.f130477b = callable;
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super U> interfaceC34826l0) {
        try {
            this.f130476a.subscribe((InterfaceC34831o) new a(interfaceC34826l0, (Collection) C34394a.m138170g(this.f130477b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    @Override // t40.InterfaceC40178b
    /* renamed from: c */
    public AbstractC34821j<U> mo138200c() {
        return C41128a.m166341P(new FlowableToList(this.f130476a, this.f130477b));
    }
}
