package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.InterfaceC34845f;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class EmptyCompletableObserver extends AtomicReference<InterfaceC34340b> implements InterfaceC34337d, InterfaceC34340b, InterfaceC34845f {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // io.reactivex.observers.InterfaceC34845f
    public boolean hasCustomOnError() {
        return false;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onError(Throwable th2) {
        lazySet(DisposableHelper.DISPOSED);
        C41128a.m166350Y(new OnErrorNotImplementedException(th2));
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.InterfaceC34337d
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this, interfaceC34340b);
    }
}
