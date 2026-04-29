package b20;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2856a extends Animation {

    /* renamed from: a */
    public PointF f2840a;

    /* renamed from: b */
    public float f2841b;

    /* renamed from: c */
    public int f2842c;

    /* renamed from: d */
    public final Paint f2843d;

    /* renamed from: e */
    public float f2844e;

    /* renamed from: f */
    public float f2845f;

    /* renamed from: g */
    public PointF f2846g;

    /* renamed from: h */
    public PointF f2847h;

    /* renamed from: a */
    public void m3139a(Canvas canvas) {
        PointF pointF = this.f2846g;
        float f11 = pointF.x;
        float f12 = pointF.y;
        PointF pointF2 = this.f2847h;
        canvas.drawLine(f11, f12, pointF2.x, pointF2.y, this.f2843d);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f11, Transformation transformation) {
        float f12 = this.f2844e;
        m3141c(f12 + ((this.f2845f - f12) * f11));
    }

    /* renamed from: b */
    public void m3140b(int i11) {
        this.f2841b = (-new Random().nextInt(i11)) + i11;
    }

    /* renamed from: c */
    public void m3141c(float f11) {
        this.f2843d.setAlpha((int) (f11 * 255.0f));
    }

    /* renamed from: d */
    public void m3142d(int i11) {
        this.f2843d.setColor(i11);
    }

    /* renamed from: e */
    public void m3143e(int i11) {
        this.f2843d.setStrokeWidth(i11);
    }

    /* renamed from: f */
    public void m3144f(float f11, float f12) {
        this.f2844e = f11;
        this.f2845f = f12;
        super.start();
    }

    public C2856a(int i11, PointF pointF, PointF pointF2, int i12, int i13) {
        Paint paint = new Paint();
        this.f2843d = paint;
        this.f2844e = 1.0f;
        this.f2845f = 0.4f;
        this.f2842c = i11;
        this.f2840a = new PointF((pointF.x + pointF2.x) / 2.0f, (pointF.y + pointF2.y) / 2.0f);
        float f11 = pointF.x;
        PointF pointF3 = this.f2840a;
        this.f2846g = new PointF(f11 - pointF3.x, pointF.y - pointF3.y);
        float f12 = pointF2.x;
        PointF pointF4 = this.f2840a;
        this.f2847h = new PointF(f12 - pointF4.x, pointF2.y - pointF4.y);
        m3142d(i12);
        m3143e(i13);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
    }
}
