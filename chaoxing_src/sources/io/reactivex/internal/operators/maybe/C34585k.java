package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.C34341c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34585k<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Throwable f130836a;

    public C34585k(Throwable th2) {
        this.f130836a = th2;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        interfaceC34876t.onSubscribe(C34341c.m137945a());
        interfaceC34876t.onError(this.f130836a);
    }
}
