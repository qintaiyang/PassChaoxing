package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements InterfaceC34352g0<T> {
    private static final long serialVersionUID = -266195175408988651L;
    protected InterfaceC34340b upstream;

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        this.value = null;
        error(th2);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        T t11 = this.value;
        if (t11 == null) {
            complete();
        } else {
            this.value = null;
            complete(t11);
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.validate(this.upstream, interfaceC34340b)) {
            this.upstream = interfaceC34340b;
            this.downstream.onSubscribe(this);
        }
    }

    public DeferredScalarObserver(InterfaceC34352g0<? super R> interfaceC34352g0) {
        super(interfaceC34352g0);
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }
}
