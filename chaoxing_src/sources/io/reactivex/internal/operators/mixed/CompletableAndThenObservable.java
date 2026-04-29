package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34351g;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompletableAndThenObservable<R> extends AbstractC34882z<R> {

    /* renamed from: a */
    public final InterfaceC34351g f130879a;

    /* renamed from: b */
    public final InterfaceC34344e0<? extends R> f130880b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AndThenObservableObserver<R> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<R>, InterfaceC34337d, InterfaceC34340b {
        private static final long serialVersionUID = -8948264376121066672L;
        final InterfaceC34352g0<? super R> downstream;
        InterfaceC34344e0<? extends R> other;

        @Override // io.reactivex.InterfaceC34352g0
        public void onComplete() {
            InterfaceC34344e0<? extends R> interfaceC34344e0 = this.other;
            if (interfaceC34344e0 == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                interfaceC34344e0.subscribe(this);
            }
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // io.reactivex.InterfaceC34352g0
        public void onNext(R r11) {
            this.downstream.onNext(r11);
        }

        public AndThenObservableObserver(InterfaceC34352g0<? super R> interfaceC34352g0, InterfaceC34344e0<? extends R> interfaceC34344e0) {
            this.other = interfaceC34344e0;
            this.downstream = interfaceC34352g0;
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
            DisposableHelper.replace(this, interfaceC34340b);
        }
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(interfaceC34352g0, this.f130880b);
        interfaceC34352g0.onSubscribe(andThenObservableObserver);
        this.f130879a.mo137903d(andThenObservableObserver);
    }

    public CompletableAndThenObservable(InterfaceC34351g interfaceC34351g, InterfaceC34344e0<? extends R> interfaceC34344e0) {
        this.f130879a = interfaceC34351g;
        this.f130880b = interfaceC34344e0;
    }
}
