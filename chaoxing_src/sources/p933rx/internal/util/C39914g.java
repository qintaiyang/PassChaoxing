package p933rx.internal.util;

import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39914g<T> extends AbstractC39923l<T> {

    /* renamed from: f */
    public final InterfaceC39631f<? super T> f145551f;

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f145551f.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f145551f.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145551f.onNext(t11);
    }

    public C39914g(InterfaceC39631f<? super T> interfaceC39631f) {
        this.f145551f = interfaceC39631f;
    }
}
