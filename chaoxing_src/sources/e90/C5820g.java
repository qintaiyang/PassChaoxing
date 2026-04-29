package e90;

import p336rx.AbstractC7140l;
import p336rx.InterfaceC6848f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5820g<T> extends AbstractC7140l<T> {

    /* renamed from: f */
    public final InterfaceC6848f<T> f18259f;

    public C5820g(AbstractC7140l<? super T> abstractC7140l) {
        this(abstractC7140l, true);
    }

    public C5820g(AbstractC7140l<? super T> abstractC7140l, boolean z9) {
        super(abstractC7140l, z9);
        this.f18259f = new C5819f(abstractC7140l);
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        this.f18259f.onCompleted();
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f18259f.onError(th);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f18259f.onNext(t9);
    }
}
