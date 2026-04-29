package p336rx;

import p336rx.internal.util.C7136l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7139k<T> implements InterfaceC7141m {

    /* renamed from: a */
    public final C7136l f22355a = new C7136l();

    /* renamed from: g */
    public abstract void mo20180g(T t9);

    public abstract void onError(Throwable th);

    /* renamed from: f */
    public final void m23796f(InterfaceC7141m interfaceC7141m) {
        this.f22355a.m23792a(interfaceC7141m);
    }

    @Override // p336rx.InterfaceC7141m
    public final boolean isUnsubscribed() {
        return this.f22355a.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC7141m
    public final void unsubscribe() {
        this.f22355a.unsubscribe();
    }
}
