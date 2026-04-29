package p336rx.internal.util;

import p336rx.InterfaceC6848f;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7126b<T> implements InterfaceC6848f<T> {

    /* renamed from: a */
    public final InterfaceC6863b<? super T> f22307a;

    /* renamed from: b */
    public final InterfaceC6863b<? super Throwable> f22308b;

    /* renamed from: c */
    public final InterfaceC6862a f22309c;

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22309c.call();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22308b.call(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22307a.call(t9);
    }

    public C7126b(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<? super Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
        this.f22307a = interfaceC6863b;
        this.f22308b = interfaceC6863b2;
        this.f22309c = interfaceC6862a;
    }
}
