package p933rx.internal.util;

import p933rx.AbstractC39923l;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39910c<T> extends AbstractC39923l<T> {

    /* renamed from: f */
    public final InterfaceC39646b<? super T> f145534f;

    /* renamed from: g */
    public final InterfaceC39646b<Throwable> f145535g;

    /* renamed from: h */
    public final InterfaceC39645a f145536h;

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145536h.call();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145535g.call(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145534f.call(t11);
    }

    public C39910c(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
        this.f145534f = interfaceC39646b;
        this.f145535g = interfaceC39646b2;
        this.f145536h = interfaceC39645a;
    }
}
