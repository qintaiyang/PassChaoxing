package p411z3;

import androidx.annotation.NonNull;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: z3.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7900n<Z> extends AbstractC7888b<Z> {

    /* renamed from: b */
    public final int f24664b;

    /* renamed from: c */
    public final int f24665c;

    public AbstractC7900n() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC7900n(int i9, int i10) {
        this.f24664b = i9;
        this.f24665c = i10;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: g */
    public final void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
        if (C2671n.m2175w(this.f24664b, this.f24665c)) {
            interfaceC7901o.mo2180d(this.f24664b, this.f24665c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f24664b + " and height: " + this.f24665c + ", either provide dimensions in the constructor or call override()");
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: h */
    public void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
    }
}
