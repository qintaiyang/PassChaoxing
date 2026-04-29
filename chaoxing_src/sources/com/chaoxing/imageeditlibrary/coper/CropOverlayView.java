package com.chaoxing.imageeditlibrary.coper;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.chaoxing.imageeditlibrary.coper.CropImageView;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropOverlayView extends View {

    /* renamed from: A */
    public final Rect f23877A;

    /* renamed from: B */
    public boolean f23878B;

    /* renamed from: C */
    public Integer f23879C;

    /* renamed from: a */
    public ScaleGestureDetector f23880a;

    /* renamed from: b */
    public boolean f23881b;

    /* renamed from: c */
    public final C7511d f23882c;

    /* renamed from: d */
    public InterfaceC7505b f23883d;

    /* renamed from: e */
    public final RectF f23884e;

    /* renamed from: f */
    public Paint f23885f;

    /* renamed from: g */
    public Paint f23886g;

    /* renamed from: h */
    public Paint f23887h;

    /* renamed from: i */
    public Paint f23888i;

    /* renamed from: j */
    public Path f23889j;

    /* renamed from: k */
    public final float[] f23890k;

    /* renamed from: l */
    public final RectF f23891l;

    /* renamed from: m */
    public int f23892m;

    /* renamed from: n */
    public int f23893n;

    /* renamed from: o */
    public float f23894o;

    /* renamed from: p */
    public float f23895p;

    /* renamed from: q */
    public float f23896q;

    /* renamed from: r */
    public float f23897r;

    /* renamed from: s */
    public float f23898s;

    /* renamed from: t */
    public CropWindowMoveHandler f23899t;

    /* renamed from: u */
    public boolean f23900u;

    /* renamed from: v */
    public int f23901v;

    /* renamed from: w */
    public int f23902w;

    /* renamed from: x */
    public float f23903x;

    /* renamed from: y */
    public CropImageView.Guidelines f23904y;

    /* renamed from: z */
    public CropImageView.CropShape f23905z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropOverlayView$b */
    public interface InterfaceC7505b {
        /* renamed from: a */
        void mo27992a(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropOverlayView$c */
    public class C7506c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C7506c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        @TargetApi(11)
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rectFM28077h = CropOverlayView.this.f23882c.m28077h();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f11 = focusY - currentSpanY;
            float f12 = focusX - currentSpanX;
            float f13 = focusX + currentSpanX;
            float f14 = focusY + currentSpanY;
            if (f12 >= f13 || f11 > f14 || f12 < 0.0f || f13 > CropOverlayView.this.f23882c.m28072c() || f11 < 0.0f || f14 > CropOverlayView.this.f23882c.m28071b()) {
                return true;
            }
            rectFM28077h.set(f12, f11, f13, f14);
            CropOverlayView.this.f23882c.m28085t(rectFM28077h);
            CropOverlayView.this.invalidate();
            return true;
        }
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    /* renamed from: k */
    public static Paint m27997k(float f11, int i11) {
        if (f11 <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i11);
        paint.setStrokeWidth(f11);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23882c = new C7511d();
        this.f23884e = new RectF();
        this.f23889j = new Path();
        this.f23890k = new float[8];
        this.f23891l = new RectF();
        this.f23903x = this.f23901v / this.f23902w;
        this.f23877A = new Rect();
    }

    /* renamed from: j */
    public static Paint m27996j(int i11) {
        Paint paint = new Paint();
        paint.setColor(i11);
        return paint;
    }

    /* renamed from: b */
    public final boolean m27998b(RectF rectF) {
        float f11;
        float f12;
        float fM28060u = C7510c.m28060u(this.f23890k);
        float fM28062w = C7510c.m28062w(this.f23890k);
        float fM28061v = C7510c.m28061v(this.f23890k);
        float fM28055p = C7510c.m28055p(this.f23890k);
        if (!m28008n()) {
            this.f23891l.set(fM28060u, fM28062w, fM28061v, fM28055p);
            return false;
        }
        float[] fArr = this.f23890k;
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = fArr[4];
        float f16 = fArr[5];
        float f17 = fArr[6];
        float f18 = fArr[7];
        if (f18 < f14) {
            float f19 = fArr[3];
            if (f14 < f19) {
                f15 = fArr[2];
                f13 = f15;
                f14 = f16;
                f12 = f17;
                f16 = f19;
                f11 = f18;
            } else {
                f13 = fArr[2];
                f12 = f15;
                f15 = f13;
                f16 = f14;
                f14 = f19;
                f11 = f16;
            }
        } else {
            f11 = fArr[3];
            if (f14 > f11) {
                f12 = fArr[2];
                f15 = f17;
                f16 = f18;
            } else {
                f12 = f13;
                f11 = f14;
                f13 = f17;
                f14 = f18;
            }
        }
        float f21 = (f14 - f11) / (f13 - f12);
        float f22 = (-1.0f) / f21;
        float f23 = f11 - (f21 * f12);
        float f24 = f11 - (f12 * f22);
        float f25 = f16 - (f21 * f15);
        float f26 = f16 - (f15 * f22);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f27 = rectF.left;
        float f28 = fCenterY / (fCenterX - f27);
        float f29 = -f28;
        float f31 = rectF.top;
        float f32 = f31 - (f27 * f28);
        float f33 = rectF.right;
        float f34 = f31 - (f29 * f33);
        float f35 = f21 - f28;
        float f36 = (f32 - f23) / f35;
        float fMax = Math.max(fM28060u, f36 < f33 ? f36 : fM28060u);
        float f37 = (f32 - f24) / (f22 - f28);
        if (f37 >= rectF.right) {
            f37 = fMax;
        }
        float fMax2 = Math.max(fMax, f37);
        float f38 = f22 - f29;
        float f39 = (f34 - f26) / f38;
        float fMax3 = Math.max(fMax2, f39 < rectF.right ? f39 : fMax2);
        float f41 = (f34 - f24) / f38;
        if (f41 <= rectF.left) {
            f41 = fM28061v;
        }
        float fMin = Math.min(fM28061v, f41);
        float f42 = (f34 - f25) / (f21 - f29);
        if (f42 <= rectF.left) {
            f42 = fMin;
        }
        float fMin2 = Math.min(fMin, f42);
        float f43 = (f32 - f25) / f35;
        if (f43 <= rectF.left) {
            f43 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f43);
        float fMax4 = Math.max(fM28062w, Math.max((f21 * fMax3) + f23, (f22 * fMin3) + f24));
        float fMin4 = Math.min(fM28055p, Math.min((f22 * fMax3) + f26, (f21 * fMin3) + f25));
        RectF rectF2 = this.f23891l;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    /* renamed from: c */
    public final void m27999c(boolean z11) {
        try {
            InterfaceC7505b interfaceC7505b = this.f23883d;
            if (interfaceC7505b != null) {
                interfaceC7505b.mo27992a(z11);
            }
        } catch (Exception e11) {
            Log.e("AIC", "Exception in crop window changed", e11);
        }
    }

    /* renamed from: d */
    public final void m28000d(Canvas canvas) {
        RectF rectFM28077h = this.f23882c.m28077h();
        float fMax = Math.max(C7510c.m28060u(this.f23890k), 0.0f);
        float fMax2 = Math.max(C7510c.m28062w(this.f23890k), 0.0f);
        float fMin = Math.min(C7510c.m28061v(this.f23890k), getWidth());
        float fMin2 = Math.min(C7510c.m28055p(this.f23890k), getHeight());
        if (this.f23905z != CropImageView.CropShape.RECTANGLE) {
            this.f23889j.reset();
            this.f23884e.set(rectFM28077h.left, rectFM28077h.top, rectFM28077h.right, rectFM28077h.bottom);
            this.f23889j.addOval(this.f23884e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.f23889j, Region.Op.XOR);
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f23888i);
            canvas.restore();
            return;
        }
        if (!m28008n()) {
            canvas.drawRect(fMax, fMax2, fMin, rectFM28077h.top, this.f23888i);
            canvas.drawRect(fMax, rectFM28077h.bottom, fMin, fMin2, this.f23888i);
            canvas.drawRect(fMax, rectFM28077h.top, rectFM28077h.left, rectFM28077h.bottom, this.f23888i);
            canvas.drawRect(rectFM28077h.right, rectFM28077h.top, fMin, rectFM28077h.bottom, this.f23888i);
            return;
        }
        this.f23889j.reset();
        Path path = this.f23889j;
        float[] fArr = this.f23890k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f23889j;
        float[] fArr2 = this.f23890k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f23889j;
        float[] fArr3 = this.f23890k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f23889j;
        float[] fArr4 = this.f23890k;
        path4.lineTo(fArr4[6], fArr4[7]);
        this.f23889j.close();
        canvas.save();
        canvas.clipPath(this.f23889j, Region.Op.INTERSECT);
        canvas.clipRect(rectFM28077h, Region.Op.XOR);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f23888i);
        canvas.restore();
    }

    /* renamed from: e */
    public final void m28001e(Canvas canvas) {
        Paint paint = this.f23885f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rectFM28077h = this.f23882c.m28077h();
            float f11 = strokeWidth / 2.0f;
            rectFM28077h.inset(f11, f11);
            if (this.f23905z == CropImageView.CropShape.RECTANGLE) {
                canvas.drawRect(rectFM28077h, this.f23885f);
            } else {
                canvas.drawOval(rectFM28077h, this.f23885f);
            }
        }
    }

    /* renamed from: f */
    public final void m28002f(Canvas canvas) {
        if (this.f23886g != null) {
            Paint paint = this.f23885f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.f23886g.getStrokeWidth();
            float f11 = strokeWidth2 / 2.0f;
            float f12 = (this.f23905z == CropImageView.CropShape.RECTANGLE ? this.f23894o : 0.0f) + f11;
            RectF rectFM28077h = this.f23882c.m28077h();
            rectFM28077h.inset(f12, f12);
            float f13 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f14 = f11 + f13;
            float f15 = rectFM28077h.left;
            float f16 = rectFM28077h.top;
            canvas.drawLine(f15 - f13, f16 - f14, f15 - f13, f16 + this.f23895p, this.f23886g);
            float f17 = rectFM28077h.left;
            float f18 = rectFM28077h.top;
            canvas.drawLine(f17 - f14, f18 - f13, f17 + this.f23895p, f18 - f13, this.f23886g);
            float f19 = rectFM28077h.right;
            float f21 = rectFM28077h.top;
            canvas.drawLine(f19 + f13, f21 - f14, f19 + f13, f21 + this.f23895p, this.f23886g);
            float f22 = rectFM28077h.right;
            float f23 = rectFM28077h.top;
            canvas.drawLine(f22 + f14, f23 - f13, f22 - this.f23895p, f23 - f13, this.f23886g);
            float f24 = rectFM28077h.left;
            float f25 = rectFM28077h.bottom;
            canvas.drawLine(f24 - f13, f25 + f14, f24 - f13, f25 - this.f23895p, this.f23886g);
            float f26 = rectFM28077h.left;
            float f27 = rectFM28077h.bottom;
            canvas.drawLine(f26 - f14, f27 + f13, f26 + this.f23895p, f27 + f13, this.f23886g);
            float f28 = rectFM28077h.right;
            float f29 = rectFM28077h.bottom;
            canvas.drawLine(f28 + f13, f29 + f14, f28 + f13, f29 - this.f23895p, this.f23886g);
            float f31 = rectFM28077h.right;
            float f32 = rectFM28077h.bottom;
            canvas.drawLine(f31 + f14, f32 + f13, f31 - this.f23895p, f32 + f13, this.f23886g);
        }
    }

    /* renamed from: g */
    public final void m28003g(Canvas canvas) {
        if (this.f23887h != null) {
            Paint paint = this.f23885f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFM28077h = this.f23882c.m28077h();
            rectFM28077h.inset(strokeWidth, strokeWidth);
            float fWidth = rectFM28077h.width() / 3.0f;
            float fHeight = rectFM28077h.height() / 3.0f;
            if (this.f23905z != CropImageView.CropShape.OVAL) {
                float f11 = rectFM28077h.left + fWidth;
                float f12 = rectFM28077h.right - fWidth;
                canvas.drawLine(f11, rectFM28077h.top, f11, rectFM28077h.bottom, this.f23887h);
                canvas.drawLine(f12, rectFM28077h.top, f12, rectFM28077h.bottom, this.f23887h);
                float f13 = rectFM28077h.top + fHeight;
                float f14 = rectFM28077h.bottom - fHeight;
                canvas.drawLine(rectFM28077h.left, f13, rectFM28077h.right, f13, this.f23887h);
                canvas.drawLine(rectFM28077h.left, f14, rectFM28077h.right, f14, this.f23887h);
                return;
            }
            float fWidth2 = (rectFM28077h.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFM28077h.height() / 2.0f) - strokeWidth;
            float f15 = rectFM28077h.left + fWidth;
            float f16 = rectFM28077h.right - fWidth;
            float fSin = (float) (fHeight2 * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f15, (rectFM28077h.top + fHeight2) - fSin, f15, (rectFM28077h.bottom - fHeight2) + fSin, this.f23887h);
            canvas.drawLine(f16, (rectFM28077h.top + fHeight2) - fSin, f16, (rectFM28077h.bottom - fHeight2) + fSin, this.f23887h);
            float f17 = rectFM28077h.top + fHeight;
            float f18 = rectFM28077h.bottom - fHeight;
            float fCos = (float) (fWidth2 * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rectFM28077h.left + fWidth2) - fCos, f17, (rectFM28077h.right - fWidth2) + fCos, f17, this.f23887h);
            canvas.drawLine((rectFM28077h.left + fWidth2) - fCos, f18, (rectFM28077h.right - fWidth2) + fCos, f18, this.f23887h);
        }
    }

    public int getAspectRatioX() {
        return this.f23901v;
    }

    public int getAspectRatioY() {
        return this.f23902w;
    }

    public CropImageView.CropShape getCropShape() {
        return this.f23905z;
    }

    public RectF getCropWindowRect() {
        return this.f23882c.m28077h();
    }

    public CropImageView.Guidelines getGuidelines() {
        return this.f23904y;
    }

    public Rect getInitialCropWindowRect() {
        return this.f23877A;
    }

    /* renamed from: l */
    public final void m28006l() {
        float fMax = Math.max(C7510c.m28060u(this.f23890k), 0.0f);
        float fMax2 = Math.max(C7510c.m28062w(this.f23890k), 0.0f);
        float fMin = Math.min(C7510c.m28061v(this.f23890k), getWidth());
        float fMin2 = Math.min(C7510c.m28055p(this.f23890k), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.f23878B = true;
        float f11 = this.f23896q;
        float f12 = fMin - fMax;
        float f13 = f11 * f12;
        float f14 = fMin2 - fMax2;
        float f15 = f11 * f14;
        if (this.f23877A.width() > 0 && this.f23877A.height() > 0) {
            rectF.left = (this.f23877A.left / this.f23882c.m28080k()) + fMax;
            rectF.top = (this.f23877A.top / this.f23882c.m28079j()) + fMax2;
            rectF.right = rectF.left + (this.f23877A.width() / this.f23882c.m28080k());
            rectF.bottom = rectF.top + (this.f23877A.height() / this.f23882c.m28079j());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.f23900u || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f13;
            rectF.top = fMax2 + f15;
            rectF.right = fMin - f13;
            rectF.bottom = fMin2 - f15;
        } else if (f12 / f14 > this.f23903x) {
            rectF.top = fMax2 + f15;
            rectF.bottom = fMin2 - f15;
            float width = getWidth() / 2.0f;
            this.f23903x = this.f23901v / this.f23902w;
            float fMax3 = Math.max(this.f23882c.m28074e(), rectF.height() * this.f23903x) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f13;
            rectF.right = fMin - f13;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.f23882c.m28073d(), rectF.width() / this.f23903x) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        m28004h(rectF);
        this.f23882c.m28085t(rectF);
    }

    /* renamed from: m */
    public boolean m28007m() {
        return this.f23900u;
    }

    /* renamed from: n */
    public final boolean m28008n() {
        float[] fArr = this.f23890k;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    /* renamed from: o */
    public final void m28009o(float f11, float f12) {
        CropWindowMoveHandler cropWindowMoveHandlerM28075f = this.f23882c.m28075f(f11, f12, this.f23897r, this.f23905z);
        this.f23899t = cropWindowMoveHandlerM28075f;
        if (cropWindowMoveHandlerM28075f != null) {
            invalidate();
        }
    }

    /* renamed from: p */
    public final void m28010p(float f11, float f12) {
        if (this.f23899t != null) {
            float f13 = this.f23898s;
            RectF rectFM28077h = this.f23882c.m28077h();
            this.f23899t.m28031m(rectFM28077h, f11, f12, this.f23891l, this.f23892m, this.f23893n, m27998b(rectFM28077h) ? 0.0f : f13, this.f23900u, this.f23903x);
            this.f23882c.m28085t(rectFM28077h);
            m27999c(true);
            invalidate();
        }
    }

    /* renamed from: q */
    public final void m28011q() {
        if (this.f23899t != null) {
            this.f23899t = null;
            m27999c(false);
            invalidate();
        }
    }

    /* renamed from: r */
    public void m28012r() {
        if (this.f23878B) {
            setCropWindowRect(C7510c.f23926b);
            m28006l();
            invalidate();
        }
    }

    /* renamed from: s */
    public void m28013s() {
        if (this.f23878B) {
            m28006l();
            invalidate();
            m27999c(false);
        }
    }

    public void setAspectRatioX(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.f23901v != i11) {
            this.f23901v = i11;
            this.f23903x = i11 / this.f23902w;
            if (this.f23878B) {
                m28006l();
                invalidate();
            }
        }
    }

    public void setAspectRatioY(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.f23902w != i11) {
            this.f23902w = i11;
            this.f23903x = this.f23901v / i11;
            if (this.f23878B) {
                m28006l();
                invalidate();
            }
        }
    }

    public void setCropShape(CropImageView.CropShape cropShape) {
        if (this.f23905z != cropShape) {
            this.f23905z = cropShape;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(InterfaceC7505b interfaceC7505b) {
        this.f23883d = interfaceC7505b;
    }

    public void setCropWindowRect(RectF rectF) {
        this.f23882c.m28085t(rectF);
    }

    public void setFixedAspectRatio(boolean z11) {
        if (this.f23900u != z11) {
            this.f23900u = z11;
            if (this.f23878B) {
                m28006l();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.Guidelines guidelines) {
        if (this.f23904y != guidelines) {
            this.f23904y = guidelines;
            if (this.f23878B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.f23882c.m28082q(cropImageOptions);
        setCropShape(cropImageOptions.cropShape);
        setSnapRadius(cropImageOptions.snapRadius);
        setGuidelines(cropImageOptions.guidelines);
        setFixedAspectRatio(cropImageOptions.fixAspectRatio);
        setAspectRatioX(cropImageOptions.aspectRatioX);
        setAspectRatioY(cropImageOptions.aspectRatioY);
        m28018x(cropImageOptions.multiTouchEnabled);
        this.f23897r = cropImageOptions.touchRadius;
        this.f23896q = cropImageOptions.initialCropWindowPaddingRatio;
        this.f23885f = m27997k(cropImageOptions.borderLineThickness, cropImageOptions.borderLineColor);
        this.f23894o = cropImageOptions.borderCornerOffset;
        this.f23895p = cropImageOptions.borderCornerLength;
        this.f23886g = m27997k(cropImageOptions.borderCornerThickness, cropImageOptions.borderCornerColor);
        this.f23887h = m27997k(cropImageOptions.guidelinesThickness, cropImageOptions.guidelinesColor);
        this.f23888i = m27996j(cropImageOptions.backgroundColor);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.f23877A;
        if (rect == null) {
            rect = C7510c.f23925a;
        }
        rect2.set(rect);
        if (this.f23878B) {
            m28006l();
            invalidate();
            m27999c(false);
        }
    }

    public void setSnapRadius(float f11) {
        this.f23898s = f11;
    }

    /* renamed from: t */
    public void m28014t(float[] fArr, int i11, int i12) {
        if (fArr == null || !Arrays.equals(this.f23890k, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.f23890k, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.f23890k, 0, fArr.length);
            }
            this.f23892m = i11;
            this.f23893n = i12;
            RectF rectFM28077h = this.f23882c.m28077h();
            if (rectFM28077h.width() == 0.0f || rectFM28077h.height() == 0.0f) {
                m28006l();
            }
        }
    }

    /* renamed from: u */
    public void m28015u(float f11, float f12, float f13, float f14) {
        this.f23882c.m28081p(f11, f12, f13, f14);
    }

    /* renamed from: v */
    public void m28016v(int i11, int i12) {
        this.f23882c.m28083r(i11, i12);
    }

    /* renamed from: w */
    public void m28017w(int i11, int i12) {
        this.f23882c.m28084s(i11, i12);
    }

    /* renamed from: x */
    public boolean m28018x(boolean z11) {
        if (this.f23881b == z11) {
            return false;
        }
        this.f23881b = z11;
        if (!z11 || this.f23880a != null) {
            return true;
        }
        this.f23880a = new ScaleGestureDetector(getContext(), new C7506c());
        return true;
    }

    /* renamed from: h */
    public final void m28004h(RectF rectF) {
        if (rectF.width() < this.f23882c.m28074e()) {
            float fM28074e = (this.f23882c.m28074e() - rectF.width()) / 2.0f;
            rectF.left -= fM28074e;
            rectF.right += fM28074e;
        }
        if (rectF.height() < this.f23882c.m28073d()) {
            float fM28073d = (this.f23882c.m28073d() - rectF.height()) / 2.0f;
            rectF.top -= fM28073d;
            rectF.bottom += fM28073d;
        }
        if (rectF.width() > this.f23882c.m28072c()) {
            float fWidth = (rectF.width() - this.f23882c.m28072c()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.f23882c.m28071b()) {
            float fHeight = (rectF.height() - this.f23882c.m28071b()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        m27998b(rectF);
        if (this.f23891l.width() > 0.0f && this.f23891l.height() > 0.0f) {
            float fMax = Math.max(this.f23891l.left, 0.0f);
            float fMax2 = Math.max(this.f23891l.top, 0.0f);
            float fMin = Math.min(this.f23891l.right, getWidth());
            float fMin2 = Math.min(this.f23891l.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (this.f23900u && Math.abs(rectF.width() - (rectF.height() * this.f23903x)) > 0.1d) {
            if (rectF.width() > rectF.height() * this.f23903x) {
                float fAbs = Math.abs((rectF.height() * this.f23903x) - rectF.width()) / 2.0f;
                rectF.left += fAbs;
                rectF.right -= fAbs;
            } else {
                float fAbs2 = Math.abs((rectF.width() / this.f23903x) - rectF.height()) / 2.0f;
                rectF.top += fAbs2;
                rectF.bottom -= fAbs2;
            }
        }
    }

    /* renamed from: i */
    public void m28005i() {
        RectF cropWindowRect = getCropWindowRect();
        m28004h(cropWindowRect);
        this.f23882c.m28085t(cropWindowRect);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m28000d(canvas);
        if (this.f23882c.m28086u()) {
            CropImageView.Guidelines guidelines = this.f23904y;
            if (guidelines == CropImageView.Guidelines.ON) {
                m28003g(canvas);
            } else if (guidelines == CropImageView.Guidelines.ON_TOUCH && this.f23899t != null) {
                m28003g(canvas);
            }
        }
        m28001e(canvas);
        m28002f(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.f23881b) {
            this.f23880a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    m28010p(motionEvent.getX(), motionEvent.getY());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            m28011q();
            return true;
        }
        m28009o(motionEvent.getX(), motionEvent.getY());
        return true;
    }
}
