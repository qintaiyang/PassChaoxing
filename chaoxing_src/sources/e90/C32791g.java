package e90;

import p933rx.AbstractC39923l;
import p933rx.InterfaceC39631f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32791g<T> extends AbstractC39923l<T> {

    /* renamed from: f */
    public final InterfaceC39631f<T> f126400f;

    public C32791g(AbstractC39923l<? super T> abstractC39923l) {
        this(abstractC39923l, true);
    }

    public C32791g(AbstractC39923l<? super T> abstractC39923l, boolean z11) {
        super(abstractC39923l, z11);
        this.f126400f = new C32790f(abstractC39923l);
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        this.f126400f.onCompleted();
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f126400f.onError(th2);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f126400f.onNext(t11);
    }
}
