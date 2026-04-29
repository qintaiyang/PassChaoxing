package p336rx.internal.operators;

import f90.C5874c;
import p336rx.AbstractC7140l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7016o<T, R> extends AbstractC7011n<T, R> {

    /* renamed from: n */
    public boolean f21658n;

    @Override // p336rx.internal.operators.AbstractC7011n, p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f21658n) {
            return;
        }
        this.f21658n = true;
        super.onCompleted();
    }

    @Override // p336rx.internal.operators.AbstractC7011n, p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        if (this.f21658n) {
            C5874c.m19755I(th);
        } else {
            this.f21658n = true;
            super.onError(th);
        }
    }

    public AbstractC7016o(AbstractC7140l<? super R> abstractC7140l) {
        super(abstractC7140l);
    }
}
