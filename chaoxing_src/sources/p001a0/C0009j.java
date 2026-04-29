package p001a0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0009j extends AbstractC0006g<PointF> {

    /* renamed from: i */
    public final PointF f48i;

    /* renamed from: j */
    public final float[] f49j;

    /* renamed from: k */
    public final PathMeasure f50k;

    /* renamed from: l */
    public C0008i f51l;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo25i(C34998a<PointF> c34998a, float f11) {
        float f12;
        C0008i c0008i = (C0008i) c34998a;
        Path pathM60j = c0008i.m60j();
        if (pathM60j == null) {
            return c34998a.f132434b;
        }
        C35007j<A> c35007j = this.f22e;
        if (c35007j != 0) {
            f12 = f11;
            PointF pointF = (PointF) c35007j.m139016b(c0008i.f132439g, c0008i.f132440h.floatValue(), (PointF) c0008i.f132434b, (PointF) c0008i.f132435c, m21e(), f12, m22f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f12 = f11;
        }
        if (this.f51l != c0008i) {
            this.f50k.setPath(pathM60j, false);
            this.f51l = c0008i;
        }
        PathMeasure pathMeasure = this.f50k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f12, this.f49j, null);
        PointF pointF2 = this.f48i;
        float[] fArr = this.f49j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f48i;
    }

    public C0009j(List<? extends C34998a<PointF>> list) {
        super(list);
        this.f48i = new PointF();
        this.f49j = new float[2];
        this.f50k = new PathMeasure();
    }
}
