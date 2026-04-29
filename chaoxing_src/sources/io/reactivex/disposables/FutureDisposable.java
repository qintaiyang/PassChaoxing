package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class FutureDisposable extends AtomicReference<Future<?>> implements InterfaceC34340b {
    private static final long serialVersionUID = 6545242830671168775L;
    private final boolean allowInterrupt;

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.allowInterrupt);
        }
    }

    public FutureDisposable(Future<?> future, boolean z11) {
        super(future);
        this.allowInterrupt = z11;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        Future<?> future = get();
        if (future != null && !future.isDone()) {
            return false;
        }
        return true;
    }
}
