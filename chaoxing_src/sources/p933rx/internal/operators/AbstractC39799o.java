package p933rx.internal.operators;

import f90.C33015c;
import p933rx.AbstractC39923l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39799o<T, R> extends AbstractC39794n<T, R> {

    /* renamed from: n */
    public boolean f144882n;

    @Override // p933rx.internal.operators.AbstractC39794n, p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f144882n) {
            return;
        }
        this.f144882n = true;
        super.onCompleted();
    }

    @Override // p933rx.internal.operators.AbstractC39794n, p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        if (this.f144882n) {
            C33015c.m134136I(th2);
        } else {
            this.f144882n = true;
            super.onError(th2);
        }
    }

    public AbstractC39799o(AbstractC39923l<? super R> abstractC39923l) {
        super(abstractC39923l);
    }
}
