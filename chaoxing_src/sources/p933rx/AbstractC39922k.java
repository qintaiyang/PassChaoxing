package p933rx;

import p933rx.internal.util.C39919l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39922k<T> implements InterfaceC39924m {

    /* renamed from: a */
    public final C39919l f145579a = new C39919l();

    /* renamed from: g */
    public abstract void mo135905g(T t11);

    public abstract void onError(Throwable th2);

    /* renamed from: f */
    public final void m162242f(InterfaceC39924m interfaceC39924m) {
        this.f145579a.m162238a(interfaceC39924m);
    }

    @Override // p933rx.InterfaceC39924m
    public final boolean isUnsubscribed() {
        return this.f145579a.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39924m
    public final void unsubscribe() {
        this.f145579a.unsubscribe();
    }
}
