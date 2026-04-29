package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34706s<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Callable<? extends InterfaceC34344e0<? extends T>> f131494a;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            ((InterfaceC34344e0) C34394a.m138170g(this.f131494a.call(), "null ObservableSource supplied")).subscribe(interfaceC34352g0);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34352g0);
        }
    }

    public C34706s(Callable<? extends InterfaceC34344e0<? extends T>> callable) {
        this.f131494a = callable;
    }
}
