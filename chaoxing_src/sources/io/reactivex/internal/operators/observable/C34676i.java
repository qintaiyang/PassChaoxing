package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicInteger;
import r40.InterfaceC39432g;
import u40.AbstractC40440a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34676i<T> extends AbstractC34882z<T> {

    /* renamed from: a */
    public final AbstractC40440a<? extends T> f131339a;

    /* renamed from: b */
    public final int f131340b;

    /* renamed from: c */
    public final InterfaceC39432g<? super InterfaceC34340b> f131341c;

    /* renamed from: d */
    public final AtomicInteger f131342d = new AtomicInteger();

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131339a.subscribe((InterfaceC34352g0<? super Object>) interfaceC34352g0);
        if (this.f131342d.incrementAndGet() == this.f131340b) {
            this.f131339a.mo138325j(this.f131341c);
        }
    }

    public C34676i(AbstractC40440a<? extends T> abstractC40440a, int i11, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        this.f131339a = abstractC40440a;
        this.f131340b = i11;
        this.f131341c = interfaceC39432g;
    }
}
