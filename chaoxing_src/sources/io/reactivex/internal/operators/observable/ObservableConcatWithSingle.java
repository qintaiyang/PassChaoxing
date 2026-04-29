package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableConcatWithSingle<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC34832o0<? extends T> f130995b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ConcatWithObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34826l0<T>, InterfaceC34340b {
        private static final long serialVersionUID = -1953724749712440952L;
        final InterfaceC34352g0<? super T> downstream;
        boolean inSingle;
        InterfaceC34832o0<? extends T> other;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            this.inSingle = true;
            DisposableHelper.replace(this, null);
            InterfaceC34832o0<? extends T> interfaceC34832o0 = this.other;
            this.other = null;
            interfaceC34832o0.mo138075d(this);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(T t11) {
            this.downstream.onNext(t11);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            this.downstream.onNext(t11);
            this.downstream.onComplete();
        }

        public ConcatWithObserver(InterfaceC34352g0<? super T> interfaceC34352g0, InterfaceC34832o0<? extends T> interfaceC34832o0) {
            this.downstream = interfaceC34352g0;
            this.other = interfaceC34832o0;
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
            if (DisposableHelper.setOnce(this, interfaceC34340b) && !this.inSingle) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new ConcatWithObserver(interfaceC34352g0, this.f130995b));
    }

    public ObservableConcatWithSingle(AbstractC34882z<T> abstractC34882z, InterfaceC34832o0<? extends T> interfaceC34832o0) {
        super(abstractC34882z);
        this.f130995b = interfaceC34832o0;
    }
}
