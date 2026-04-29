package p336rx.internal.util;

import p336rx.AbstractC7140l;
import p336rx.InterfaceC6848f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7131g<T> extends AbstractC7140l<T> {

    /* renamed from: f */
    public final InterfaceC6848f<? super T> f22327f;

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f22327f.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f22327f.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22327f.onNext(t9);
    }

    public C7131g(InterfaceC6848f<? super T> interfaceC6848f) {
        this.f22327f = interfaceC6848f;
    }
}
