package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.C34341c;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34587l<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f130840a;

    public C34587l(Callable<? extends Throwable> callable) {
        this.f130840a = callable;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        interfaceC34876t.onSubscribe(C34341c.m137945a());
        try {
            th = (Throwable) C34394a.m138170g(this.f130840a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            C34348a.m137958b(th);
        }
        interfaceC34876t.onError(th);
    }
}
