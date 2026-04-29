package p933rx.internal.util;

import p933rx.InterfaceC39631f;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39909b<T> implements InterfaceC39631f<T> {

    /* renamed from: a */
    public final InterfaceC39646b<? super T> f145531a;

    /* renamed from: b */
    public final InterfaceC39646b<? super Throwable> f145532b;

    /* renamed from: c */
    public final InterfaceC39645a f145533c;

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145533c.call();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145532b.call(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145531a.call(t11);
    }

    public C39909b(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<? super Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
        this.f145531a = interfaceC39646b;
        this.f145532b = interfaceC39646b2;
        this.f145533c = interfaceC39645a;
    }
}
