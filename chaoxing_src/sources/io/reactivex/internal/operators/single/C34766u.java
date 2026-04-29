package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34830n0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34766u<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34832o0<T> f131884a;

    /* renamed from: b */
    public final InterfaceC34830n0<? extends R, ? super T> f131885b;

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        try {
            this.f131884a.mo138075d((InterfaceC34826l0) C34394a.m138170g(this.f131885b.m138508a(interfaceC34826l0), "The onLift returned a null SingleObserver"));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34766u(InterfaceC34832o0<T> interfaceC34832o0, InterfaceC34830n0<? extends R, ? super T> interfaceC34830n0) {
        this.f131884a = interfaceC34832o0;
        this.f131885b = interfaceC34830n0;
    }
}
