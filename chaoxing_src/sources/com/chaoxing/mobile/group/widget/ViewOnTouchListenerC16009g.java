package com.chaoxing.mobile.group.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.chaoxing.mobile.group.widget.AbstractC16016n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewOnTouchListenerC16009g implements InterfaceC16006d, View.OnTouchListener, AbstractC16016n.d, GestureDetector.OnDoubleTapListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: A */
    public static final boolean f57137A = false;

    /* renamed from: B */
    public static final int f57138B = -1;

    /* renamed from: C */
    public static final int f57139C = 0;

    /* renamed from: D */
    public static final int f57140D = 1;

    /* renamed from: E */
    public static final int f57141E = 2;

    /* renamed from: F */
    public static final float f57142F = 3.0f;

    /* renamed from: G */
    public static final float f57143G = 1.75f;

    /* renamed from: H */
    public static final float f57144H = 1.0f;

    /* renamed from: z */
    public static final String f57145z = "PhotoViewAttacher";

    /* renamed from: e */
    public WeakReference<ImageView> f57150e;

    /* renamed from: f */
    public ViewTreeObserver f57151f;

    /* renamed from: g */
    public GestureDetector f57152g;

    /* renamed from: h */
    public AbstractC16016n f57153h;

    /* renamed from: n */
    public e f57159n;

    /* renamed from: o */
    public f f57160o;

    /* renamed from: p */
    public g f57161p;

    /* renamed from: q */
    public View.OnLongClickListener f57162q;

    /* renamed from: r */
    public int f57163r;

    /* renamed from: s */
    public int f57164s;

    /* renamed from: t */
    public int f57165t;

    /* renamed from: u */
    public int f57166u;

    /* renamed from: v */
    public d f57167v;

    /* renamed from: x */
    public boolean f57169x;

    /* renamed from: a */
    public float f57146a = 1.0f;

    /* renamed from: b */
    public float f57147b = 1.75f;

    /* renamed from: c */
    public float f57148c = 3.0f;

    /* renamed from: d */
    public boolean f57149d = true;

    /* renamed from: i */
    public final Matrix f57154i = new Matrix();

    /* renamed from: j */
    public final Matrix f57155j = new Matrix();

    /* renamed from: k */
    public final Matrix f57156k = new Matrix();

    /* renamed from: l */
    public final RectF f57157l = new RectF();

    /* renamed from: m */
    public final float[] f57158m = new float[9];

    /* renamed from: w */
    public int f57168w = 2;

    /* renamed from: y */
    public ImageView.ScaleType f57170y = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.g$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            if (ViewOnTouchListenerC16009g.this.f57162q != null) {
                ViewOnTouchListenerC16009g.this.f57162q.onLongClick((View) ViewOnTouchListenerC16009g.this.f57150e.get());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.g$c */
    public class c implements Runnable {
        static final float ANIMATION_SCALE_PER_ITERATION_IN = 1.07f;
        static final float ANIMATION_SCALE_PER_ITERATION_OUT = 0.93f;
        private final float mDeltaScale;
        private final float mFocalX;
        private final float mFocalY;
        private final float mTargetZoom;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(final float currentZoom, final float targetZoom, final float focalX, final float focalY) {
            this.mTargetZoom = targetZoom;
            this.mFocalX = focalX;
            this.mFocalY = focalY;
            if (currentZoom < targetZoom) {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_IN;
            } else {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_OUT;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM61963s = ViewOnTouchListenerC16009g.this.m61963s();
            if (imageViewM61963s != null) {
                Matrix matrix = ViewOnTouchListenerC16009g.this.f57156k;
                float f11 = this.mDeltaScale;
                matrix.postScale(f11, f11, this.mFocalX, this.mFocalY);
                ViewOnTouchListenerC16009g.this.m61957l();
                float scale = ViewOnTouchListenerC16009g.this.getScale();
                float f12 = this.mDeltaScale;
                if ((f12 > 1.0f && scale < this.mTargetZoom) || (f12 < 1.0f && this.mTargetZoom < scale)) {
                    C16003a.m61902a(imageViewM61963s, this);
                } else {
                    float f13 = this.mTargetZoom / scale;
                    ViewOnTouchListenerC16009g.this.f57156k.postScale(f13, f13, this.mFocalX, this.mFocalY);
                    ViewOnTouchListenerC16009g.this.m61957l();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.g$d */
    public class d implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final AbstractC16013k mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC16013k.m61996f(context);
        }

        public void cancelFling() {
            this.mScroller.mo61999c(true);
        }

        public void fling(int viewWidth, int viewHeight, int velocityX, int velocityY) {
            int i11;
            int iRound;
            int i12;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC16009g.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f11 = viewWidth;
            if (f11 < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f11);
                i11 = 0;
            } else {
                i11 = iRound3;
                iRound = i11;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f12 = viewHeight;
            if (f12 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f12);
                i12 = 0;
            } else {
                i12 = iRound4;
                iRound2 = i12;
            }
            this.mCurrentX = iRound3;
            this.mCurrentY = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo61998b(iRound3, iRound4, velocityX, velocityY, i11, iRound, i12, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM61963s = ViewOnTouchListenerC16009g.this.m61963s();
            if (imageViewM61963s != null && this.mScroller.mo61997a()) {
                int iMo62000d = this.mScroller.mo62000d();
                int iMo62001e = this.mScroller.mo62001e();
                ViewOnTouchListenerC16009g.this.f57156k.postTranslate(this.mCurrentX - iMo62000d, this.mCurrentY - iMo62001e);
                ViewOnTouchListenerC16009g viewOnTouchListenerC16009g = ViewOnTouchListenerC16009g.this;
                viewOnTouchListenerC16009g.m61966x(viewOnTouchListenerC16009g.m61961q());
                this.mCurrentX = iMo62000d;
                this.mCurrentY = iMo62001e;
                C16003a.m61902a(imageViewM61963s, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.g$e */
    public interface e {
        /* renamed from: a */
        void m61968a(RectF rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.g$f */
    public interface f {
        /* renamed from: j */
        void mo56196j(View view, float x11, float y11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.g$g */
    public interface g {
        /* renamed from: e */
        void mo56197e(View view, float x11, float y11);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e11) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.g$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57172a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f57172a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57172a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57172a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57172a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57172a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: o */
    public static void m61948o(float minZoom, float midZoom, float maxZoom) {
        if (minZoom >= midZoom) {
            throw new IllegalArgumentException("MinZoom should be less than MidZoom");
        }
        if (midZoom >= maxZoom) {
            throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
        }
    }

    /* renamed from: u */
    public static boolean m61949u(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: v */
    public static boolean m61950v(final ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f57172a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: y */
    public static void m61951y(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    /* renamed from: d */
    public final boolean mo61844d() {
        return this.f57169x;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMaxScale() {
        return this.f57148c;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMidScale() {
        return this.f57147b;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMinScale() {
        return this.f57146a;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final float getScale() {
        return m61964t(this.f57156k, 0);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final ImageView.ScaleType getScaleType() {
        return this.f57170y;
    }

    /* renamed from: k */
    public final void m61956k() {
        d dVar = this.f57167v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f57167v = null;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v11, MotionEvent ev2) {
        ViewOnTouchListenerC16009g viewOnTouchListenerC16009g;
        RectF displayRect;
        boolean z11 = false;
        if (!this.f57169x) {
            return false;
        }
        int action = ev2.getAction();
        if (action == 0) {
            viewOnTouchListenerC16009g = this;
            v11.getParent().requestDisallowInterceptTouchEvent(true);
            m61956k();
        } else if ((action == 1 || action == 3) && getScale() < this.f57146a && (displayRect = getDisplayRect()) != null) {
            viewOnTouchListenerC16009g = this;
            v11.post(viewOnTouchListenerC16009g.new c(getScale(), this.f57146a, displayRect.centerX(), displayRect.centerY()));
            z11 = true;
        } else {
            viewOnTouchListenerC16009g = this;
        }
        GestureDetector gestureDetector = viewOnTouchListenerC16009g.f57152g;
        if (gestureDetector != null && gestureDetector.onTouchEvent(ev2)) {
            z11 = true;
        }
        AbstractC16016n abstractC16016n = viewOnTouchListenerC16009g.f57153h;
        if (abstractC16016n == null || !abstractC16016n.mo62013c(ev2)) {
            return z11;
        }
        return true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public final void m61960p() {
        WeakReference<ImageView> weakReference = this.f57150e;
        if (weakReference != null && weakReference.get() != null) {
            this.f57150e.get().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        ViewTreeObserver viewTreeObserver = this.f57151f;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        this.f57151f.removeOnGlobalLayoutListener(this);
        this.f57151f = null;
        this.f57159n = null;
        this.f57160o = null;
        this.f57161p = null;
        this.f57150e = null;
    }

    /* renamed from: q */
    public Matrix m61961q() {
        this.f57155j.set(this.f57154i);
        this.f57155j.postConcat(this.f57156k);
        return this.f57155j;
    }

    /* renamed from: s */
    public final ImageView m61963s() {
        WeakReference<ImageView> weakReference = this.f57150e;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView != null) {
            return imageView;
        }
        m61960p();
        throw new IllegalStateException("ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f57149d = allow;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMaxScale(float maxScale) {
        m61948o(this.f57146a, this.f57147b, maxScale);
        this.f57148c = maxScale;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMidScale(float midScale) {
        m61948o(this.f57146a, midScale, this.f57148c);
        this.f57147b = midScale;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMinScale(float minScale) {
        m61948o(minScale, this.f57147b, this.f57148c);
        this.f57146a = minScale;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setOnLongClickListener(View.OnLongClickListener listener) {
        this.f57162q = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setOnMatrixChangeListener(e listener) {
        this.f57159n = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setOnPhotoTapListener(f listener) {
        this.f57160o = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setOnViewTapListener(g listener) {
        this.f57161p = listener;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setZoomable(boolean zoomable) {
        this.f57169x = zoomable;
        m61967z();
    }

    /* renamed from: t */
    public final float m61964t(Matrix matrix, int whichValue) {
        matrix.getValues(this.f57158m);
        return this.f57158m[whichValue];
    }

    /* renamed from: w */
    public final void m61965w() {
        this.f57156k.reset();
        m61966x(m61961q());
        m61959n();
    }

    public ViewOnTouchListenerC16009g(ImageView imageView) {
        this.f57150e = new WeakReference<>(imageView);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        this.f57151f = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this);
        m61951y(imageView);
        if (!imageView.isInEditMode()) {
            this.f57153h = AbstractC16016n.m62011b(imageView.getContext(), this);
            GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
            this.f57152g = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            setZoomable(true);
        }
    }

    /* renamed from: A */
    public final void m61952A(Drawable d11) {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null && d11 != null) {
            float width = imageViewM61963s.getWidth();
            float height = imageViewM61963s.getHeight();
            int intrinsicWidth = d11.getIntrinsicWidth();
            int intrinsicHeight = d11.getIntrinsicHeight();
            this.f57154i.reset();
            float f11 = intrinsicWidth;
            float f12 = width / f11;
            float f13 = intrinsicHeight;
            float f14 = height / f13;
            ImageView.ScaleType scaleType = this.f57170y;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f57154i.postTranslate((width - f11) / 2.0f, (height - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f12, f14);
                this.f57154i.postScale(fMax, fMax);
                this.f57154i.postTranslate((width - (f11 * fMax)) / 2.0f, (height - (f13 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f12, f14));
                this.f57154i.postScale(fMin, fMin);
                this.f57154i.postTranslate((width - (f11 * fMin)) / 2.0f, (height - (f13 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
                int i11 = b.f57172a[this.f57170y.ordinal()];
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                this.f57154i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f57154i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f57154i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f57154i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m61965w();
        }
    }

    @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.d
    /* renamed from: a */
    public final void mo61953a(float dx2, float dy2) {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null && m61949u(imageViewM61963s)) {
            this.f57156k.postTranslate(dx2, dy2);
            m61957l();
            if (this.f57149d && !this.f57153h.mo62012a()) {
                int i11 = this.f57168w;
                if (i11 == 2 || ((i11 == 0 && dx2 >= 1.0f) || (i11 == 1 && dx2 <= -1.0f))) {
                    imageViewM61963s.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.d
    /* renamed from: b */
    public final void mo61954b(float startX, float startY, float velocityX, float velocityY) {
        ImageView imageViewM61963s = m61963s();
        if (m61949u(imageViewM61963s)) {
            d dVar = new d(imageViewM61963s.getContext());
            this.f57167v = dVar;
            dVar.fling(imageViewM61963s.getWidth(), imageViewM61963s.getHeight(), (int) velocityX, (int) velocityY);
            imageViewM61963s.post(this.f57167v);
        }
    }

    @Override // com.chaoxing.mobile.group.widget.AbstractC16016n.d
    /* renamed from: c */
    public final void mo61955c(float scaleFactor, float focusX, float focusY) {
        if (m61949u(m61963s())) {
            if (getScale() < this.f57148c || scaleFactor < 1.0f) {
                this.f57156k.postScale(scaleFactor, scaleFactor, focusX, focusY);
                m61957l();
            }
        }
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    /* renamed from: e */
    public final void mo61845e(float scale, float focalX, float focalY) {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null) {
            imageViewM61963s.post(new c(getScale(), scale, focalX, focalY));
        }
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final RectF getDisplayRect() {
        m61959n();
        return m61962r(m61961q());
    }

    /* renamed from: l */
    public final void m61957l() {
        m61959n();
        m61966x(m61961q());
    }

    /* renamed from: m */
    public final void m61958m() {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null && !(imageViewM61963s instanceof PhotoView) && imageViewM61963s.getScaleType() != ImageView.ScaleType.MATRIX) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: n */
    public final void m61959n() {
        RectF rectFM61962r;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s == null || (rectFM61962r = m61962r(m61961q())) == null) {
            return;
        }
        float fHeight = rectFM61962r.height();
        float fWidth = rectFM61962r.width();
        float height = imageViewM61963s.getHeight();
        float f17 = 0.0f;
        if (fHeight <= height) {
            int i11 = b.f57172a[this.f57170y.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    height = (height - fHeight) / 2.0f;
                    f12 = rectFM61962r.top;
                } else {
                    height -= fHeight;
                    f12 = rectFM61962r.top;
                }
                f13 = height - f12;
            } else {
                f11 = rectFM61962r.top;
                f13 = -f11;
            }
        } else {
            f11 = rectFM61962r.top;
            if (f11 > 0.0f) {
                f13 = -f11;
            } else {
                f12 = rectFM61962r.bottom;
                if (f12 < height) {
                    f13 = height - f12;
                } else {
                    f13 = 0.0f;
                }
            }
        }
        float width = imageViewM61963s.getWidth();
        if (fWidth <= width) {
            int i12 = b.f57172a[this.f57170y.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f15 = (width - fWidth) / 2.0f;
                    f16 = rectFM61962r.left;
                } else {
                    f15 = width - fWidth;
                    f16 = rectFM61962r.left;
                }
                f14 = f15 - f16;
            } else {
                f14 = -rectFM61962r.left;
            }
            f17 = f14;
            this.f57168w = 2;
        } else {
            float f18 = rectFM61962r.left;
            if (f18 > 0.0f) {
                this.f57168w = 0;
                f17 = -f18;
            } else {
                float f19 = rectFM61962r.right;
                if (f19 < width) {
                    f17 = width - f19;
                    this.f57168w = 1;
                } else {
                    this.f57168w = -1;
                }
            }
        }
        this.f57156k.postTranslate(f17, f13);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: ArrayIndexOutOfBoundsException -> 0x0029, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0029, blocks: (B:2:0x0000, B:4:0x0012, B:7:0x001a, B:9:0x0020, B:10:0x0024), top: B:15:0x0000 }] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDoubleTap(MotionEvent ev2) {
        try {
            float scale = getScale();
            float x11 = ev2.getX();
            float y11 = ev2.getY();
            float f11 = this.f57147b;
            if (scale < f11) {
                mo61845e(f11, x11, y11);
            } else if (scale >= f11) {
                float f12 = this.f57148c;
                if (scale < f12) {
                    mo61845e(f12, x11, y11);
                } else {
                    mo61845e(this.f57146a, x11, y11);
                }
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null && this.f57169x) {
            int top2 = imageViewM61963s.getTop();
            int right = imageViewM61963s.getRight();
            int bottom = imageViewM61963s.getBottom();
            int left = imageViewM61963s.getLeft();
            if (top2 != this.f57163r || bottom != this.f57165t || left != this.f57166u || right != this.f57164s) {
                m61952A(imageViewM61963s.getDrawable());
                this.f57163r = top2;
                this.f57164s = right;
                this.f57165t = bottom;
                this.f57166u = left;
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e11) {
        ImageView imageViewM61963s;
        RectF displayRect;
        try {
            imageViewM61963s = m61963s();
        } catch (Exception e12) {
            e12.printStackTrace();
            imageViewM61963s = null;
        }
        if (imageViewM61963s != null) {
            if (this.f57160o != null && (displayRect = getDisplayRect()) != null) {
                float x11 = e11.getX();
                float y11 = e11.getY();
                if (displayRect.contains(x11, y11)) {
                    this.f57160o.mo56196j(imageViewM61963s, (x11 - displayRect.left) / displayRect.width(), (y11 - displayRect.top) / displayRect.height());
                    return true;
                }
            }
            g gVar = this.f57161p;
            if (gVar != null) {
                gVar.mo56197e(imageViewM61963s, e11.getX(), e11.getY());
                return false;
            }
            return false;
        }
        return false;
    }

    /* renamed from: r */
    public final RectF m61962r(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null && (drawable = imageViewM61963s.getDrawable()) != null) {
            this.f57157l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f57157l);
            return this.f57157l;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (m61950v(scaleType) && scaleType != this.f57170y) {
            this.f57170y = scaleType;
            m61967z();
        }
    }

    /* renamed from: x */
    public final void m61966x(Matrix matrix) {
        RectF rectFM61962r;
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null) {
            m61958m();
            imageViewM61963s.setImageMatrix(matrix);
            if (this.f57159n != null && (rectFM61962r = m61962r(matrix)) != null) {
                this.f57159n.m61968a(rectFM61962r);
            }
        }
    }

    /* renamed from: z */
    public final void m61967z() {
        ImageView imageViewM61963s = m61963s();
        if (imageViewM61963s != null) {
            if (this.f57169x) {
                m61951y(imageViewM61963s);
                m61952A(imageViewM61963s.getDrawable());
            } else {
                m61965w();
            }
        }
    }
}
