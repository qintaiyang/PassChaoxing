package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import t40.InterfaceC40182f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MaybeToObservable<T> extends AbstractC34882z<T> implements InterfaceC40182f<T> {

    /* renamed from: a */
    public final InterfaceC34879w<T> f130767a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements InterfaceC34876t<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        InterfaceC34340b upstream;

        @Override // io.reactivex.InterfaceC34876t
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
                this.upstream = interfaceC34340b;
                this.downstream.onSubscribe(this);
            }
        }

        public MaybeToObservableObserver(InterfaceC34352g0<? super T> interfaceC34352g0) {
            super(interfaceC34352g0);
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onComplete() {
            complete();
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onError(Throwable th2) {
            error(th2);
        }

        @Override // io.reactivex.InterfaceC34876t
        public void onSuccess(T t11) {
            complete(t11);
        }
    }

    /* renamed from: f */
    public static <T> InterfaceC34876t<T> m138276f(InterfaceC34352g0<? super T> interfaceC34352g0) {
        return new MaybeToObservableObserver(interfaceC34352g0);
    }

    @Override // t40.InterfaceC40182f
    public InterfaceC34879w<T> source() {
        return this.f130767a;
    }

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f130767a.subscribe(m138276f(interfaceC34352g0));
    }

    public MaybeToObservable(InterfaceC34879w<T> interfaceC34879w) {
        this.f130767a = interfaceC34879w;
    }
}
