package io.reactivex.internal.disposables;

import androidx.camera.view.C0959k;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.atomic.AtomicReference;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum DisposableHelper implements InterfaceC34340b {
    DISPOSED;

    public static boolean trySet(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34340b interfaceC34340b) {
        if (C0959k.m1530a(atomicReference, null, interfaceC34340b)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        interfaceC34340b.dispose();
        return false;
    }

    public static boolean validate(InterfaceC34340b interfaceC34340b, InterfaceC34340b interfaceC34340b2) {
        if (interfaceC34340b2 == null) {
            C41128a.m166350Y(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC34340b == null) {
            return true;
        }
        interfaceC34340b2.dispose();
        reportDisposableSet();
        return false;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return true;
    }

    public static boolean dispose(AtomicReference<InterfaceC34340b> atomicReference) {
        InterfaceC34340b andSet;
        InterfaceC34340b interfaceC34340b = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (interfaceC34340b == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(InterfaceC34340b interfaceC34340b) {
        return interfaceC34340b == DISPOSED;
    }

    public static void reportDisposableSet() {
        C41128a.m166350Y(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean setOnce(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34340b interfaceC34340b) {
        C34394a.m138170g(interfaceC34340b, "d is null");
        if (C0959k.m1530a(atomicReference, null, interfaceC34340b)) {
            return true;
        }
        interfaceC34340b.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean replace(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34340b interfaceC34340b) {
        InterfaceC34340b interfaceC34340b2;
        do {
            interfaceC34340b2 = atomicReference.get();
            if (interfaceC34340b2 == DISPOSED) {
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                    return false;
                }
                return false;
            }
        } while (!C0959k.m1530a(atomicReference, interfaceC34340b2, interfaceC34340b));
        return true;
    }

    public static boolean set(AtomicReference<InterfaceC34340b> atomicReference, InterfaceC34340b interfaceC34340b) {
        InterfaceC34340b interfaceC34340b2;
        do {
            interfaceC34340b2 = atomicReference.get();
            if (interfaceC34340b2 == DISPOSED) {
                if (interfaceC34340b != null) {
                    interfaceC34340b.dispose();
                    return false;
                }
                return false;
            }
        } while (!C0959k.m1530a(atomicReference, interfaceC34340b2, interfaceC34340b));
        if (interfaceC34340b2 != null) {
            interfaceC34340b2.dispose();
            return true;
        }
        return true;
    }
}
