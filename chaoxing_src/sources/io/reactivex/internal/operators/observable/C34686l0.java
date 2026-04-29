package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34686l0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Future<? extends T> f131382a;

    /* renamed from: b */
    public final long f131383b;

    /* renamed from: c */
    public final TimeUnit f131384c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(interfaceC34352g0);
        interfaceC34352g0.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            TimeUnit timeUnit = this.f131384c;
            deferredScalarDisposable.complete(C34394a.m138170g(timeUnit != null ? this.f131382a.get(this.f131383b, timeUnit) : this.f131382a.get(), "Future returned null"));
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            if (deferredScalarDisposable.isDisposed()) {
                return;
            }
            interfaceC34352g0.onError(th2);
        }
    }

    public C34686l0(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        this.f131382a = future;
        this.f131383b = j11;
        this.f131384c = timeUnit;
    }
}
