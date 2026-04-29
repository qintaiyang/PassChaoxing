package p178d0;

import a0.a;
import a0.n;
import android.graphics.PointF;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5663i implements InterfaceC5667m<PointF, PointF> {

    /* renamed from: a */
    public final C5656b f17316a;

    /* renamed from: b */
    public final C5656b f17317b;

    @Override // p178d0.InterfaceC5667m
    /* renamed from: a */
    public a<PointF, PointF> mo19064a() {
        return new n(this.f17316a.mo19064a(), this.f17317b.mo19064a());
    }

    @Override // p178d0.InterfaceC5667m
    /* renamed from: b */
    public List<j0.a<PointF>> mo19065b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p178d0.InterfaceC5667m
    public boolean isStatic() {
        return this.f17316a.isStatic() && this.f17317b.isStatic();
    }

    public C5663i(C5656b c5656b, C5656b c5656b2) {
        this.f17316a = c5656b;
        this.f17317b = c5656b2;
    }
}
