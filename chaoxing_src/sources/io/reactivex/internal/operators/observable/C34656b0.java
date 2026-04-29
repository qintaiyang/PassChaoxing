package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.observers.C34401g;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.observable.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34656b0<T> extends AbstractC34652a<T, T> {

    /* renamed from: b */
    public final InterfaceC39432g<? super InterfaceC34340b> f131236b;

    /* renamed from: c */
    public final InterfaceC39426a f131237c;

    @Override // io.reactivex.AbstractC34882z
    public void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0) {
        this.f131219a.subscribe(new C34401g(interfaceC34352g0, this.f131236b, this.f131237c));
    }

    public C34656b0(AbstractC34882z<T> abstractC34882z, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        super(abstractC34882z);
        this.f131236b = interfaceC39432g;
        this.f131237c = interfaceC39426a;
    }
}
