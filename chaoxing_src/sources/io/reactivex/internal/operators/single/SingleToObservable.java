package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SingleToObservable<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131793a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements InterfaceC34826l0<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public SingleToObservableObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
            super(interfaceC34352g0);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            error(th2);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    /* renamed from: f */
    public static <T> InterfaceC34826l0<T> m138384f(InterfaceC34352g0<? super T> interfaceC34352g0) {
        return new SingleToObservableObserver(interfaceC34352g0);
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131793a.mo138075d(m138384f(interfaceC34352g0));
    }

    public SingleToObservable(InterfaceC34832o0<? extends T> interfaceC34832o0) {
        this.f131793a = interfaceC34832o0;
    }
}
