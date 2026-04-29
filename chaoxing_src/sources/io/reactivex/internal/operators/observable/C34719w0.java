package io.reactivex.internal.operators.observable;

import io.reactivex.InterfaceC34338d0;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34719w0<R, T> extends AbstractC34652a<T, R> {

    /* renamed from: b */
    public final InterfaceC34338d0<? extends R, ? super T> f131554b;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super R> interfaceC34352g0) {
        try {
            this.f131219a.subscribe((InterfaceC34352g0) C34394a.m138170g(this.f131554b.m137937a(interfaceC34352g0), "Operator " + this.f131554b + " returned a null Observer"));
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public C34719w0(InterfaceC34344e0<T> interfaceC34344e0, InterfaceC34338d0<? extends R, ? super T> interfaceC34338d0) {
        super(interfaceC34344e0);
        this.f131554b = interfaceC34338d0;
    }
}
