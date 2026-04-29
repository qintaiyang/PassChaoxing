package p933rx.subscriptions;

import p933rx.InterfaceC39924m;
import p933rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39948c implements InterfaceC39924m {

    /* renamed from: a */
    public final SequentialSubscription f145722a = new SequentialSubscription();

    /* renamed from: a */
    public InterfaceC39924m m162406a() {
        return this.f145722a.current();
    }

    /* renamed from: b */
    public void m162407b(InterfaceC39924m interfaceC39924m) {
        if (interfaceC39924m == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        this.f145722a.replace(interfaceC39924m);
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145722a.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.f145722a.unsubscribe();
    }
}
