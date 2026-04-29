package p933rx.internal.util;

import p933rx.InterfaceC39631f;
import p933rx.Notification;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39901a<T> implements InterfaceC39631f<T> {

    /* renamed from: a */
    public final InterfaceC39646b<Notification<? super T>> f145501a;

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145501a.call(Notification.m160856b());
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145501a.call(Notification.m160858d(th2));
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145501a.call(Notification.m160859e(t11));
    }

    public C39901a(InterfaceC39646b<Notification<? super T>> interfaceC39646b) {
        this.f145501a = interfaceC39646b;
    }
}
