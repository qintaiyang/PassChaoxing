package io.reactivex.internal.observers;

import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39427b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class BiConsumerSingleObserver<T> extends AtomicReference<InterfaceC34340b> implements InterfaceC34826l0<T>, InterfaceC34340b {
    private static final long serialVersionUID = 4943102778943297569L;
    final InterfaceC39427b<? super T, ? super Throwable> onCallback;

    @Override // io.reactivex.InterfaceC34826l0
    public void onError(Throwable th2) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            this.onCallback.accept(null, th2);
        } catch (Throwable th3) {
            C34348a.m137958b(th3);
            C41128a.m166350Y(new CompositeException(th2, th3));
        }
    }

    @Override // io.reactivex.InterfaceC34826l0
    public void onSuccess(T t11) {
        try {
            lazySet(DisposableHelper.DISPOSED);
            this.onCallback.accept(t11, null);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
        }
    }

    public BiConsumerSingleObserver(InterfaceC39427b<? super T, ? super Throwable> interfaceC39427b) {
        this.onCallback = interfaceC39427b;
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

    @Override // io.reactivex.InterfaceC34826l0
    public void onSubscribe(InterfaceC34340b interfaceC34340b) {
        DisposableHelper.setOnce(this, interfaceC34340b);
    }
}
