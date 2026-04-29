package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34821j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34507g0<T> extends AbstractC34821j<T> {

    /* renamed from: a */
    public final AbstractC34882z<T> f130449a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.g0$a */
    public static final class a<T> implements InterfaceC34352g0<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f130450a;

        /* renamed from: b */
        public InterfaceC34340b f130451b;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f130451b.dispose();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.f130450a.onComplete();
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.f130450a.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.f130450a.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130451b = interfaceC34340b;
            this.f130450a.onSubscribe(this);
        }

        public a(Subscriber<? super T> subscriber) {
            this.f130450a = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j11) {
        }
    }

    @Override // io.reactivex.AbstractC34821j
    public void subscribeActual(Subscriber<? super T> subscriber) {
        this.f130449a.subscribe(new a(subscriber));
    }

    public C34507g0(AbstractC34882z<T> abstractC34882z) {
        this.f130449a = abstractC34882z;
    }
}
