package com.chaoxing.imageeditlibrary.editimage.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import mc.InterfaceC37729d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PinchImageView extends AppCompatImageView {

    /* renamed from: s */
    public static final int f24240s = 200;

    /* renamed from: t */
    public static final float f24241t = 0.9f;

    /* renamed from: u */
    public static final float f24242u = 4.0f;

    /* renamed from: v */
    public static final int f24243v = 0;

    /* renamed from: w */
    public static final int f24244w = 1;

    /* renamed from: x */
    public static final int f24245x = 2;

    /* renamed from: y */
    public static final int f24246y = 50;

    /* renamed from: a */
    public View.OnClickListener f24247a;

    /* renamed from: b */
    public View.OnLongClickListener f24248b;

    /* renamed from: c */
    public Matrix f24249c;

    /* renamed from: d */
    public RectF f24250d;

    /* renamed from: e */
    public int f24251e;

    /* renamed from: f */
    public List<InterfaceC7568g> f24252f;

    /* renamed from: g */
    public List<InterfaceC7568g> f24253g;

    /* renamed from: h */
    public int f24254h;

    /* renamed from: i */
    public C7564c f24255i;

    /* renamed from: j */
    public PointF f24256j;

    /* renamed from: k */
    public PointF f24257k;

    /* renamed from: l */
    public float f24258l;

    /* renamed from: m */
    public C7570i f24259m;

    /* renamed from: n */
    public C7563b f24260n;

    /* renamed from: o */
    public GestureDetector f24261o;

    /* renamed from: p */
    public InterfaceC37729d f24262p;

    /* renamed from: q */
    public float f24263q;

    /* renamed from: r */
    public float f24264r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$a */
    public class C7562a extends GestureDetector.SimpleOnGestureListener {
        public C7562a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (PinchImageView.this.f24251e == 1 && (PinchImageView.this.f24259m == null || !PinchImageView.this.f24259m.isRunning())) {
                PinchImageView.this.m28336r(motionEvent.getX(), motionEvent.getY());
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (PinchImageView.this.f24251e != 0) {
                return true;
            }
            if (PinchImageView.this.f24259m != null && PinchImageView.this.f24259m.isRunning()) {
                return true;
            }
            PinchImageView.this.m28337s(f11, f12);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (PinchImageView.this.f24248b != null) {
                PinchImageView.this.f24248b.onLongClick(PinchImageView.this);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (PinchImageView.this.f24247a == null) {
                return true;
            }
            PinchImageView.this.f24247a.onClick(PinchImageView.this);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$b */
    public class C7563b extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public float[] f24266a;

        public C7563b(float f11, float f12) {
            setFloatValues(0.0f, 1.0f);
            setDuration(1000000L);
            addUpdateListener(this);
            this.f24266a = new float[]{f11, f12};
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PinchImageView pinchImageView = PinchImageView.this;
            float[] fArr = this.f24266a;
            boolean zM28330F = pinchImageView.m28330F(fArr[0], fArr[1]);
            float[] fArr2 = this.f24266a;
            float f11 = fArr2[0] * 0.9f;
            fArr2[0] = f11;
            float f12 = fArr2[1] * 0.9f;
            fArr2[1] = f12;
            if (!zM28330F || C7565d.m28347d(0.0f, 0.0f, f11, f12) < 1.0f) {
                valueAnimator.cancel();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$c */
    public class C7564c extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public float[] f24268a = new float[4];

        /* renamed from: b */
        public float[] f24269b = new float[4];

        /* renamed from: c */
        public float[] f24270c = new float[4];

        public C7564c(RectF rectF, RectF rectF2, long j11) {
            setFloatValues(0.0f, 1.0f);
            setDuration(j11);
            addUpdateListener(this);
            float[] fArr = this.f24268a;
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            fArr[2] = rectF.right;
            fArr[3] = rectF.bottom;
            float[] fArr2 = this.f24269b;
            fArr2[0] = rectF2.left;
            fArr2[1] = rectF2.top;
            fArr2[2] = rectF2.right;
            fArr2[3] = rectF2.bottom;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (int i11 = 0; i11 < 4; i11++) {
                float[] fArr = this.f24270c;
                float f11 = this.f24268a[i11];
                fArr[i11] = f11 + ((this.f24269b[i11] - f11) * fFloatValue);
            }
            if (PinchImageView.this.f24250d == null) {
                PinchImageView.this.f24250d = new RectF();
            }
            RectF rectF = PinchImageView.this.f24250d;
            float[] fArr2 = this.f24270c;
            rectF.set(fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
            PinchImageView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$d */
    public static class C7565d {

        /* renamed from: a */
        public static C7566e f24272a = new C7566e(16);

        /* renamed from: b */
        public static C7569h f24273b = new C7569h(16);

        /* renamed from: c */
        public static float[] m28346c(float f11, float f12, float f13, float f14) {
            return new float[]{(f11 + f13) / 2.0f, (f12 + f14) / 2.0f};
        }

        /* renamed from: d */
        public static float m28347d(float f11, float f12, float f13, float f14) {
            float f15 = f11 - f13;
            float f16 = f12 - f14;
            return (float) Math.sqrt((f15 * f15) + (f16 * f16));
        }

        /* renamed from: e */
        public static float[] m28348e(Matrix matrix) {
            if (matrix == null) {
                return new float[2];
            }
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            return new float[]{fArr[0], fArr[4]};
        }

        /* renamed from: f */
        public static float[] m28349f(float[] fArr, Matrix matrix) {
            if (fArr == null || matrix == null) {
                return new float[2];
            }
            float[] fArr2 = new float[2];
            Matrix matrixM28351h = m28351h();
            matrix.invert(matrixM28351h);
            matrixM28351h.mapPoints(fArr2, fArr);
            m28350g(matrixM28351h);
            return fArr2;
        }

        /* renamed from: a */
        public static void m28344a(RectF rectF, RectF rectF2, Matrix matrix) {
            if (rectF == null || rectF2 == null || matrix == null || rectF.width() == 0.0f || rectF.height() == 0.0f) {
                return;
            }
            matrix.reset();
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(rectF2.width() / rectF.width(), rectF2.height() / rectF.height());
            matrix.postTranslate(rectF2.left, rectF2.top);
        }

        /* renamed from: b */
        public static void m28345b(RectF rectF, float f11, float f12, ImageView.ScaleType scaleType, RectF rectF2) {
            float fWidth;
            float fHeight;
            if (rectF == null || rectF2 == null) {
                return;
            }
            float fWidth2 = 0.0f;
            if (f11 == 0.0f || f12 == 0.0f) {
                return;
            }
            if (scaleType == null) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            rectF2.setEmpty();
            if (ImageView.ScaleType.FIT_XY.equals(scaleType)) {
                rectF2.set(rectF);
                return;
            }
            if (ImageView.ScaleType.CENTER.equals(scaleType)) {
                Matrix matrixM28351h = m28351h();
                RectF rectFM28355l = m28355l(0.0f, 0.0f, f11, f12);
                matrixM28351h.setTranslate((rectF.width() - f11) * 0.5f, (rectF.height() - f12) * 0.5f);
                matrixM28351h.mapRect(rectF2, rectFM28355l);
                m28353j(rectFM28355l);
                m28350g(matrixM28351h);
                rectF2.left += rectF.left;
                rectF2.right += rectF.left;
                rectF2.top += rectF.top;
                rectF2.bottom += rectF.top;
                return;
            }
            if (ImageView.ScaleType.CENTER_CROP.equals(scaleType)) {
                Matrix matrixM28351h2 = m28351h();
                RectF rectFM28355l2 = m28355l(0.0f, 0.0f, f11, f12);
                if (rectF.height() * f11 > rectF.width() * f12) {
                    fWidth = rectF.height() / f12;
                    fWidth2 = (rectF.width() - (f11 * fWidth)) * 0.5f;
                    fHeight = 0.0f;
                } else {
                    fWidth = rectF.width() / f11;
                    fHeight = (rectF.height() - (f12 * fWidth)) * 0.5f;
                }
                matrixM28351h2.setScale(fWidth, fWidth);
                matrixM28351h2.postTranslate(fWidth2, fHeight);
                matrixM28351h2.mapRect(rectF2, rectFM28355l2);
                m28353j(rectFM28355l2);
                m28350g(matrixM28351h2);
                rectF2.left += rectF.left;
                rectF2.right += rectF.left;
                rectF2.top += rectF.top;
                rectF2.bottom += rectF.top;
                return;
            }
            if (ImageView.ScaleType.CENTER_INSIDE.equals(scaleType)) {
                Matrix matrixM28351h3 = m28351h();
                RectF rectFM28355l3 = m28355l(0.0f, 0.0f, f11, f12);
                float fMin = (f11 > rectF.width() || f12 > rectF.height()) ? Math.min(rectF.width() / f11, rectF.height() / f12) : 1.0f;
                float fWidth3 = (rectF.width() - (f11 * fMin)) * 0.5f;
                float fHeight2 = (rectF.height() - (f12 * fMin)) * 0.5f;
                matrixM28351h3.setScale(fMin, fMin);
                matrixM28351h3.postTranslate(fWidth3, fHeight2);
                matrixM28351h3.mapRect(rectF2, rectFM28355l3);
                m28353j(rectFM28355l3);
                m28350g(matrixM28351h3);
                rectF2.left += rectF.left;
                rectF2.right += rectF.left;
                rectF2.top += rectF.top;
                rectF2.bottom += rectF.top;
                return;
            }
            if (ImageView.ScaleType.FIT_CENTER.equals(scaleType)) {
                Matrix matrixM28351h4 = m28351h();
                RectF rectFM28355l4 = m28355l(0.0f, 0.0f, f11, f12);
                RectF rectFM28355l5 = m28355l(0.0f, 0.0f, f11, f12);
                RectF rectFM28355l6 = m28355l(0.0f, 0.0f, rectF.width(), rectF.height());
                matrixM28351h4.setRectToRect(rectFM28355l5, rectFM28355l6, Matrix.ScaleToFit.CENTER);
                matrixM28351h4.mapRect(rectF2, rectFM28355l4);
                m28353j(rectFM28355l6);
                m28353j(rectFM28355l5);
                m28353j(rectFM28355l4);
                m28350g(matrixM28351h4);
                rectF2.left += rectF.left;
                rectF2.right += rectF.left;
                rectF2.top += rectF.top;
                rectF2.bottom += rectF.top;
                return;
            }
            if (ImageView.ScaleType.FIT_START.equals(scaleType)) {
                Matrix matrixM28351h5 = m28351h();
                RectF rectFM28355l7 = m28355l(0.0f, 0.0f, f11, f12);
                RectF rectFM28355l8 = m28355l(0.0f, 0.0f, f11, f12);
                RectF rectFM28355l9 = m28355l(0.0f, 0.0f, rectF.width(), rectF.height());
                matrixM28351h5.setRectToRect(rectFM28355l8, rectFM28355l9, Matrix.ScaleToFit.START);
                matrixM28351h5.mapRect(rectF2, rectFM28355l7);
                m28353j(rectFM28355l9);
                m28353j(rectFM28355l8);
                m28353j(rectFM28355l7);
                m28350g(matrixM28351h5);
                rectF2.left += rectF.left;
                rectF2.right += rectF.left;
                rectF2.top += rectF.top;
                rectF2.bottom += rectF.top;
                return;
            }
            if (!ImageView.ScaleType.FIT_END.equals(scaleType)) {
                rectF2.set(rectF);
                return;
            }
            Matrix matrixM28351h6 = m28351h();
            RectF rectFM28355l10 = m28355l(0.0f, 0.0f, f11, f12);
            RectF rectFM28355l11 = m28355l(0.0f, 0.0f, f11, f12);
            RectF rectFM28355l12 = m28355l(0.0f, 0.0f, rectF.width(), rectF.height());
            matrixM28351h6.setRectToRect(rectFM28355l11, rectFM28355l12, Matrix.ScaleToFit.END);
            matrixM28351h6.mapRect(rectF2, rectFM28355l10);
            m28353j(rectFM28355l12);
            m28353j(rectFM28355l11);
            m28353j(rectFM28355l10);
            m28350g(matrixM28351h6);
            rectF2.left += rectF.left;
            rectF2.right += rectF.left;
            rectF2.top += rectF.top;
            rectF2.bottom += rectF.top;
        }

        /* renamed from: g */
        public static void m28350g(Matrix matrix) {
            f24272a.m28361a(matrix);
        }

        /* renamed from: h */
        public static Matrix m28351h() {
            return f24272a.m28362d();
        }

        /* renamed from: i */
        public static Matrix m28352i(Matrix matrix) {
            Matrix matrixM28362d = f24272a.m28362d();
            if (matrix != null) {
                matrixM28362d.set(matrix);
            }
            return matrixM28362d;
        }

        /* renamed from: j */
        public static void m28353j(RectF rectF) {
            f24273b.m28361a(rectF);
        }

        /* renamed from: k */
        public static RectF m28354k() {
            return f24273b.m28362d();
        }

        /* renamed from: l */
        public static RectF m28355l(float f11, float f12, float f13, float f14) {
            RectF rectFM28362d = f24273b.m28362d();
            rectFM28362d.set(f11, f12, f13, f14);
            return rectFM28362d;
        }

        /* renamed from: m */
        public static RectF m28356m(RectF rectF) {
            RectF rectFM28362d = f24273b.m28362d();
            if (rectF != null) {
                rectFM28362d.set(rectF);
            }
            return rectFM28362d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$e */
    public static class C7566e extends AbstractC7567f<Matrix> {
        @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.AbstractC7567f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Matrix mo28357b() {
            return new Matrix();
        }

        public C7566e(int i11) {
            super(i11);
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.AbstractC7567f
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Matrix mo28358c(Matrix matrix) {
            matrix.reset();
            return matrix;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$f */
    public static abstract class AbstractC7567f<T> {

        /* renamed from: a */
        public int f24274a;

        /* renamed from: b */
        public Queue<T> f24275b = new LinkedList();

        /* renamed from: b */
        public abstract T mo28357b();

        /* renamed from: c */
        public abstract T mo28358c(T t11);

        /* renamed from: d */
        public synchronized T m28362d() {
            try {
                if (this.f24275b.size() == 0) {
                    return mo28357b();
                }
                return mo28358c(this.f24275b.poll());
            } catch (Exception e11) {
                e11.printStackTrace();
                return mo28357b();
            }
        }

        /* renamed from: a */
        public void m28361a(T t11) {
            if (t11 == null || this.f24275b.size() >= this.f24274a) {
                return;
            }
            this.f24275b.offer(t11);
        }

        public AbstractC7567f(int i11) {
            this.f24274a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$g */
    public interface InterfaceC7568g {
        /* renamed from: a */
        void mo28137a(PinchImageView pinchImageView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$h */
    public static class C7569h extends AbstractC7567f<RectF> {
        @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.AbstractC7567f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public RectF mo28357b() {
            return new RectF();
        }

        @Override // com.chaoxing.imageeditlibrary.editimage.view.PinchImageView.AbstractC7567f
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public RectF mo28358c(RectF rectF) {
            if (rectF == null) {
                return new RectF();
            }
            rectF.setEmpty();
            return rectF;
        }

        public C7569h(int i11) {
            super(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.PinchImageView$i */
    public class C7570i extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public float[] f24276a;

        /* renamed from: b */
        public float[] f24277b;

        /* renamed from: c */
        public float[] f24278c;

        public C7570i(PinchImageView pinchImageView, Matrix matrix, Matrix matrix2) {
            this(matrix, matrix2, 200L);
        }

        public C7570i(Matrix matrix, Matrix matrix2, long j11) {
            this.f24276a = new float[9];
            this.f24277b = new float[9];
            this.f24278c = new float[9];
            setFloatValues(0.0f, 1.0f);
            setDuration(j11);
            addUpdateListener(this);
            matrix.getValues(this.f24276a);
            matrix2.getValues(this.f24277b);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f24278c;
                float f11 = this.f24276a[i11];
                fArr[i11] = f11 + ((this.f24277b[i11] - f11) * fFloatValue);
            }
            PinchImageView.this.f24249c.setValues(this.f24278c);
            PinchImageView.this.m28335q();
            PinchImageView.this.invalidate();
        }
    }

    public PinchImageView(Context context) {
        super(context);
        this.f24249c = new Matrix();
        this.f24251e = 0;
        this.f24256j = new PointF();
        this.f24257k = new PointF();
        this.f24258l = 0.0f;
        this.f24261o = new GestureDetector(getContext(), new C7562a());
        this.f24263q = 0.0f;
        this.f24264r = 0.0f;
        m28324x();
    }

    /* renamed from: x */
    private void m28324x() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: A */
    public void m28325A(InterfaceC7568g interfaceC7568g) {
        if (interfaceC7568g == null) {
            return;
        }
        if (this.f24254h == 0) {
            List<InterfaceC7568g> list = this.f24252f;
            if (list != null) {
                list.remove(interfaceC7568g);
                return;
            }
            return;
        }
        if (this.f24253g == null && this.f24252f != null) {
            this.f24253g = new ArrayList(this.f24252f);
        }
        List<InterfaceC7568g> list2 = this.f24253g;
        if (list2 != null) {
            list2.remove(interfaceC7568g);
        }
    }

    /* renamed from: B */
    public void m28326B() {
        this.f24249c.reset();
        m28335q();
        this.f24250d = null;
        this.f24251e = 0;
        this.f24256j.set(0.0f, 0.0f);
        this.f24257k.set(0.0f, 0.0f);
        this.f24258l = 0.0f;
        C7564c c7564c = this.f24255i;
        if (c7564c != null) {
            c7564c.cancel();
            this.f24255i = null;
        }
        m28334p();
        invalidate();
    }

    /* renamed from: C */
    public final void m28327C(float f11, float f12, float f13, float f14) {
        this.f24258l = C7565d.m28348e(this.f24249c)[0] / C7565d.m28347d(f11, f12, f13, f14);
        float[] fArrM28349f = C7565d.m28349f(C7565d.m28346c(f11, f12, f13, f14), this.f24249c);
        this.f24257k.set(fArrM28349f[0], fArrM28349f[1]);
    }

    /* renamed from: G */
    public void m28331G(RectF rectF, long j11) {
        if (rectF == null) {
            return;
        }
        C7564c c7564c = this.f24255i;
        if (c7564c != null) {
            c7564c.cancel();
            this.f24255i = null;
        }
        if (j11 > 0 && this.f24250d != null) {
            C7564c c7564c2 = new C7564c(this.f24250d, rectF, j11);
            this.f24255i = c7564c2;
            c7564c2.start();
        } else {
            if (this.f24250d == null) {
                this.f24250d = new RectF();
            }
            this.f24250d.set(rectF);
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        if (this.f24251e == 2) {
            return true;
        }
        RectF rectFM28339u = m28339u(null);
        if (rectFM28339u == null || rectFM28339u.isEmpty()) {
            return false;
        }
        return i11 > 0 ? rectFM28339u.right > ((float) getWidth()) : rectFM28339u.left < 0.0f;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i11) {
        if (this.f24251e == 2) {
            return true;
        }
        RectF rectFM28339u = m28339u(null);
        if (rectFM28339u == null || rectFM28339u.isEmpty()) {
            return false;
        }
        return i11 > 0 ? rectFM28339u.bottom > ((float) getHeight()) : rectFM28339u.top < 0.0f;
    }

    public RectF getMask() {
        if (this.f24250d != null) {
            return new RectF(this.f24250d);
        }
        return null;
    }

    public float getMaxScale() {
        return 4.0f;
    }

    public int getPinchMode() {
        return this.f24251e;
    }

    /* renamed from: n */
    public void m28332n(InterfaceC7568g interfaceC7568g) {
        if (interfaceC7568g == null) {
            return;
        }
        if (this.f24254h == 0) {
            if (this.f24252f == null) {
                this.f24252f = new ArrayList();
            }
            this.f24252f.add(interfaceC7568g);
        } else {
            if (this.f24253g == null) {
                if (this.f24252f != null) {
                    this.f24253g = new ArrayList(this.f24252f);
                } else {
                    this.f24253g = new ArrayList();
                }
            }
            this.f24253g.add(interfaceC7568g);
        }
    }

    /* renamed from: o */
    public float m28333o(float f11, float f12) {
        if (f12 * f11 < 4.0f) {
            return 4.0f;
        }
        return f11;
    }

    /* renamed from: p */
    public final void m28334p() {
        C7570i c7570i = this.f24259m;
        if (c7570i != null) {
            c7570i.cancel();
            this.f24259m = null;
        }
        C7563b c7563b = this.f24260n;
        if (c7563b != null) {
            c7563b.cancel();
            this.f24260n = null;
        }
    }

    /* renamed from: q */
    public final void m28335q() {
        List<InterfaceC7568g> list;
        List<InterfaceC7568g> list2 = this.f24252f;
        if (list2 == null) {
            return;
        }
        this.f24254h++;
        Iterator<InterfaceC7568g> it = list2.iterator();
        while (it.hasNext()) {
            it.next().mo28137a(this);
        }
        int i11 = this.f24254h - 1;
        this.f24254h = i11;
        if (i11 != 0 || (list = this.f24253g) == null) {
            return;
        }
        this.f24252f = list;
        this.f24253g = null;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f24247a = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f24248b = onLongClickListener;
    }

    public void setOnViewTouthListener(InterfaceC37729d interfaceC37729d) {
        this.f24262p = interfaceC37729d;
    }

    /* renamed from: u */
    public RectF m28339u(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (!m28342y()) {
            return rectF;
        }
        Matrix matrixM28351h = C7565d.m28351h();
        m28338t(matrixM28351h);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixM28351h.mapRect(rectF);
        C7565d.m28350g(matrixM28351h);
        return rectF;
    }

    /* renamed from: v */
    public Matrix m28340v(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (m28342y()) {
            RectF rectFM28355l = C7565d.m28355l(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFM28355l2 = C7565d.m28355l(0.0f, 0.0f, getWidth(), getHeight());
            matrix.setRectToRect(rectFM28355l, rectFM28355l2, Matrix.ScaleToFit.CENTER);
            C7565d.m28353j(rectFM28355l2);
            C7565d.m28353j(rectFM28355l);
        }
        return matrix;
    }

    /* renamed from: w */
    public Matrix m28341w(Matrix matrix) {
        if (matrix == null) {
            return new Matrix(this.f24249c);
        }
        matrix.set(this.f24249c);
        return matrix;
    }

    /* renamed from: z */
    public void m28343z(Matrix matrix, long j11) {
        if (matrix == null) {
            return;
        }
        this.f24251e = 0;
        m28334p();
        if (j11 <= 0) {
            this.f24249c.set(matrix);
            m28335q();
            invalidate();
        } else {
            C7570i c7570i = new C7570i(this.f24249c, matrix, j11);
            this.f24259m = c7570i;
            c7570i.start();
        }
    }

    /* renamed from: D */
    public final void m28328D(PointF pointF, float f11, float f12, PointF pointF2) {
        if (!m28342y()) {
            return;
        }
        float f13 = f11 * f12;
        Matrix matrixM28351h = C7565d.m28351h();
        matrixM28351h.postScale(f13, f13, pointF.x, pointF.y);
        matrixM28351h.postTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        this.f24249c.set(matrixM28351h);
        C7565d.m28350g(matrixM28351h);
        m28335q();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m28329E() {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        if (!m28342y()) {
            return;
        }
        Matrix matrixM28351h = C7565d.m28351h();
        m28338t(matrixM28351h);
        boolean z11 = false;
        float f16 = C7565d.m28348e(matrixM28351h)[0];
        float f17 = C7565d.m28348e(this.f24249c)[0];
        float width = getWidth();
        float height = getHeight();
        float maxScale = getMaxScale();
        if (f16 > maxScale) {
            f11 = maxScale / f16;
        } else {
            f11 = 1.0f;
        }
        if (f17 * f11 < 1.0f) {
            f11 = 1.0f / f17;
        }
        boolean z12 = true;
        if (f11 != 1.0f) {
            z11 = true;
        }
        Matrix matrixM28352i = C7565d.m28352i(matrixM28351h);
        PointF pointF = this.f24256j;
        matrixM28352i.postScale(f11, f11, pointF.x, pointF.y);
        RectF rectFM28355l = C7565d.m28355l(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixM28352i.mapRect(rectFM28355l);
        float f18 = rectFM28355l.right;
        float f19 = rectFM28355l.left;
        if (f18 - f19 < width) {
            width /= 2.0f;
            f18 = (f18 + f19) / 2.0f;
        } else {
            if (f19 > 0.0f) {
                f12 = -f19;
            } else if (f18 >= width) {
                f12 = 0.0f;
            }
            f13 = rectFM28355l.bottom;
            f14 = rectFM28355l.top;
            if (f13 - f14 >= height) {
                height /= 2.0f;
                f13 = (f13 + f14) / 2.0f;
            } else {
                if (f14 > 0.0f) {
                    f15 = -f14;
                } else if (f13 >= height) {
                    f15 = 0.0f;
                }
                if (f12 == 0.0f && f15 == 0.0f) {
                    z12 = z11;
                }
                if (z12) {
                    Matrix matrixM28352i2 = C7565d.m28352i(this.f24249c);
                    PointF pointF2 = this.f24256j;
                    matrixM28352i2.postScale(f11, f11, pointF2.x, pointF2.y);
                    matrixM28352i2.postTranslate(f12, f15);
                    m28334p();
                    C7570i c7570i = new C7570i(this, this.f24249c, matrixM28352i2);
                    this.f24259m = c7570i;
                    c7570i.start();
                    C7565d.m28350g(matrixM28352i2);
                }
                C7565d.m28353j(rectFM28355l);
                C7565d.m28350g(matrixM28352i);
                C7565d.m28350g(matrixM28351h);
            }
            f15 = height - f13;
            if (f12 == 0.0f) {
                z12 = z11;
            }
            if (z12) {
            }
            C7565d.m28353j(rectFM28355l);
            C7565d.m28350g(matrixM28352i);
            C7565d.m28350g(matrixM28351h);
        }
        f12 = width - f18;
        f13 = rectFM28355l.bottom;
        f14 = rectFM28355l.top;
        if (f13 - f14 >= height) {
        }
        f15 = height - f13;
        if (f12 == 0.0f) {
        }
        if (z12) {
        }
        C7565d.m28353j(rectFM28355l);
        C7565d.m28350g(matrixM28352i);
        C7565d.m28350g(matrixM28351h);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m28330F(float f11, float f12) {
        if (!m28342y()) {
            return false;
        }
        RectF rectFM28354k = C7565d.m28354k();
        m28339u(rectFM28354k);
        float width = getWidth();
        float height = getHeight();
        float f13 = rectFM28354k.right;
        float f14 = rectFM28354k.left;
        if (f13 - f14 >= width) {
            if (f14 + f11 > 0.0f) {
                if (f14 >= 0.0f) {
                    f11 = 0.0f;
                } else {
                    f11 = -f14;
                }
            } else if (f13 + f11 < width) {
                if (f13 > width) {
                    f11 = width - f13;
                }
            }
        }
        float f15 = rectFM28354k.bottom;
        float f16 = rectFM28354k.top;
        if (f15 - f16 >= height) {
            if (f16 + f12 > 0.0f) {
                if (f16 >= 0.0f) {
                    f12 = 0.0f;
                } else {
                    f12 = -f16;
                }
            } else if (f15 + f12 < height) {
                if (f15 > height) {
                    f12 = height - f15;
                }
            }
        }
        C7565d.m28353j(rectFM28354k);
        this.f24249c.postTranslate(f11, f12);
        m28335q();
        invalidate();
        if (f11 == 0.0f && f12 == 0.0f) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (m28342y()) {
            Matrix matrixM28351h = C7565d.m28351h();
            setImageMatrix(m28338t(matrixM28351h));
            C7565d.m28350g(matrixM28351h);
        }
        if (this.f24250d != null) {
            canvas.save();
            canvas.clipRect(this.f24250d);
            super.onDraw(canvas);
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC37729d interfaceC37729d;
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 1 && action != 3) {
            if (action == 6) {
                if (this.f24251e == 2 && motionEvent.getPointerCount() > 2) {
                    if ((motionEvent.getAction() >> 8) == 0) {
                        m28327C(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                    } else if ((motionEvent.getAction() >> 8) == 1) {
                        m28327C(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                    }
                }
            } else if (action == 0) {
                InterfaceC37729d interfaceC37729d2 = this.f24262p;
                if (interfaceC37729d2 != null) {
                    interfaceC37729d2.mo28140a();
                }
                C7570i c7570i = this.f24259m;
                if (c7570i == null || !c7570i.isRunning()) {
                    m28334p();
                    this.f24251e = 1;
                    this.f24256j.set(motionEvent.getX(), motionEvent.getY());
                }
            } else if (action == 5) {
                m28334p();
                this.f24251e = 2;
                m28327C(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
            } else if (action == 2) {
                C7570i c7570i2 = this.f24259m;
                if (c7570i2 == null || !c7570i2.isRunning()) {
                    int i11 = this.f24251e;
                    if (i11 == 1) {
                        m28330F(motionEvent.getX() - this.f24256j.x, motionEvent.getY() - this.f24256j.y);
                        this.f24256j.set(motionEvent.getX(), motionEvent.getY());
                    } else if (i11 == 2 && motionEvent.getPointerCount() > 1) {
                        float fM28347d = C7565d.m28347d(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                        float[] fArrM28346c = C7565d.m28346c(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                        this.f24256j.set(fArrM28346c[0], fArrM28346c[1]);
                        m28328D(this.f24257k, this.f24258l, fM28347d, this.f24256j);
                    }
                }
                if ((Math.abs(motionEvent.getX() - this.f24263q) > 50.0f || Math.abs(motionEvent.getY() - this.f24264r) > 50.0f) && (interfaceC37729d = this.f24262p) != null) {
                    interfaceC37729d.mo28142c();
                }
            }
        } else {
            if (this.f24251e == 2) {
                m28329E();
            }
            this.f24251e = 0;
            InterfaceC37729d interfaceC37729d3 = this.f24262p;
            if (interfaceC37729d3 != null) {
                interfaceC37729d3.mo28141b();
            }
            this.f24263q = motionEvent.getX();
            this.f24264r = motionEvent.getY();
        }
        this.f24261o.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: r */
    public final void m28336r(float f11, float f12) {
        float f13;
        if (!m28342y()) {
            return;
        }
        Matrix matrixM28351h = C7565d.m28351h();
        m28340v(matrixM28351h);
        float f14 = C7565d.m28348e(matrixM28351h)[0];
        float f15 = C7565d.m28348e(this.f24249c)[0];
        float f16 = f14 * f15;
        float width = getWidth();
        float height = getHeight();
        float maxScale = getMaxScale();
        float fM28333o = m28333o(f14, f15);
        if (fM28333o <= maxScale) {
            maxScale = fM28333o;
        }
        if (maxScale >= f14) {
            f14 = maxScale;
        }
        Matrix matrixM28352i = C7565d.m28352i(this.f24249c);
        float f17 = f14 / f16;
        matrixM28352i.postScale(f17, f17, f11, f12);
        float f18 = width / 2.0f;
        float f19 = height / 2.0f;
        matrixM28352i.postTranslate(f18 - f11, f19 - f12);
        Matrix matrixM28352i2 = C7565d.m28352i(matrixM28351h);
        matrixM28352i2.postConcat(matrixM28352i);
        float f21 = 0.0f;
        RectF rectFM28355l = C7565d.m28355l(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixM28352i2.mapRect(rectFM28355l);
        float f22 = rectFM28355l.right;
        float f23 = rectFM28355l.left;
        if (f22 - f23 < width) {
            f13 = f18 - ((f22 + f23) / 2.0f);
        } else if (f23 > 0.0f) {
            f13 = -f23;
        } else if (f22 < width) {
            f13 = width - f22;
        } else {
            f13 = 0.0f;
        }
        float f24 = rectFM28355l.bottom;
        float f25 = rectFM28355l.top;
        if (f24 - f25 < height) {
            f21 = f19 - ((f24 + f25) / 2.0f);
        } else if (f25 > 0.0f) {
            f21 = -f25;
        } else if (f24 < height) {
            f21 = height - f24;
        }
        matrixM28352i.postTranslate(f13, f21);
        m28334p();
        C7570i c7570i = new C7570i(this, this.f24249c, matrixM28352i);
        this.f24259m = c7570i;
        c7570i.start();
        C7565d.m28353j(rectFM28355l);
        C7565d.m28350g(matrixM28352i2);
        C7565d.m28350g(matrixM28352i);
        C7565d.m28350g(matrixM28351h);
    }

    /* renamed from: s */
    public final void m28337s(float f11, float f12) {
        if (!m28342y()) {
            return;
        }
        m28334p();
        C7563b c7563b = new C7563b(f11 / 60.0f, f12 / 60.0f);
        this.f24260n = c7563b;
        c7563b.start();
    }

    /* renamed from: t */
    public Matrix m28338t(Matrix matrix) {
        Matrix matrixM28340v = m28340v(matrix);
        matrixM28340v.postConcat(this.f24249c);
        return matrixM28340v;
    }

    /* renamed from: y */
    public boolean m28342y() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
    }

    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24249c = new Matrix();
        this.f24251e = 0;
        this.f24256j = new PointF();
        this.f24257k = new PointF();
        this.f24258l = 0.0f;
        this.f24261o = new GestureDetector(getContext(), new C7562a());
        this.f24263q = 0.0f;
        this.f24264r = 0.0f;
        m28324x();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public PinchImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24249c = new Matrix();
        this.f24251e = 0;
        this.f24256j = new PointF();
        this.f24257k = new PointF();
        this.f24258l = 0.0f;
        this.f24261o = new GestureDetector(getContext(), new C7562a());
        this.f24263q = 0.0f;
        this.f24264r = 0.0f;
        m28324x();
    }
}
