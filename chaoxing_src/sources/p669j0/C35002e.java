package p669j0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35002e extends AbstractC35003f<PointF> {

    /* renamed from: g */
    public final PointF f132456g;

    public C35002e(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
        this.f132456g = new PointF();
    }

    @Override // p669j0.AbstractC35003f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public PointF mo139006e(PointF pointF, PointF pointF2, float f11) {
        this.f132456g.set(C33738i.m136665k(pointF.x, pointF2.x, f11), C33738i.m136665k(pointF.y, pointF2.y, f11));
        return this.f132456g;
    }

    public C35002e(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
        this.f132456g = new PointF();
    }

    @Override // p669j0.AbstractC35003f, p669j0.C35007j
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo47a(C34999b c34999b) {
        return super.mo47a(c34999b);
    }
}
