package io.reactivex.internal.operators.maybe;

import io.reactivex.InterfaceC34876t;
import io.reactivex.InterfaceC34878v;
import io.reactivex.InterfaceC34879w;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34568b0<T, R> extends AbstractC34565a<T, R> {

    /* renamed from: b */
    public final InterfaceC34878v<? extends R, ? super T> f130784b;

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super R> interfaceC34876t) {
        try {
            this.f130777a.subscribe((InterfaceC34876t) C34394a.m138170g(this.f130784b.m138796a(interfaceC34876t), "The operator returned a null MaybeObserver"));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34876t);
        }
    }

    public C34568b0(InterfaceC34879w<T> interfaceC34879w, InterfaceC34878v<? extends R, ? super T> interfaceC34878v) {
        super(interfaceC34879w);
        this.f130784b = interfaceC34878v;
    }
}
