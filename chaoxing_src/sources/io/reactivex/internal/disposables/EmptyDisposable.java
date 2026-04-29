package io.reactivex.internal.disposables;

import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34876t;
import p40.InterfaceC38910f;
import t40.InterfaceC40186j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum EmptyDisposable implements InterfaceC40186j<Object> {
    INSTANCE,
    NEVER;

    public static void complete(InterfaceC34352g0<?> interfaceC34352g0) {
        interfaceC34352g0.onSubscribe(INSTANCE);
        interfaceC34352g0.onComplete();
    }

    public static void error(Throwable th2, InterfaceC34352g0<?> interfaceC34352g0) {
        interfaceC34352g0.onSubscribe(INSTANCE);
        interfaceC34352g0.onError(th2);
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        return true;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // t40.InterfaceC40191o
    @InterfaceC38910f
    public Object poll() throws Exception {
        return null;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // t40.InterfaceC40187k
    public int requestFusion(int i11) {
        return i11 & 2;
    }

    public static void complete(InterfaceC34876t<?> interfaceC34876t) {
        interfaceC34876t.onSubscribe(INSTANCE);
        interfaceC34876t.onComplete();
    }

    public static void error(Throwable th2, InterfaceC34337d interfaceC34337d) {
        interfaceC34337d.onSubscribe(INSTANCE);
        interfaceC34337d.onError(th2);
    }

    public static void complete(InterfaceC34337d interfaceC34337d) {
        interfaceC34337d.onSubscribe(INSTANCE);
        interfaceC34337d.onComplete();
    }

    public static void error(Throwable th2, InterfaceC34826l0<?> interfaceC34826l0) {
        interfaceC34826l0.onSubscribe(INSTANCE);
        interfaceC34826l0.onError(th2);
    }

    public static void error(Throwable th2, InterfaceC34876t<?> interfaceC34876t) {
        interfaceC34876t.onSubscribe(INSTANCE);
        interfaceC34876t.onError(th2);
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
    }
}
