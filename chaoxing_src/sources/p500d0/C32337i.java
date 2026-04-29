package p500d0;

import android.graphics.PointF;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0013n;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32337i implements InterfaceC32341m<PointF, PointF> {

    /* renamed from: a */
    public final C32330b f124956a;

    /* renamed from: b */
    public final C32330b f124957b;

    @Override // p500d0.InterfaceC32341m
    /* renamed from: a */
    public AbstractC0000a<PointF, PointF> mo131785a() {
        return new C0013n(this.f124956a.mo131785a(), this.f124957b.mo131785a());
    }

    @Override // p500d0.InterfaceC32341m
    /* renamed from: b */
    public List<C34998a<PointF>> mo131786b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p500d0.InterfaceC32341m
    public boolean isStatic() {
        return this.f124956a.isStatic() && this.f124957b.isStatic();
    }

    public C32337i(C32330b c32330b, C32330b c32330b2) {
        this.f124956a = c32330b;
        this.f124957b = c32330b2;
    }
}
