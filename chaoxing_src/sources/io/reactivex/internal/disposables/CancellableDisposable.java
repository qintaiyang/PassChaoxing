package io.reactivex.internal.disposables;

import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import java.util.concurrent.atomic.AtomicReference;
import r40.InterfaceC39431f;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CancellableDisposable extends AtomicReference<InterfaceC39431f> implements InterfaceC34340b {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(InterfaceC39431f interfaceC39431f) {
        super(interfaceC39431f);
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        InterfaceC39431f andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e11) {
                C34348a.m137958b(e11);
                C41128a.m166350Y(e11);
            }
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
