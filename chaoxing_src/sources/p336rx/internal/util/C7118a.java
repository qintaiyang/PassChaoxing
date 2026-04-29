package p336rx.internal.util;

import p336rx.InterfaceC6848f;
import p336rx.Notification;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7118a<T> implements InterfaceC6848f<T> {

    /* renamed from: a */
    public final InterfaceC6863b<Notification<? super T>> f22277a;

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22277a.call(Notification.m22410b());
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22277a.call(Notification.m22412d(th));
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22277a.call(Notification.m22413e(t9));
    }

    public C7118a(InterfaceC6863b<Notification<? super T>> interfaceC6863b) {
        this.f22277a = interfaceC6863b;
    }
}
