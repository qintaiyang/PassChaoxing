package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34879w;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34573e<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Callable<? extends InterfaceC34879w<? extends T>> f130798a;

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        try {
            ((InterfaceC34879w) C34394a.m138170g(this.f130798a.call(), "The maybeSupplier returned a null MaybeSource")).subscribe(interfaceC34876t);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34876t);
        }
    }

    public C34573e(Callable<? extends InterfaceC34879w<? extends T>> callable) {
        this.f130798a = callable;
    }
}
