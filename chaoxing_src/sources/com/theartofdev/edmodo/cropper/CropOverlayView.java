package com.theartofdev.edmodo.cropper;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CropOverlayView extends View {

    /* renamed from: A */
    public final Rect f115902A;

    /* renamed from: B */
    public boolean f115903B;

    /* renamed from: C */
    public Integer f115904C;

    /* renamed from: a */
    public ScaleGestureDetector f115905a;

    /* renamed from: b */
    public boolean f115906b;

    /* renamed from: c */
    public final C30453d f115907c;

    /* renamed from: d */
    public InterfaceC30446b f115908d;

    /* renamed from: e */
    public final RectF f115909e;

    /* renamed from: f */
    public Paint f115910f;

    /* renamed from: g */
    public Paint f115911g;

    /* renamed from: h */
    public Paint f115912h;

    /* renamed from: i */
    public Paint f115913i;

    /* renamed from: j */
    public Path f115914j;

    /* renamed from: k */
    public final float[] f115915k;

    /* renamed from: l */
    public final RectF f115916l;

    /* renamed from: m */
    public int f115917m;

    /* renamed from: n */
    public int f115918n;

    /* renamed from: o */
    public float f115919o;

    /* renamed from: p */
    public float f115920p;

    /* renamed from: q */
    public float f115921q;

    /* renamed from: r */
    public float f115922r;

    /* renamed from: s */
    public float f115923s;

    /* renamed from: t */
    public CropWindowMoveHandler f115924t;

    /* renamed from: u */
    public boolean f115925u;

    /* renamed from: v */
    public int f115926v;

    /* renamed from: w */
    public int f115927w;

    /* renamed from: x */
    public float f115928x;

    /* renamed from: y */
    public CropImageView.Guidelines f115929y;

    /* renamed from: z */
    public CropImageView.CropShape f115930z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropOverlayView$b */
    public interface InterfaceC30446b {
        /* renamed from: a */
        void mo123458a(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropOverlayView$c */
    public class C30447c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C30447c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        @TargetApi(11)
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rectFM123544h = CropOverlayView.this.f115907c.m123544h();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f11 = focusY - currentSpanY;
            float f12 = focusX - currentSpanX;
            float f13 = focusX + currentSpanX;
            float f14 = focusY + currentSpanY;
            if (f12 >= f13 || f11 > f14 || f12 < 0.0f || f13 > CropOverlayView.this.f115907c.m123539c() || f11 < 0.0f || f14 > CropOverlayView.this.f115907c.m123538b()) {
                return true;
            }
            rectFM123544h.set(f12, f11, f13, f14);
            CropOverlayView.this.f115907c.m123552t(rectFM123544h);
            CropOverlayView.this.invalidate();
            return true;
        }
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    /* renamed from: k */
    public static Paint m123464k(float f11, int i11) {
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
        this.f115907c = new C30453d();
        this.f115909e = new RectF();
        this.f115914j = new Path();
        this.f115915k = new float[8];
        this.f115916l = new RectF();
        this.f115928x = this.f115926v / this.f115927w;
        this.f115902A = new Rect();
    }

    /* renamed from: j */
    public static Paint m123463j(int i11) {
        Paint paint = new Paint();
        paint.setColor(i11);
        return paint;
    }

    /* renamed from: b */
    public final boolean m123465b(RectF rectF) {
        float f11;
        float f12;
        float fM123527u = C30452c.m123527u(this.f115915k);
        float fM123529w = C30452c.m123529w(this.f115915k);
        float fM123528v = C30452c.m123528v(this.f115915k);
        float fM123522p = C30452c.m123522p(this.f115915k);
        if (!m123475n()) {
            this.f115916l.set(fM123527u, fM123529w, fM123528v, fM123522p);
            return false;
        }
        float[] fArr = this.f115915k;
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
        float fMax = Math.max(fM123527u, f36 < f33 ? f36 : fM123527u);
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
            f41 = fM123528v;
        }
        float fMin = Math.min(fM123528v, f41);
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
        float fMax4 = Math.max(fM123529w, Math.max((f21 * fMax3) + f23, (f22 * fMin3) + f24));
        float fMin4 = Math.min(fM123522p, Math.min((f22 * fMax3) + f26, (f21 * fMin3) + f25));
        RectF rectF2 = this.f115916l;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    /* renamed from: c */
    public final void m123466c(boolean z11) {
        try {
            InterfaceC30446b interfaceC30446b = this.f115908d;
            if (interfaceC30446b != null) {
                interfaceC30446b.mo123458a(z11);
            }
        } catch (Exception e11) {
            Log.e("AIC", "Exception in crop window changed", e11);
        }
    }

    /* renamed from: d */
    public final void m123467d(Canvas canvas) {
        RectF rectFM123544h = this.f115907c.m123544h();
        float fMax = Math.max(C30452c.m123527u(this.f115915k), 0.0f);
        float fMax2 = Math.max(C30452c.m123529w(this.f115915k), 0.0f);
        float fMin = Math.min(C30452c.m123528v(this.f115915k), getWidth());
        float fMin2 = Math.min(C30452c.m123522p(this.f115915k), getHeight());
        if (this.f115930z != CropImageView.CropShape.RECTANGLE) {
            this.f115914j.reset();
            int i11 = Build.VERSION.SDK_INT;
            this.f115909e.set(rectFM123544h.left, rectFM123544h.top, rectFM123544h.right, rectFM123544h.bottom);
            this.f115914j.addOval(this.f115909e, Path.Direction.CW);
            canvas.save();
            if (i11 >= 26) {
                canvas.clipOutPath(this.f115914j);
            } else {
                canvas.clipPath(this.f115914j, Region.Op.XOR);
            }
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f115913i);
            canvas.restore();
            return;
        }
        if (!m123475n()) {
            canvas.drawRect(fMax, fMax2, fMin, rectFM123544h.top, this.f115913i);
            canvas.drawRect(fMax, rectFM123544h.bottom, fMin, fMin2, this.f115913i);
            canvas.drawRect(fMax, rectFM123544h.top, rectFM123544h.left, rectFM123544h.bottom, this.f115913i);
            canvas.drawRect(rectFM123544h.right, rectFM123544h.top, fMin, rectFM123544h.bottom, this.f115913i);
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        this.f115914j.reset();
        Path path = this.f115914j;
        float[] fArr = this.f115915k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f115914j;
        float[] fArr2 = this.f115915k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f115914j;
        float[] fArr3 = this.f115915k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f115914j;
        float[] fArr4 = this.f115915k;
        path4.lineTo(fArr4[6], fArr4[7]);
        this.f115914j.close();
        canvas.save();
        if (i12 >= 26) {
            canvas.clipOutPath(this.f115914j);
        } else {
            canvas.clipPath(this.f115914j, Region.Op.INTERSECT);
        }
        canvas.clipRect(rectFM123544h, Region.Op.XOR);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f115913i);
        canvas.restore();
    }

    /* renamed from: e */
    public final void m123468e(Canvas canvas) {
        Paint paint = this.f115910f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rectFM123544h = this.f115907c.m123544h();
            float f11 = strokeWidth / 2.0f;
            rectFM123544h.inset(f11, f11);
            if (this.f115930z == CropImageView.CropShape.RECTANGLE) {
                canvas.drawRect(rectFM123544h, this.f115910f);
            } else {
                canvas.drawOval(rectFM123544h, this.f115910f);
            }
        }
    }

    /* renamed from: f */
    public final void m123469f(Canvas canvas) {
        if (this.f115911g != null) {
            Paint paint = this.f115910f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.f115911g.getStrokeWidth();
            float f11 = strokeWidth2 / 2.0f;
            float f12 = (this.f115930z == CropImageView.CropShape.RECTANGLE ? this.f115919o : 0.0f) + f11;
            RectF rectFM123544h = this.f115907c.m123544h();
            rectFM123544h.inset(f12, f12);
            float f13 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f14 = f11 + f13;
            float f15 = rectFM123544h.left;
            float f16 = rectFM123544h.top;
            canvas.drawLine(f15 - f13, f16 - f14, f15 - f13, f16 + this.f115920p, this.f115911g);
            float f17 = rectFM123544h.left;
            float f18 = rectFM123544h.top;
            canvas.drawLine(f17 - f14, f18 - f13, f17 + this.f115920p, f18 - f13, this.f115911g);
            float f19 = rectFM123544h.right;
            float f21 = rectFM123544h.top;
            canvas.drawLine(f19 + f13, f21 - f14, f19 + f13, f21 + this.f115920p, this.f115911g);
            float f22 = rectFM123544h.right;
            float f23 = rectFM123544h.top;
            canvas.drawLine(f22 + f14, f23 - f13, f22 - this.f115920p, f23 - f13, this.f115911g);
            float f24 = rectFM123544h.left;
            float f25 = rectFM123544h.bottom;
            canvas.drawLine(f24 - f13, f25 + f14, f24 - f13, f25 - this.f115920p, this.f115911g);
            float f26 = rectFM123544h.left;
            float f27 = rectFM123544h.bottom;
            canvas.drawLine(f26 - f14, f27 + f13, f26 + this.f115920p, f27 + f13, this.f115911g);
            float f28 = rectFM123544h.right;
            float f29 = rectFM123544h.bottom;
            canvas.drawLine(f28 + f13, f29 + f14, f28 + f13, f29 - this.f115920p, this.f115911g);
            float f31 = rectFM123544h.right;
            float f32 = rectFM123544h.bottom;
            canvas.drawLine(f31 + f14, f32 + f13, f31 - this.f115920p, f32 + f13, this.f115911g);
        }
    }

    /* renamed from: g */
    public final void m123470g(Canvas canvas) {
        if (this.f115912h != null) {
            Paint paint = this.f115910f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFM123544h = this.f115907c.m123544h();
            rectFM123544h.inset(strokeWidth, strokeWidth);
            float fWidth = rectFM123544h.width() / 3.0f;
            float fHeight = rectFM123544h.height() / 3.0f;
            if (this.f115930z != CropImageView.CropShape.OVAL) {
                float f11 = rectFM123544h.left + fWidth;
                float f12 = rectFM123544h.right - fWidth;
                canvas.drawLine(f11, rectFM123544h.top, f11, rectFM123544h.bottom, this.f115912h);
                canvas.drawLine(f12, rectFM123544h.top, f12, rectFM123544h.bottom, this.f115912h);
                float f13 = rectFM123544h.top + fHeight;
                float f14 = rectFM123544h.bottom - fHeight;
                canvas.drawLine(rectFM123544h.left, f13, rectFM123544h.right, f13, this.f115912h);
                canvas.drawLine(rectFM123544h.left, f14, rectFM123544h.right, f14, this.f115912h);
                return;
            }
            float fWidth2 = (rectFM123544h.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFM123544h.height() / 2.0f) - strokeWidth;
            float f15 = rectFM123544h.left + fWidth;
            float f16 = rectFM123544h.right - fWidth;
            float fSin = (float) (fHeight2 * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f15, (rectFM123544h.top + fHeight2) - fSin, f15, (rectFM123544h.bottom - fHeight2) + fSin, this.f115912h);
            canvas.drawLine(f16, (rectFM123544h.top + fHeight2) - fSin, f16, (rectFM123544h.bottom - fHeight2) + fSin, this.f115912h);
            float f17 = rectFM123544h.top + fHeight;
            float f18 = rectFM123544h.bottom - fHeight;
            float fCos = (float) (fWidth2 * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rectFM123544h.left + fWidth2) - fCos, f17, (rectFM123544h.right - fWidth2) + fCos, f17, this.f115912h);
            canvas.drawLine((rectFM123544h.left + fWidth2) - fCos, f18, (rectFM123544h.right - fWidth2) + fCos, f18, this.f115912h);
        }
    }

    public int getAspectRatioX() {
        return this.f115926v;
    }

    public int getAspectRatioY() {
        return this.f115927w;
    }

    public CropImageView.CropShape getCropShape() {
        return this.f115930z;
    }

    public RectF getCropWindowRect() {
        return this.f115907c.m123544h();
    }

    public CropImageView.Guidelines getGuidelines() {
        return this.f115929y;
    }

    public Rect getInitialCropWindowRect() {
        return this.f115902A;
    }

    /* renamed from: l */
    public final void m123473l() {
        float fMax = Math.max(C30452c.m123527u(this.f115915k), 0.0f);
        float fMax2 = Math.max(C30452c.m123529w(this.f115915k), 0.0f);
        float fMin = Math.min(C30452c.m123528v(this.f115915k), getWidth());
        float fMin2 = Math.min(C30452c.m123522p(this.f115915k), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.f115903B = true;
        float f11 = this.f115921q;
        float f12 = fMin - fMax;
        float f13 = f11 * f12;
        float f14 = fMin2 - fMax2;
        float f15 = f11 * f14;
        if (this.f115902A.width() > 0 && this.f115902A.height() > 0) {
            rectF.left = (this.f115902A.left / this.f115907c.m123547k()) + fMax;
            rectF.top = (this.f115902A.top / this.f115907c.m123546j()) + fMax2;
            rectF.right = rectF.left + (this.f115902A.width() / this.f115907c.m123547k());
            rectF.bottom = rectF.top + (this.f115902A.height() / this.f115907c.m123546j());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.f115925u || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f13;
            rectF.top = fMax2 + f15;
            rectF.right = fMin - f13;
            rectF.bottom = fMin2 - f15;
        } else if (f12 / f14 > this.f115928x) {
            rectF.top = fMax2 + f15;
            rectF.bottom = fMin2 - f15;
            float width = getWidth() / 2.0f;
            this.f115928x = this.f115926v / this.f115927w;
            float fMax3 = Math.max(this.f115907c.m123541e(), rectF.height() * this.f115928x) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f13;
            rectF.right = fMin - f13;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.f115907c.m123540d(), rectF.width() / this.f115928x) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        m123471h(rectF);
        this.f115907c.m123552t(rectF);
    }

    /* renamed from: m */
    public boolean m123474m() {
        return this.f115925u;
    }

    /* renamed from: n */
    public final boolean m123475n() {
        float[] fArr = this.f115915k;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    /* renamed from: o */
    public final void m123476o(float f11, float f12) {
        CropWindowMoveHandler cropWindowMoveHandlerM123542f = this.f115907c.m123542f(f11, f12, this.f115922r, this.f115930z);
        this.f115924t = cropWindowMoveHandlerM123542f;
        if (cropWindowMoveHandlerM123542f != null) {
            invalidate();
        }
    }

    /* renamed from: p */
    public final void m123477p(float f11, float f12) {
        if (this.f115924t != null) {
            float f13 = this.f115923s;
            RectF rectFM123544h = this.f115907c.m123544h();
            this.f115924t.m123498m(rectFM123544h, f11, f12, this.f115916l, this.f115917m, this.f115918n, m123465b(rectFM123544h) ? 0.0f : f13, this.f115925u, this.f115928x);
            this.f115907c.m123552t(rectFM123544h);
            m123466c(true);
            invalidate();
        }
    }

    /* renamed from: q */
    public final void m123478q() {
        if (this.f115924t != null) {
            this.f115924t = null;
            m123466c(false);
            invalidate();
        }
    }

    /* renamed from: r */
    public void m123479r() {
        if (this.f115903B) {
            setCropWindowRect(C30452c.f115953b);
            m123473l();
            invalidate();
        }
    }

    /* renamed from: s */
    public void m123480s() {
        if (this.f115903B) {
            m123473l();
            invalidate();
            m123466c(false);
        }
    }

    public void setAspectRatioX(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.f115926v != i11) {
            this.f115926v = i11;
            this.f115928x = i11 / this.f115927w;
            if (this.f115903B) {
                m123473l();
                invalidate();
            }
        }
    }

    public void setAspectRatioY(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.f115927w != i11) {
            this.f115927w = i11;
            this.f115928x = this.f115926v / i11;
            if (this.f115903B) {
                m123473l();
                invalidate();
            }
        }
    }

    public void setCropShape(CropImageView.CropShape cropShape) {
        if (this.f115930z != cropShape) {
            this.f115930z = cropShape;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(InterfaceC30446b interfaceC30446b) {
        this.f115908d = interfaceC30446b;
    }

    public void setCropWindowRect(RectF rectF) {
        this.f115907c.m123552t(rectF);
    }

    public void setFixedAspectRatio(boolean z11) {
        if (this.f115925u != z11) {
            this.f115925u = z11;
            if (this.f115903B) {
                m123473l();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.Guidelines guidelines) {
        if (this.f115929y != guidelines) {
            this.f115929y = guidelines;
            if (this.f115903B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.f115907c.m123549q(cropImageOptions);
        setCropShape(cropImageOptions.cropShape);
        setSnapRadius(cropImageOptions.snapRadius);
        setGuidelines(cropImageOptions.guidelines);
        setFixedAspectRatio(cropImageOptions.fixAspectRatio);
        setAspectRatioX(cropImageOptions.aspectRatioX);
        setAspectRatioY(cropImageOptions.aspectRatioY);
        m123485x(cropImageOptions.multiTouchEnabled);
        this.f115922r = cropImageOptions.touchRadius;
        this.f115921q = cropImageOptions.initialCropWindowPaddingRatio;
        this.f115910f = m123464k(cropImageOptions.borderLineThickness, cropImageOptions.borderLineColor);
        this.f115919o = cropImageOptions.borderCornerOffset;
        this.f115920p = cropImageOptions.borderCornerLength;
        this.f115911g = m123464k(cropImageOptions.borderCornerThickness, cropImageOptions.borderCornerColor);
        this.f115912h = m123464k(cropImageOptions.guidelinesThickness, cropImageOptions.guidelinesColor);
        this.f115913i = m123463j(cropImageOptions.backgroundColor);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.f115902A;
        if (rect == null) {
            rect = C30452c.f115952a;
        }
        rect2.set(rect);
        if (this.f115903B) {
            m123473l();
            invalidate();
            m123466c(false);
        }
    }

    public void setSnapRadius(float f11) {
        this.f115923s = f11;
    }

    /* renamed from: t */
    public void m123481t(float[] fArr, int i11, int i12) {
        if (fArr == null || !Arrays.equals(this.f115915k, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.f115915k, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.f115915k, 0, fArr.length);
            }
            this.f115917m = i11;
            this.f115918n = i12;
            RectF rectFM123544h = this.f115907c.m123544h();
            if (rectFM123544h.width() == 0.0f || rectFM123544h.height() == 0.0f) {
                m123473l();
            }
        }
    }

    /* renamed from: u */
    public void m123482u(float f11, float f12, float f13, float f14) {
        this.f115907c.m123548p(f11, f12, f13, f14);
    }

    /* renamed from: v */
    public void m123483v(int i11, int i12) {
        this.f115907c.m123550r(i11, i12);
    }

    /* renamed from: w */
    public void m123484w(int i11, int i12) {
        this.f115907c.m123551s(i11, i12);
    }

    /* renamed from: x */
    public boolean m123485x(boolean z11) {
        if (this.f115906b == z11) {
            return false;
        }
        this.f115906b = z11;
        if (!z11 || this.f115905a != null) {
            return true;
        }
        this.f115905a = new ScaleGestureDetector(getContext(), new C30447c());
        return true;
    }

    /* renamed from: h */
    public final void m123471h(RectF rectF) {
        if (rectF.width() < this.f115907c.m123541e()) {
            float fM123541e = (this.f115907c.m123541e() - rectF.width()) / 2.0f;
            rectF.left -= fM123541e;
            rectF.right += fM123541e;
        }
        if (rectF.height() < this.f115907c.m123540d()) {
            float fM123540d = (this.f115907c.m123540d() - rectF.height()) / 2.0f;
            rectF.top -= fM123540d;
            rectF.bottom += fM123540d;
        }
        if (rectF.width() > this.f115907c.m123539c()) {
            float fWidth = (rectF.width() - this.f115907c.m123539c()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.f115907c.m123538b()) {
            float fHeight = (rectF.height() - this.f115907c.m123538b()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        m123465b(rectF);
        if (this.f115916l.width() > 0.0f && this.f115916l.height() > 0.0f) {
            float fMax = Math.max(this.f115916l.left, 0.0f);
            float fMax2 = Math.max(this.f115916l.top, 0.0f);
            float fMin = Math.min(this.f115916l.right, getWidth());
            float fMin2 = Math.min(this.f115916l.bottom, getHeight());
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
        if (this.f115925u && Math.abs(rectF.width() - (rectF.height() * this.f115928x)) > 0.1d) {
            if (rectF.width() > rectF.height() * this.f115928x) {
                float fAbs = Math.abs((rectF.height() * this.f115928x) - rectF.width()) / 2.0f;
                rectF.left += fAbs;
                rectF.right -= fAbs;
            } else {
                float fAbs2 = Math.abs((rectF.width() / this.f115928x) - rectF.height()) / 2.0f;
                rectF.top += fAbs2;
                rectF.bottom -= fAbs2;
            }
        }
    }

    /* renamed from: i */
    public void m123472i() {
        RectF cropWindowRect = getCropWindowRect();
        m123471h(cropWindowRect);
        this.f115907c.m123552t(cropWindowRect);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m123467d(canvas);
        if (this.f115907c.m123553u()) {
            CropImageView.Guidelines guidelines = this.f115929y;
            if (guidelines == CropImageView.Guidelines.ON) {
                m123470g(canvas);
            } else if (guidelines == CropImageView.Guidelines.ON_TOUCH && this.f115924t != null) {
                m123470g(canvas);
            }
        }
        m123468e(canvas);
        m123469f(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.f115906b) {
            this.f115905a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    m123477p(motionEvent.getX(), motionEvent.getY());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            m123478q();
            return true;
        }
        m123476o(motionEvent.getX(), motionEvent.getY());
        return true;
    }
}
