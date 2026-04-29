package p336rx.internal.util;

import p336rx.AbstractC7140l;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7127c<T> extends AbstractC7140l<T> {

    /* renamed from: f */
    public final InterfaceC6863b<? super T> f22310f;

    /* renamed from: g */
    public final InterfaceC6863b<Throwable> f22311g;

    /* renamed from: h */
    public final InterfaceC6862a f22312h;

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22312h.call();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22311g.call(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22310f.call(t9);
    }

    public C7127c(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
        this.f22310f = interfaceC6863b;
        this.f22311g = interfaceC6863b2;
        this.f22312h = interfaceC6862a;
    }
}
