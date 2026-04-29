package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34748c<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final Callable<? extends InterfaceC34832o0<? extends T>> f131815a;

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        try {
            ((InterfaceC34832o0) C34394a.m138170g(this.f131815a.call(), "The singleSupplier returned a null SingleSource")).mo138075d(interfaceC34826l0);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34748c(Callable<? extends InterfaceC34832o0<? extends T>> callable) {
        this.f131815a = callable;
    }
}
