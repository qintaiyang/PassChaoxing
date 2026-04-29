package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34352g0<T>, InterfaceC34340b {
    private static final long serialVersionUID = -8612022020200669122L;
    final InterfaceC34352g0<? super T> downstream;
    final AtomicReference<InterfaceC34340b> upstream = new AtomicReference<>();

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(T t11) {
        this.downstream.onNext(t11);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        if (DisposableHelper.setOnce(this.upstream, interfaceC34340b)) {
            this.downstream.onSubscribe(this);
        }
    }

    public ObserverResourceWrapper(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.downstream = interfaceC34352g0;
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        dispose();
        this.downstream.onComplete();
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(Throwable th2) {
        dispose();
        this.downstream.onError(th2);
    }

    public void setResource(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.set(this, interfaceC34340b);
    }
}
