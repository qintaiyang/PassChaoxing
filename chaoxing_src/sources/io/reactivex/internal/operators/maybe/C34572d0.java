package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34356i0;
import io.reactivex.AbstractC34860q;
import io.reactivex.C34881y;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.internal.operators.mixed.C34602a;
import p40.InterfaceC38908d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38908d
/* renamed from: io.reactivex.internal.operators.maybe.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34572d0<T> extends AbstractC34356i0<C34881y<T>> {

    /* renamed from: a */
    public final AbstractC34860q<T> f130797a;

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super C34881y<T>> interfaceC34826l0) {
        this.f130797a.subscribe(new C34602a(interfaceC34826l0));
    }

    public C34572d0(AbstractC34860q<T> abstractC34860q) {
        this.f130797a = abstractC34860q;
    }
}
