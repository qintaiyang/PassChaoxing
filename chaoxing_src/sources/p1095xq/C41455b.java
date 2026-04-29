package p1095xq;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p1131yq.C41757d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41455b extends AbstractC41454a {
    @Override // p1165zq.InterfaceC41968a
    /* renamed from: n */
    public void mo167819n(float dx2, float dy2) {
        mo167813u(-dx2, -dy2);
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41971d
    /* renamed from: h */
    public boolean mo167801h(float x11, float y11) {
        this.f150753h.computeBounds(this.f150754i, true);
        RectF rectF = new RectF(this.f150754i);
        rectF.left -= 10.0f;
        rectF.top -= 10.0f;
        rectF.right += 10.0f;
        rectF.bottom += 10.0f;
        return rectF.contains(x11, y11);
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
        PointF pointF = this.f150757l.get(0);
        float f11 = pointF.x;
        float f12 = pointF.y;
        path.moveTo(f11, f12);
        for (int i11 = 1; i11 < this.f150757l.size(); i11++) {
            PointF pointF2 = this.f150757l.get(i11);
            path.quadTo(f11, f12, (pointF2.x + f11) / 2.0f, (pointF2.y + f12) / 2.0f);
            f11 = pointF2.x;
            f12 = pointF2.y;
        }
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
        this.f150753h.quadTo(sx2, sy2, (sx2 + ex2) / 2.0f, (sy2 + ey2) / 2.0f);
        this.f150757l.add(new PointF(ex2, ey2));
        this.f150753h.computeBounds(this.f150754i, true);
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: e */
    public C41757d mo167798e() {
        C41757d c41757dMo167798e = super.mo167798e();
        c41757dMo167798e.f151407f = "FreedomLine";
        c41757dMo167798e.f151414m = this.f150757l;
        return c41757dMo167798e;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: u */
    public void mo167813u(float dx2, float dy2) {
        super.mo167813u(dx2, dy2);
        for (PointF pointF : this.f150757l) {
            pointF.x += dx2;
            pointF.y += dy2;
        }
    }
}
