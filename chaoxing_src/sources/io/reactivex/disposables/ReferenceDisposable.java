package io.reactivex.disposables;

import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
abstract class ReferenceDisposable<T> extends AtomicReference<T> implements InterfaceC34340b {
    private static final long serialVersionUID = 6537757548749041217L;

    public abstract void onDisposed(@InterfaceC38909e T t11);

    public ReferenceDisposable(T t11) {
        super(C34394a.m138170g(t11, "value is null"));
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final void dispose() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public final boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
