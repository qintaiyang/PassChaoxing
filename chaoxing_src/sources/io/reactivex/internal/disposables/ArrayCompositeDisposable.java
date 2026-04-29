package io.reactivex.internal.disposables;

import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ArrayCompositeDisposable extends AtomicReferenceArray<InterfaceC34340b> implements InterfaceC34340b {
    private static final long serialVersionUID = 2746389416410565408L;

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        InterfaceC34340b andSet;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i11 = 0; i11 < length; i11++) {
                InterfaceC34340b interfaceC34340b = get(i11);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (interfaceC34340b != disposableHelper && (andSet = getAndSet(i11, disposableHelper)) != disposableHelper && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return get(0) == DisposableHelper.DISPOSED;
    }

    public ArrayCompositeDisposable(int i11) {
        super(i11);
    }

    public InterfaceC34340b replaceResource(int i11, InterfaceC34340b interfaceC34340b) {
        InterfaceC34340b interfaceC34340b2;
        do {
            interfaceC34340b2 = get(i11);
            if (interfaceC34340b2 == DisposableHelper.DISPOSED) {
                interfaceC34340b.dispose();
                return null;
            }
        } while (!compareAndSet(i11, interfaceC34340b2, interfaceC34340b));
        return interfaceC34340b2;
    }

    public boolean setResource(int i11, InterfaceC34340b interfaceC34340b) {
        InterfaceC34340b interfaceC34340b2;
        do {
            interfaceC34340b2 = get(i11);
            if (interfaceC34340b2 == DisposableHelper.DISPOSED) {
                interfaceC34340b.dispose();
                return false;
            }
        } while (!compareAndSet(i11, interfaceC34340b2, interfaceC34340b));
        if (interfaceC34340b2 != null) {
            interfaceC34340b2.dispose();
            return true;
        }
        return true;
    }
}
