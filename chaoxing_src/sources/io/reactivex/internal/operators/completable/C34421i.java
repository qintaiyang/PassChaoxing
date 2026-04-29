package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC34329a;
import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import r40.InterfaceC39426a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34421i extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC39426a f129999a;

    public C34421i(InterfaceC39426a interfaceC39426a) {
        this.f129999a = interfaceC39426a;
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        InterfaceC34340b interfaceC34340bM137946b = C34341c.m137946b();
        interfaceC34337d.onSubscribe(interfaceC34340bM137946b);
        try {
            this.f129999a.run();
            if (!interfaceC34340bM137946b.isDisposed()) {
                interfaceC34337d.onComplete();
            }
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            if (!interfaceC34340bM137946b.isDisposed()) {
                interfaceC34337d.onError(th2);
            } else {
                C41128a.m166350Y(th2);
            }
        }
    }
}
