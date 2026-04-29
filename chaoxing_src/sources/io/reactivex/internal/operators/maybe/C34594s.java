package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC34860q;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.maybe.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34594s<T> extends AbstractC34860q<T> {

    /* renamed from: a */
    public final Future<? extends T> f130861a;

    /* renamed from: b */
    public final long f130862b;

    /* renamed from: c */
    public final TimeUnit f130863c;

    public C34594s(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        this.f130861a = future;
        this.f130862b = j11;
        this.f130863c = timeUnit;
    }

    @Override // io.reactivex.AbstractC34860q
    public void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t) {
        T t11;
        InterfaceC34340b interfaceC34340bM137946b = C34341c.m137946b();
        interfaceC34876t.onSubscribe(interfaceC34340bM137946b);
        if (!interfaceC34340bM137946b.isDisposed()) {
            try {
                long j11 = this.f130862b;
                if (j11 <= 0) {
                    t11 = this.f130861a.get();
                } else {
                    t11 = this.f130861a.get(j11, this.f130863c);
                }
                if (!interfaceC34340bM137946b.isDisposed()) {
                    if (t11 == null) {
                        interfaceC34876t.onComplete();
                    } else {
                        interfaceC34876t.onSuccess(t11);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof ExecutionException) {
                    th = th.getCause();
                }
                C34348a.m137958b(th);
                if (!interfaceC34340bM137946b.isDisposed()) {
                    interfaceC34876t.onError(th);
                }
            }
        }
    }
}
