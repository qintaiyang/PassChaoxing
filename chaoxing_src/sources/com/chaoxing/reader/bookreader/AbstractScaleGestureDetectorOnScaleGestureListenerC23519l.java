package com.chaoxing.reader.bookreader;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.view.BookView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractScaleGestureDetectorOnScaleGestureListenerC23519l extends AbstractGestureDetectorOnGestureListenerC23516i implements ScaleGestureDetector.OnScaleGestureListener {

    /* renamed from: R */
    public static final float f87509R = 2.0f;

    /* renamed from: S */
    public static final float f87510S = 1.0f;

    /* renamed from: T */
    public static final int f87511T = -1;

    /* renamed from: U */
    public static final int f87512U = 1;

    /* renamed from: V */
    public static final int f87513V = -2;

    /* renamed from: W */
    public static final int f87514W = 2;

    /* renamed from: X */
    public static final int f87515X = 0;

    /* renamed from: L */
    public ScaleGestureDetector f87522L;

    /* renamed from: O */
    public Paint f87525O;

    /* renamed from: Q */
    public Matrix f87527Q;

    /* renamed from: F */
    public PointF f87516F = new PointF(0.0f, 0.0f);

    /* renamed from: G */
    public RectF f87517G = new RectF(0.0f, 0.0f, 100.0f, 100.0f);

    /* renamed from: H */
    public RectF f87518H = new RectF(0.0f, 0.0f, 100.0f, 100.0f);

    /* renamed from: I */
    public float f87519I = 1.0f;

    /* renamed from: J */
    public boolean f87520J = false;

    /* renamed from: K */
    public boolean f87521K = false;

    /* renamed from: M */
    public float f87523M = -1.0f;

    /* renamed from: N */
    public float f87524N = -1.0f;

    /* renamed from: P */
    public boolean f87526P = true;

    /* renamed from: I */
    public final PointF m94820I(C23508a bpi) {
        if (bpi == null) {
            PointF pointF = new PointF(0.0f, 0.0f);
            pointF.x = Math.max(this.f87477d, this.f87523M);
            pointF.y = Math.max(this.f87478e, this.f87524N);
            return pointF;
        }
        Bitmap bitmap = bpi.f87323d;
        if (bitmap == null || bitmap.isRecycled()) {
            return m94819H(bpi.f87321b.bitmapData.mBitmapOptions);
        }
        PointF pointF2 = new PointF(0.0f, 0.0f);
        float fM94818G = m94818G(bpi);
        if (bpi.f87323d != null) {
            this.f87523M = r2.getWidth() * fM94818G;
            this.f87524N = bpi.f87323d.getHeight() * fM94818G;
            pointF2.x = Math.max(this.f87477d, this.f87523M);
            pointF2.y = Math.max(this.f87478e, this.f87524N);
        }
        return pointF2;
    }

    /* renamed from: K */
    public abstract void mo94771K();

    /* renamed from: F */
    public final float m94817F(BitmapFactory.Options bitmapOptions) {
        if (bitmapOptions == null) {
            return this.f87519I;
        }
        if (!this.f87498y.f87402S.m94685l()) {
            return (this.f87477d * this.f87519I) / bitmapOptions.outWidth;
        }
        float f11 = this.f87477d;
        float f12 = this.f87519I;
        return Math.min((f11 * f12) / bitmapOptions.outWidth, (this.f87478e * f12) / bitmapOptions.outHeight);
    }

    /* renamed from: G */
    public final float m94818G(C23508a bpi) {
        if (bpi == null || bpi.m94588c()) {
            return this.f87519I;
        }
        Bitmap bitmap = bpi.f87323d;
        return (bitmap == null || bitmap.isRecycled()) ? m94817F(bpi.f87321b.bitmapData.mBitmapOptions) : this.f87498y.f87402S.m94685l() ? Math.min((this.f87477d * this.f87519I) / bpi.f87323d.getWidth(), (this.f87478e * this.f87519I) / bpi.f87323d.getHeight()) : (this.f87477d * this.f87519I) / bpi.f87323d.getWidth();
    }

    /* renamed from: H */
    public final PointF m94819H(BitmapFactory.Options bitmapOptions) {
        PointF pointF = new PointF(0.0f, 0.0f);
        if (bitmapOptions != null) {
            float fM94817F = m94817F(bitmapOptions);
            this.f87523M = bitmapOptions.outWidth * fM94817F;
            this.f87524N = bitmapOptions.outHeight * fM94817F;
        }
        pointF.x = Math.max(this.f87477d, this.f87523M);
        pointF.y = Math.max(this.f87478e, this.f87524N);
        return pointF;
    }

    /* renamed from: L */
    public void m94821L(Canvas canvas, C23508a bpi, float dx2, float dy2, boolean isCurPage) {
        Bitmap bitmap;
        Bitmap bitmap2;
        try {
            this.f87527Q = new Matrix();
            float fM94818G = m94818G(bpi);
            if (bpi != null && (bitmap2 = bpi.f87323d) != null && !bitmap2.isRecycled() && !bpi.m94588c()) {
                this.f87523M = bpi.f87323d.getWidth() * fM94818G;
                this.f87524N = bpi.f87323d.getHeight() * fM94818G;
            }
            int i11 = this.f87477d;
            float f11 = i11;
            float f12 = this.f87523M;
            if (f11 > f12) {
                dx2 += (i11 - f12) / 2.0f;
            }
            float f13 = dx2;
            int i12 = this.f87478e;
            float f14 = i12;
            float f15 = this.f87524N;
            float f16 = f14 > f15 ? ((i12 - f15) / 2.0f) + dy2 : dy2;
            this.f87527Q.setScale(fM94818G, fM94818G);
            this.f87527Q.postTranslate(f13, f16);
            if (bpi == null || (bitmap = bpi.f87323d) == null || bitmap.isRecycled() || bpi.m94588c()) {
                canvas.drawRect(f13, f16, f13 + this.f87523M, f16 + this.f87524N, this.f87525O);
            } else {
                canvas.drawBitmap(bpi.f87323d, this.f87527Q, null);
                bpi.f87325f = new RectF(f13, f16, this.f87523M + f13, this.f87524N + f16);
            }
            if (!isCurPage || this.f87484k || this.f87498y.m94702B() || bpi == null || bpi.f87325f == null || bpi.m94588c()) {
                return;
            }
            this.f87469A.drawCurPageNote(bpi);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: M */
    public void m94822M() {
        PointF pointFM94820I = m94820I(this.f87480g);
        RectF rectF = this.f87517G;
        rectF.right = rectF.left + pointFM94820I.x;
        rectF.bottom = rectF.top + pointFM94820I.y;
        PointF pointFM94820I2 = m94820I(this.f87481h);
        if (pointFM94820I2 == null) {
            this.f87518H.set(this.f87517G);
        } else {
            this.f87518H.set(0.0f, 0.0f, pointFM94820I2.x, pointFM94820I2.y);
        }
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: f */
    public void mo94764f() {
        if (this.f87487n) {
            this.f87517G.offsetTo(this.f87483j.getCurrX() + this.f87516F.x, this.f87483j.getCurrY() + this.f87516F.y);
        } else {
            this.f87517G.offsetTo(this.f87483j.getCurrX(), this.f87483j.getCurrY());
        }
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: h */
    public boolean mo94765h(MotionEvent event) {
        if (this.f87495v) {
            this.f87522L.onTouchEvent(event);
        }
        if (!this.f87520J) {
            if (super.mo94765h(event)) {
                return true;
            }
            if (this.f87521K && !this.f87484k) {
                int action = event.getAction();
                if (action == 2) {
                    this.f87469A.onLongPressMove(event);
                } else if (action == 1) {
                    this.f87469A.onLongPressUp(event);
                    this.f87521K = false;
                }
            }
        }
        return false;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: m */
    public void mo94766m(Canvas canvas) {
        canvas.drawColor(this.f87492s);
        mo94770J();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        if (this.f87520J) {
            return true;
        }
        Scroller scroller = this.f87483j;
        RectF rectF = this.f87517G;
        scroller.fling((int) rectF.left, (int) rectF.top, (int) velocityX, (int) velocityY, (int) (this.f87477d - rectF.width()), 0, (int) (this.f87478e - this.f87517G.height()), 0);
        this.f87475b.postInvalidate();
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
        if (this.f87484k || this.f87520J) {
            return;
        }
        this.f87469A.onLongPress(e11);
        this.f87521K = true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        this.f87517G.offset(-distanceX, -distanceY);
        this.f87475b.postInvalidate();
        return true;
    }

    public AbstractScaleGestureDetectorOnScaleGestureListenerC23519l() {
        this.f87495v = true;
        Paint paint = new Paint();
        this.f87525O = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f87488o = new Handler();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: B */
    public void mo94777B(int w11, int h11) {
        super.mo94777B(w11, h11);
        this.f87523M = w11;
        this.f87524N = h11;
        this.f87477d = w11;
        this.f87478e = h11;
    }

    /* renamed from: J */
    public void mo94770J() {
        m94822M();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: n */
    public void mo94790n() {
        super.mo94790n();
        this.f87519I = 1.0f;
        mo94793r();
        this.f87485l.m94635T(true);
        this.f87485l.m94637V(this.f87477d, this.f87478e);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: o */
    public void mo94791o() {
        super.mo94791o();
        this.f87516F.set(0.0f, 0.0f);
        this.f87526P = true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        C6335d.m22919d().mo22905d(this.f87474a, "onScale()-mScaleRatio:" + this.f87519I);
        float f11 = this.f87519I;
        float scaleFactor = detector.getScaleFactor() * f11;
        this.f87519I = scaleFactor;
        if (scaleFactor < 1.0f) {
            this.f87519I = 1.0f;
        } else if (scaleFactor > 2.0f) {
            this.f87519I = 2.0f;
        }
        float f12 = this.f87519I / f11;
        this.f87517G.offsetTo(detector.getFocusX() - ((detector.getFocusX() - this.f87517G.left) * f12), detector.getFocusY() - ((detector.getFocusY() - this.f87517G.top) * f12));
        this.f87475b.postInvalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        C6335d.m22919d().mo22905d(this.f87474a, "onScaleBegin()");
        if (this.f87495v && !this.f87484k) {
            this.f87520J = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
        C6335d.m22919d().mo22905d(this.f87474a, "onScaleEnd()");
        this.f87520J = false;
        C23509b c23509b = this.f87485l;
        float f11 = this.f87477d;
        float f12 = this.f87519I;
        c23509b.m94637V(f11 * f12, this.f87478e * f12);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: q */
    public void mo94776q(boolean isRunInMainThread) {
        super.mo94776q(isRunInMainThread);
        mo94770J();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: r */
    public void mo94793r() {
        super.mo94793r();
        this.f87517G.offsetTo(0.0f, 0.0f);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: t */
    public void mo94794t(int mBlankPageColor) {
        super.mo94794t(mBlankPageColor);
        this.f87525O.setColor(mBlankPageColor);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: v */
    public void mo94768v(BookView mBookView) {
        super.mo94768v(mBookView);
        this.f87522L = new ScaleGestureDetector(this.f87476c, this);
    }
}
