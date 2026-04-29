package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34695o0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131442a;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131442a.subscribe(interfaceC34352g0);
    }

    public C34695o0(InterfaceC34344e0<T> interfaceC34344e0) {
        this.f131442a = interfaceC34344e0;
    }
}
