package p1144z3;

import androidx.annotation.NonNull;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: z3.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41861n<Z> extends AbstractC41849b<Z> {

    /* renamed from: b */
    public final int f151938b;

    /* renamed from: c */
    public final int f151939c;

    public AbstractC41861n() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC41861n(int i11, int i12) {
        this.f151938b = i11;
        this.f151939c = i12;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: g */
    public final void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
        if (C3116n.m5106w(this.f151938b, this.f151939c)) {
            interfaceC41862o.mo5111d(this.f151938b, this.f151939c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f151938b + " and height: " + this.f151939c + ", either provide dimensions in the constructor or call override()");
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: h */
    public void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
    }
}
