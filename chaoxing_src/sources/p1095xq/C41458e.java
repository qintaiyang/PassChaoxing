package p1095xq;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p1131yq.C41757d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41458e extends AbstractC41454a {
    @Override // p1165zq.InterfaceC41968a
    /* renamed from: n */
    public void mo167819n(float dx2, float dy2) {
        mo167813u(-dx2, -dy2);
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: w */
    public void mo167815w(float sx2, float sy2) {
        this.f150753h.moveTo(sx2, sy2);
        PointF pointF = this.f150750e;
        pointF.x = sx2;
        pointF.y = sy2;
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: x */
    public Path mo167816x() {
        List<PointF> list = this.f150757l;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Path path = new Path();
        this.f150750e = this.f150757l.get(0);
        PointF pointF = this.f150757l.get(1);
        this.f150751f = pointF;
        PointF pointF2 = this.f150750e;
        float f11 = pointF2.x;
        float f12 = pointF.x;
        if (f11 < f12) {
            float f13 = pointF2.y;
            float f14 = pointF.y;
            if (f13 < f14) {
                path.addRect(f11, f13, f12, f14, Path.Direction.CCW);
                return path;
            }
            path.addRect(f11, f14, f12, f13, Path.Direction.CCW);
            return path;
        }
        float f15 = pointF2.y;
        float f16 = pointF.y;
        if (f15 < f16) {
            path.addRect(f12, f15, f11, f16, Path.Direction.CCW);
            return path;
        }
        path.addRect(f12, f16, f11, f15, Path.Direction.CCW);
        return path;
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: y */
    public void mo167817y(float x11, float y11) {
        this.f150757l.add(this.f150750e);
        this.f150753h.computeBounds(this.f150754i, true);
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: z */
    public void mo167818z(float sx2, float sy2, float ex2, float ey2) {
        float f11;
        float f12;
        float f13;
        if (Math.abs(this.f150750e.x - ex2) >= 2.0f || Math.abs(this.f150750e.y - ey2) >= 2.0f) {
            this.f150753h.reset();
            PointF pointF = this.f150750e;
            float f14 = pointF.x;
            if (f14 < ex2) {
                float f15 = pointF.y;
                if (f15 < ey2) {
                    f13 = ey2;
                    this.f150753h.addRect(f14, f15, ex2, f13, Path.Direction.CCW);
                    f12 = ex2;
                    f11 = f13;
                } else {
                    f11 = ey2;
                    this.f150753h.addRect(f14, f11, ex2, f15, Path.Direction.CCW);
                    f12 = ex2;
                }
            } else {
                f11 = ey2;
                f12 = ex2;
                float f16 = pointF.y;
                if (f16 < f11) {
                    f13 = f11;
                    this.f150753h.addRect(f12, f16, f14, f13, Path.Direction.CCW);
                    f11 = f13;
                } else {
                    this.f150753h.addRect(f12, f11, f14, f16, Path.Direction.CCW);
                }
            }
            PointF pointF2 = this.f150751f;
            pointF2.x = f12;
            pointF2.y = f11;
            if (this.f150757l.size() == 1) {
                this.f150757l.add(this.f150751f);
            }
            this.f150753h.computeBounds(this.f150754i, true);
        }
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: e */
    public C41757d mo167798e() {
        C41757d c41757dMo167798e = super.mo167798e();
        c41757dMo167798e.f151407f = "HighLight";
        return c41757dMo167798e;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: u */
    public void mo167813u(float dx2, float dy2) {
        super.mo167813u(dx2, dy2);
        PointF pointF = this.f150750e;
        pointF.x += dx2;
        pointF.y += dy2;
        PointF pointF2 = this.f150751f;
        pointF2.x += dx2;
        pointF2.y += dy2;
    }
}
