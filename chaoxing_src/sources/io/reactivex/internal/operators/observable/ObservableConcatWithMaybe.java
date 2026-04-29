package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatWithMaybe<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34879w<? extends T> f130994b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatWithObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34876t<T>, InterfaceC34340b {
        private static final long serialVersionUID = -1953724749712440952L;
        final InterfaceC34352g0<? super T> downstream;
        boolean inMaybe;
        InterfaceC34879w<? extends T> other;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            if (this.inMaybe) {
                this.downstream.onComplete();
                return;
            }
            this.inMaybe = true;
            DisposableHelper.replace(this, null);
            InterfaceC34879w<? extends T> interfaceC34879w = this.other;
            this.other = null;
            interfaceC34879w.subscribe(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            this.downstream.onNext(t11);
            this.downstream.onComplete();
        }

        public ConcatWithObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34879w<? extends T> interfaceC34879w) {
            this.downstream = interfaceC34352g0;
            this.other = interfaceC34879w;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.setOnce(this, interfaceC34340b) && !this.inMaybe) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new ConcatWithObserver(interfaceC34352g0, this.f130994b));
    }

    public ObservableConcatWithMaybe(AbstractC34882z<T> abstractC34882z, InterfaceC34879w<? extends T> interfaceC34879w) {
        super(abstractC34882z);
        this.f130994b = interfaceC34879w;
    }
}
