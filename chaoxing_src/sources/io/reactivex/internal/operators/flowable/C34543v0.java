package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.operators.flowable.C34541u0;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import r40.InterfaceC39428c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34543v0<T, R> extends AbstractC34356i0<R> {

    /* renamed from: a */
    public final Publisher<T> f130639a;

    /* renamed from: b */
    public final Callable<R> f130640b;

    /* renamed from: c */
    public final InterfaceC39428c<R, ? super T, R> f130641c;

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super R> interfaceC34826l0) {
        try {
            this.f130639a.subscribe(new C34541u0.a(interfaceC34826l0, this.f130641c, C34394a.m138170g(this.f130640b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            EmptyDisposable.error(th2, interfaceC34826l0);
        }
    }

    public C34543v0(Publisher<T> publisher, Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        this.f130639a = publisher;
        this.f130640b = callable;
        this.f130641c = interfaceC39428c;
    }
}
