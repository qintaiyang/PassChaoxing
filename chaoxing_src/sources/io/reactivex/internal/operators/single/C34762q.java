package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34831o;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34762q<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f131873a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.q$a */
    public static final class a<T> implements InterfaceC34831o<T>, InterfaceC34340b {

        /* renamed from: a */
        public final InterfaceC34826l0<? super T> f131874a;

        /* renamed from: b */
        public Subscription f131875b;

        /* renamed from: c */
        public T f131876c;

        /* renamed from: d */
        public boolean f131877d;

        /* renamed from: e */
        public volatile boolean f131878e;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131878e = true;
            this.f131875b.cancel();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131878e;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f131877d) {
                return;
            }
            this.f131877d = true;
            T t11 = this.f131876c;
            this.f131876c = null;
            if (t11 == null) {
                this.f131874a.onError(new NoSuchElementException("The source Publisher is empty"));
            } else {
                this.f131874a.onSuccess(t11);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th2) {
            if (this.f131877d) {
                C41128a.m166350Y(th2);
                return;
            }
            this.f131877d = true;
            this.f131876c = null;
            this.f131874a.onError(th2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            if (this.f131877d) {
                return;
            }
            if (this.f131876c == null) {
                this.f131876c = t11;
                return;
            }
            this.f131875b.cancel();
            this.f131877d = true;
            this.f131876c = null;
            this.f131874a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
        }

        @Override // io.reactivex.InterfaceC34831o, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.f131875b, subscription)) {
                this.f131875b = subscription;
                this.f131874a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public a(InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131874a = interfaceC34826l0;
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        this.f131873a.subscribe(new a(interfaceC34826l0));
    }

    public C34762q(Publisher<? extends T> publisher) {
        this.f131873a = publisher;
    }
}
