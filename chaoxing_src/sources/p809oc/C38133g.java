package p809oc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tc.C40275f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: oc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38133g {

    /* renamed from: r */
    public static final float f140815r = 0.15f;

    /* renamed from: s */
    public static final int f140816s = 25;

    /* renamed from: t */
    public static final int f140817t = 30;

    /* renamed from: u */
    public static Bitmap f140818u;

    /* renamed from: v */
    public static Bitmap f140819v;

    /* renamed from: a */
    public Bitmap f140820a;

    /* renamed from: b */
    public Rect f140821b;

    /* renamed from: c */
    public RectF f140822c;

    /* renamed from: d */
    public Rect f140823d;

    /* renamed from: e */
    public RectF f140824e;

    /* renamed from: f */
    public RectF f140825f;

    /* renamed from: g */
    public RectF f140826g;

    /* renamed from: h */
    public Matrix f140827h;

    /* renamed from: k */
    public Paint f140830k;

    /* renamed from: n */
    public float f140833n;

    /* renamed from: o */
    public Paint f140834o;

    /* renamed from: p */
    public RectF f140835p;

    /* renamed from: q */
    public RectF f140836q;

    /* renamed from: i */
    public float f140828i = 0.0f;

    /* renamed from: j */
    public boolean f140829j = false;

    /* renamed from: l */
    public Paint f140831l = new Paint();

    /* renamed from: m */
    public Paint f140832m = new Paint();

    /* renamed from: a */
    public void m156999a(Canvas canvas) {
        canvas.drawBitmap(this.f140820a, this.f140827h, null);
        if (this.f140829j) {
            canvas.save();
            canvas.rotate(this.f140828i, this.f140826g.centerX(), this.f140826g.centerY());
            canvas.drawRoundRect(this.f140826g, 10.0f, 10.0f, this.f140832m);
            canvas.drawBitmap(f140818u, this.f140823d, this.f140824e, (Paint) null);
            canvas.drawBitmap(f140819v, this.f140823d, this.f140825f, (Paint) null);
            canvas.restore();
        }
    }

    /* renamed from: b */
    public void m157000b(Bitmap bitmap, View view) {
        this.f140820a = bitmap;
        this.f140821b = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int iMin = Math.min(bitmap.getWidth(), view.getWidth() >> 1);
        int height = (bitmap.getHeight() * iMin) / bitmap.getWidth();
        this.f140822c = new RectF((view.getWidth() >> 1) - (iMin >> 1), (view.getHeight() >> 1) - (height >> 1), r4 + iMin, r10 + height);
        Matrix matrix = new Matrix();
        this.f140827h = matrix;
        RectF rectF = this.f140822c;
        matrix.postTranslate(rectF.left, rectF.top);
        Matrix matrix2 = this.f140827h;
        float width = iMin / bitmap.getWidth();
        float height2 = height / bitmap.getHeight();
        RectF rectF2 = this.f140822c;
        matrix2.postScale(width, height2, rectF2.left, rectF2.top);
        this.f140833n = this.f140822c.width();
        this.f140829j = true;
        this.f140826g = new RectF(this.f140822c);
        m157001c();
        this.f140823d = new Rect(0, 0, f140818u.getWidth(), f140818u.getHeight());
        int width2 = f140818u.getWidth() >> 1;
        int height3 = f140818u.getHeight() >> 1;
        int width3 = f140819v.getWidth() >> 1;
        int height4 = f140819v.getHeight() >> 1;
        RectF rectF3 = this.f140826g;
        float f11 = rectF3.right;
        float f12 = width2;
        float f13 = rectF3.top;
        float f14 = height3;
        this.f140824e = new RectF(f11 - f12, f13 - f14, f11 + f12, f13 + f14);
        RectF rectF4 = this.f140826g;
        float f15 = rectF4.right;
        float f16 = width3;
        float f17 = rectF4.bottom;
        float f18 = height4;
        this.f140825f = new RectF(f15 - f16, f17 - f18, f15 + f16, f17 + f18);
        this.f140835p = new RectF(this.f140825f);
        this.f140836q = new RectF(this.f140824e);
    }

    /* renamed from: c */
    public final void m157001c() {
        RectF rectF = this.f140826g;
        rectF.left -= 25.0f;
        rectF.right += 25.0f;
        rectF.top -= 25.0f;
        rectF.bottom += 25.0f;
    }

    /* renamed from: d */
    public void m157002d(float f11, float f12) {
        this.f140827h.postTranslate(f11, f12);
        this.f140822c.offset(f11, f12);
        this.f140826g.offset(f11, f12);
        this.f140824e.offset(f11, f12);
        this.f140825f.offset(f11, f12);
        this.f140835p.offset(f11, f12);
        this.f140836q.offset(f11, f12);
    }

    /* renamed from: e */
    public void m157003e(float f11, float f12, float f13, float f14) {
        float fCenterX = this.f140822c.centerX();
        float fCenterY = this.f140822c.centerY();
        float fCenterX2 = this.f140835p.centerX();
        float fCenterY2 = this.f140835p.centerY();
        float f15 = f13 + fCenterX2;
        float f16 = f14 + fCenterY2;
        float f17 = fCenterX2 - fCenterX;
        float f18 = fCenterY2 - fCenterY;
        float f19 = f15 - fCenterX;
        float f21 = f16 - fCenterY;
        float fSqrt = (float) Math.sqrt((f17 * f17) + (f18 * f18));
        float fSqrt2 = (float) Math.sqrt((f19 * f19) + (f21 * f21));
        float f22 = fSqrt2 / fSqrt;
        if ((this.f140822c.width() * f22) / this.f140833n < 0.15f) {
            return;
        }
        this.f140827h.postScale(f22, f22, this.f140822c.centerX(), this.f140822c.centerY());
        C40275f.m163542d(this.f140822c, f22);
        this.f140826g.set(this.f140822c);
        m157001c();
        RectF rectF = this.f140825f;
        RectF rectF2 = this.f140826g;
        rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
        RectF rectF3 = this.f140824e;
        RectF rectF4 = this.f140826g;
        rectF3.offsetTo(rectF4.left - 30.0f, rectF4.top - 30.0f);
        RectF rectF5 = this.f140835p;
        RectF rectF6 = this.f140826g;
        rectF5.offsetTo(rectF6.right - 30.0f, rectF6.bottom - 30.0f);
        RectF rectF7 = this.f140836q;
        RectF rectF8 = this.f140826g;
        rectF7.offsetTo(rectF8.left - 30.0f, rectF8.top - 30.0f);
        double d11 = ((f17 * f19) + (f18 * f21)) / (fSqrt * fSqrt2);
        if (d11 > 1.0d || d11 < -1.0d) {
            return;
        }
        float degrees = ((f17 * f21) - (f19 * f18) > 0.0f ? 1 : -1) * ((float) Math.toDegrees(Math.acos(d11)));
        this.f140828i += degrees;
        this.f140827h.postRotate(degrees, this.f140822c.centerX(), this.f140822c.centerY());
        C40275f.m163541c(this.f140835p, this.f140822c.centerX(), this.f140822c.centerY(), this.f140828i);
        C40275f.m163541c(this.f140836q, this.f140822c.centerX(), this.f140822c.centerY(), this.f140828i);
    }

    public C38133g(Context context) {
        this.f140830k = new Paint();
        this.f140834o = new Paint();
        this.f140832m.setColor(-1);
        this.f140832m.setStyle(Paint.Style.STROKE);
        this.f140832m.setShadowLayer(6.0f, 1.0f, 1.0f, -7829368);
        this.f140832m.setAntiAlias(true);
        this.f140832m.setStrokeWidth(4.0f);
        Paint paint = new Paint();
        this.f140830k = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.f140830k.setAlpha(120);
        Paint paint2 = new Paint();
        this.f140834o = paint2;
        paint2.setColor(-16711936);
        this.f140834o.setAlpha(120);
        if (f140818u == null) {
            f140818u = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C7489R.drawable.image_edit_sticker_delete);
        }
        if (f140819v == null) {
            f140819v = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C7489R.drawable.image_edit_sticker_rotate);
        }
    }
}
