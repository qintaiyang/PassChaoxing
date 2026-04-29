package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.observable.C34669f1;
import java.util.concurrent.Callable;
import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34672g1<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final InterfaceC34344e0<T> f131322a;

    /* renamed from: b */
    public final Callable<R> f131323b;

    /* renamed from: c */
    public final InterfaceC39428c<R, ? super T, R> f131324c;

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        try {
            this.f131322a.subscribe(new C34669f1.a(interfaceC34826l0, this.f131324c, C34394a.m138170g(this.f131323b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34672g1(InterfaceC34344e0<T> interfaceC34344e0, Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        this.f131322a = interfaceC34344e0;
        this.f131323b = callable;
        this.f131324c = interfaceC39428c;
    }
}
