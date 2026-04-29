package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.Callable;
import p001a0.AbstractC0000a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34761p<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final Callable<? extends T> f131872a;

    public C34761p(Callable<? extends T> callable) {
        this.f131872a = callable;
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        InterfaceC34340b interfaceC34340bM137946b = C34341c.m137946b();
        interfaceC34826l0.onSubscribe(interfaceC34340bM137946b);
        if (!interfaceC34340bM137946b.isDisposed()) {
            try {
                AbstractC0000a.b bVar = (Object) C34394a.m138170g(this.f131872a.call(), "The callable returned a null value");
                if (!interfaceC34340bM137946b.isDisposed()) {
                    interfaceC34826l0.onSuccess(bVar);
                }
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                if (!interfaceC34340bM137946b.isDisposed()) {
                    interfaceC34826l0.onError(th2);
                } else {
                    C41128a.m166350Y(th2);
                }
            }
        }
    }
}
