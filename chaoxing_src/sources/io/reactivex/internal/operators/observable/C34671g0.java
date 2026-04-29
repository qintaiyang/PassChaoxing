package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34671g0<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f131321a;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        try {
            th = (Throwable) C34394a.m138170g(this.f131321a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C34348a.m137958b(th);
        }
        EmptyDisposable.error(th, interfaceC34352g0);
    }

    public C34671g0(Callable<? extends Throwable> callable) {
        this.f131321a = callable;
    }
}
