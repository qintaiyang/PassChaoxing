package p001a0;

import android.graphics.PointF;
import java.util.List;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0010k extends AbstractC0006g<PointF> {

    /* renamed from: i */
    public final PointF f52i;

    @Override // p001a0.AbstractC0000a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo26j(C34998a<PointF> c34998a, float f11, float f12, float f13) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = c34998a.f132434b;
        if (pointF3 == null || (pointF = c34998a.f132435c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        C35007j<A> c35007j = this.f22e;
        if (c35007j != 0 && (pointF2 = (PointF) c35007j.m139016b(c34998a.f132439g, c34998a.f132440h.floatValue(), pointF4, pointF5, f11, m21e(), m22f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f52i;
        float f14 = pointF4.x;
        float f15 = f14 + (f12 * (pointF5.x - f14));
        float f16 = pointF4.y;
        pointF6.set(f15, f16 + (f13 * (pointF5.y - f16)));
        return this.f52i;
    }

    public C0010k(List<C34998a<PointF>> list) {
        super(list);
        this.f52i = new PointF();
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo25i(C34998a<PointF> c34998a, float f11) {
        return mo26j(c34998a, f11, f11, f11);
    }
}
