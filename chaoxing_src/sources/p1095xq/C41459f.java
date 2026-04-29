package p1095xq;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import p1131yq.C41757d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41459f extends AbstractC41454a {
    @Override // p1165zq.InterfaceC41968a
    /* renamed from: n */
    public void mo167819n(float dx2, float dy2) {
        mo167813u(-dx2, -dy2);
    }

    /* renamed from: B */
    public final int m167820B() {
        Bitmap bitmap = this.f150749d;
        if (bitmap != null) {
            return bitmap.getWidth() / 2;
        }
        return 10;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    public Bitmap getBitmap() {
        return this.f150749d;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41971d
    public RectF getBounds() {
        if (this.f150749d != null) {
            PointF pointF = this.f150750e;
            float f11 = pointF.x;
            this.f150754i = new RectF(f11 - 10.0f, pointF.y - 10.0f, f11 + this.f150749d.getWidth() + 10.0f, this.f150750e.y + this.f150749d.getHeight() + 10.0f);
        }
        return this.f150754i;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: u */
    public void mo167813u(float dx2, float dy2) {
        PointF pointF = this.f150750e;
        pointF.x += dx2;
        pointF.y += dy2;
        getBounds();
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: v */
    public void mo167814v(Bitmap bitmap) {
        this.f150749d = bitmap;
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: w */
    public void mo167815w(float sx2, float sy2) {
        PointF pointF = this.f150750e;
        pointF.x = sx2;
        pointF.y = sy2;
        this.f150757l.add(pointF);
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: x */
    public Path mo167816x() {
        this.f150750e = this.f150757l.get(0);
        return new Path();
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    public void draw(Canvas canvas) {
        canvas.save();
        Bitmap bitmap = getBitmap();
        PointF pointF = this.f150750e;
        canvas.drawBitmap(bitmap, pointF.x, pointF.y, (Paint) null);
        canvas.restore();
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: e */
    public C41757d mo167798e() {
        C41757d c41757dMo167798e = super.mo167798e();
        c41757dMo167798e.f151407f = "Note";
        c41757dMo167798e.f151415n = this.f150752g;
        c41757dMo167798e.f151416o = 0;
        PointF pointF = c41757dMo167798e.f151410i;
        PointF pointF2 = this.f150750e;
        pointF.x = pointF2.x;
        pointF.y = pointF2.y;
        c41757dMo167798e.f151411j.x = pointF2.x + this.f150749d.getWidth();
        c41757dMo167798e.f151411j.y = this.f150750e.y + this.f150749d.getHeight();
        return c41757dMo167798e;
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41971d
    /* renamed from: h */
    public boolean mo167801h(float x11, float y11) {
        getBounds();
        return this.f150754i.contains(x11, y11);
    }

    @Override // p1095xq.AbstractC41454a, p1165zq.InterfaceC41968a
    /* renamed from: p */
    public Rect mo167808p() {
        getBounds();
        Rect rect = new Rect();
        rect.left = (int) mo167811s(this.f150754i.left);
        rect.top = (int) mo167809q(this.f150754i.top);
        rect.right = (int) mo167811s(this.f150754i.right);
        rect.bottom = (int) mo167809q(this.f150754i.bottom);
        return rect;
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: y */
    public void mo167817y(float x11, float y11) {
    }

    @Override // p1095xq.AbstractC41454a
    /* renamed from: z */
    public void mo167818z(float sx2, float sy2, float ex2, float ey2) {
    }
}
