package p336rx.subscriptions;

import p336rx.InterfaceC7141m;
import p336rx.internal.subscriptions.SequentialSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7165c implements InterfaceC7141m {

    /* renamed from: a */
    public final SequentialSubscription f22498a = new SequentialSubscription();

    /* renamed from: a */
    public InterfaceC7141m m23960a() {
        return this.f22498a.current();
    }

    /* renamed from: b */
    public void m23961b(InterfaceC7141m interfaceC7141m) {
        if (interfaceC7141m == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        this.f22498a.replace(interfaceC7141m);
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22498a.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.f22498a.unsubscribe();
    }
}
