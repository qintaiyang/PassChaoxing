package p242j0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6044e extends AbstractC6045f<PointF> {

    /* renamed from: g */
    public final PointF f18775g;

    public C6044e(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
        this.f18775g = new PointF();
    }

    @Override // p242j0.AbstractC6045f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public PointF mo20355e(PointF pointF, PointF pointF2, float f10) {
        this.f18775g.set(C6005i.m20236k(pointF.x, pointF2.x, f10), C6005i.m20236k(pointF.y, pointF2.y, f10));
        return this.f18775g;
    }

    public C6044e(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
        this.f18775g = new PointF();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.PointF, java.lang.Object] */
    @Override // p242j0.AbstractC6045f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ PointF mo20354a(C6041b<PointF> c6041b) {
        return super.mo20354a(c6041b);
    }
}
