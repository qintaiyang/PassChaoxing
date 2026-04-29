package io.reactivex.internal.disposables;

import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequentialDisposable extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable() {
    }

    public SequentialDisposable(InterfaceC34340b interfaceC34340b) {
        lazySet(interfaceC34340b);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean replace(InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.replace(this, interfaceC34340b);
    }

    public boolean update(InterfaceC34340b interfaceC34340b) {
        return DisposableHelper.set(this, interfaceC34340b);
    }
}
