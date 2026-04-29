package com.chaoxing.mobile.widget.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import p1094xp.C41453f;
import p1094xp.InterfaceC41451d;
import p1094xp.InterfaceC41452e;
import p1130yp.AbstractC41753d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.photoview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnTouchListenerC23418d implements InterfaceC23417c, View.OnTouchListener, InterfaceC41452e, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: A */
    public static final Interpolator f86634A = new AccelerateDecelerateInterpolator();

    /* renamed from: B */
    public static final int f86635B = -1;

    /* renamed from: C */
    public static final int f86636C = 0;

    /* renamed from: D */
    public static final int f86637D = 1;

    /* renamed from: E */
    public static final int f86638E = 2;

    /* renamed from: z */
    public static final String f86639z = "PhotoViewAttacher";

    /* renamed from: f */
    public WeakReference<ImageView> f86645f;

    /* renamed from: g */
    public GestureDetector f86646g;

    /* renamed from: h */
    public InterfaceC41451d f86647h;

    /* renamed from: n */
    public e f86653n;

    /* renamed from: o */
    public f f86654o;

    /* renamed from: p */
    public g f86655p;

    /* renamed from: q */
    public View.OnLongClickListener f86656q;

    /* renamed from: r */
    public int f86657r;

    /* renamed from: s */
    public int f86658s;

    /* renamed from: t */
    public int f86659t;

    /* renamed from: u */
    public int f86660u;

    /* renamed from: v */
    public d f86661v;

    /* renamed from: x */
    public boolean f86663x;

    /* renamed from: a */
    public int f86640a = 200;

    /* renamed from: b */
    public float f86641b = 1.0f;

    /* renamed from: c */
    public float f86642c = 1.75f;

    /* renamed from: d */
    public float f86643d = 3.0f;

    /* renamed from: e */
    public boolean f86644e = true;

    /* renamed from: i */
    public final Matrix f86648i = new Matrix();

    /* renamed from: j */
    public final Matrix f86649j = new Matrix();

    /* renamed from: k */
    public final Matrix f86650k = new Matrix();

    /* renamed from: l */
    public final RectF f86651l = new RectF();

    /* renamed from: m */
    public final float[] f86652m = new float[9];

    /* renamed from: w */
    public int f86662w = 2;

    /* renamed from: y */
    public ImageView.ScaleType f86664y = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            if (ViewOnTouchListenerC23418d.this.f86656q != null) {
                ViewOnTouchListenerC23418d.this.f86656q.onLongClick(ViewOnTouchListenerC23418d.this.m93995t());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$c */
    public class c implements Runnable {
        private final float mFocalX;
        private final float mFocalY;
        private final float mZoomEnd;
        private final float mZoomStart;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final long mStartTime = System.currentTimeMillis();

        public c(final float currentZoom, final float targetZoom, final float focalX, final float focalY) {
            this.mFocalX = focalX;
            this.mFocalY = focalY;
            this.mZoomStart = currentZoom;
            this.mZoomEnd = targetZoom;
        }

        private float interpolate() {
            return ViewOnTouchListenerC23418d.f86634A.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.mStartTime) * 1.0f) / ViewOnTouchListenerC23418d.this.f86640a));
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM93995t = ViewOnTouchListenerC23418d.this.m93995t();
            if (imageViewM93995t == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            float fInterpolate = interpolate();
            float f11 = this.mZoomStart;
            float scale = (f11 + ((this.mZoomEnd - f11) * fInterpolate)) / ViewOnTouchListenerC23418d.this.getScale();
            ViewOnTouchListenerC23418d.this.f86650k.postScale(scale, scale, this.mFocalX, this.mFocalY);
            ViewOnTouchListenerC23418d.this.m93989m();
            if (fInterpolate < 1.0f) {
                C23415a.m93971d(imageViewM93995t, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$d */
    public class d implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final AbstractC41753d mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC41753d.m168849f(context);
        }

        public void fling(int viewWidth, int viewHeight, int velocityX, int velocityY) {
            int i11;
            int iRound;
            int i12;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC23418d.this.getDisplayRect();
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
            C6335d.m22919d().mo22905d("PhotoViewAttacher", "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo168844b(iRound3, iRound4, velocityX, velocityY, i11, iRound, i12, iRound2, 0, 0);
        }

        public void cancelFling() {
            C6335d.m22919d().mo22905d("PhotoViewAttacher", "Cancel Fling");
            this.mScroller.mo168845c(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mScroller.mo168848g()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ImageView imageViewM93995t = ViewOnTouchListenerC23418d.this.m93995t();
            if (imageViewM93995t != null && this.mScroller.mo168843a()) {
                int iMo168846d = this.mScroller.mo168846d();
                int iMo168847e = this.mScroller.mo168847e();
                C6335d.m22919d().mo22905d("PhotoViewAttacher", "fling run(). CurrentX:" + this.mCurrentX + " CurrentY:" + this.mCurrentY + " NewX:" + iMo168846d + " NewY:" + iMo168847e);
                ViewOnTouchListenerC23418d.this.f86650k.postTranslate((float) (this.mCurrentX - iMo168846d), (float) (this.mCurrentY - iMo168847e));
                ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = ViewOnTouchListenerC23418d.this;
                viewOnTouchListenerC23418d.m93982A(viewOnTouchListenerC23418d.m93994s());
                this.mCurrentX = iMo168846d;
                this.mCurrentY = iMo168847e;
                C23415a.m93971d(imageViewM93995t, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$e */
    public interface e {
        /* renamed from: a */
        void m94000a(RectF rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$f */
    public interface f {
        /* renamed from: j */
        void m94001j(View view, float x11, float y11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$g */
    public interface g {
        /* renamed from: e */
        void m94002e(View view, float x11, float y11);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setScale(float scale) {
        mo93966f(scale, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.photoview.d$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86666a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f86666a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86666a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86666a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86666a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86666a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: B */
    public static void m93974B(ImageView imageView) {
        if (imageView == null || (imageView instanceof InterfaceC23417c)) {
            return;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (scaleType.equals(imageView.getScaleType())) {
            return;
        }
        imageView.setScaleType(scaleType);
    }

    /* renamed from: p */
    public static void m93979p(float minZoom, float midZoom, float maxZoom) {
        if (minZoom >= midZoom) {
            throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
        }
        if (midZoom >= maxZoom) {
            throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
        }
    }

    /* renamed from: x */
    public static boolean m93980x(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: y */
    public static boolean m93981y(final ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f86666a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    @Override // p1094xp.InterfaceC41452e
    /* renamed from: a */
    public void mo93985a(float dx2, float dy2) {
        if (this.f86647h.mo167788a()) {
            return;
        }
        C6335d.m22919d().mo22905d("PhotoViewAttacher", String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(dx2), Float.valueOf(dy2)));
        ImageView imageViewM93995t = m93995t();
        this.f86650k.postTranslate(dx2, dy2);
        m93989m();
        ViewParent parent = imageViewM93995t.getParent();
        if (!this.f86644e || this.f86647h.mo167788a()) {
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        int i11 = this.f86662w;
        if ((i11 == 2 || ((i11 == 0 && dx2 >= 1.0f) || (i11 == 1 && dx2 <= -1.0f))) && parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: d */
    public boolean mo93964d() {
        return this.f86663x;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: g */
    public boolean mo93967g(Matrix finalMatrix) {
        if (finalMatrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t == null || imageViewM93995t.getDrawable() == null) {
            return false;
        }
        this.f86650k.set(finalMatrix);
        m93982A(m93994s());
        m93991o();
        return true;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public Matrix getDisplayMatrix() {
        return new Matrix(m93994s());
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMaximumScale() {
        return this.f86643d;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMediumScale() {
        return this.f86642c;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMinimumScale() {
        return this.f86641b;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public f getOnPhotoTapListener() {
        return this.f86654o;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public g getOnViewTapListener() {
        return this.f86655p;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m93998w(this.f86650k, 0), 2.0d)) + ((float) Math.pow(m93998w(this.f86650k, 3), 2.0d)));
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public ImageView.ScaleType getScaleType() {
        return this.f86664y;
    }

    /* renamed from: l */
    public final void m93988l() {
        d dVar = this.f86661v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f86661v = null;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent ev2) {
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d;
        RectF displayRect;
        boolean z11 = false;
        if (!this.f86663x || !m93980x((ImageView) v11)) {
            return false;
        }
        ViewParent parent = v11.getParent();
        int action = ev2.getAction();
        if (action == 0) {
            viewOnTouchListenerC23418d = this;
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            } else {
                C6335d.m22919d().mo22909i("PhotoViewAttacher", "onTouch getParent() returned null");
            }
            m93988l();
        } else if ((action == 1 || action == 3) && getScale() < this.f86641b && (displayRect = getDisplayRect()) != null) {
            viewOnTouchListenerC23418d = this;
            v11.post(viewOnTouchListenerC23418d.new c(getScale(), this.f86641b, displayRect.centerX(), displayRect.centerY()));
            z11 = true;
        } else {
            viewOnTouchListenerC23418d = this;
        }
        InterfaceC41451d interfaceC41451d = viewOnTouchListenerC23418d.f86647h;
        if (interfaceC41451d != null && interfaceC41451d.onTouchEvent(ev2)) {
            z11 = true;
        }
        GestureDetector gestureDetector = viewOnTouchListenerC23418d.f86646g;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(ev2)) {
            return z11;
        }
        return true;
    }

    /* renamed from: q */
    public void m93992q() {
        WeakReference<ImageView> weakReference = this.f86645f;
        if (weakReference == null) {
            return;
        }
        ImageView imageView = weakReference.get();
        if (imageView != null) {
            ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this);
            }
            imageView.setOnTouchListener(null);
            m93988l();
        }
        GestureDetector gestureDetector = this.f86646g;
        if (gestureDetector != null) {
            gestureDetector.setOnDoubleTapListener(null);
        }
        this.f86653n = null;
        this.f86654o = null;
        this.f86655p = null;
        this.f86645f = null;
    }

    /* renamed from: s */
    public Matrix m93994s() {
        this.f86649j.set(this.f86648i);
        this.f86649j.postConcat(this.f86650k);
        return this.f86649j;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f86644e = allow;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMaximumScale(float maximumScale) {
        m93979p(this.f86641b, this.f86642c, maximumScale);
        this.f86643d = maximumScale;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMediumScale(float mediumScale) {
        m93979p(this.f86641b, mediumScale, this.f86643d);
        this.f86642c = mediumScale;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMinimumScale(float minimumScale) {
        m93979p(minimumScale, this.f86642c, this.f86643d);
        this.f86641b = minimumScale;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener newOnDoubleTapListener) {
        if (newOnDoubleTapListener != null) {
            this.f86646g.setOnDoubleTapListener(newOnDoubleTapListener);
        } else {
            this.f86646g.setOnDoubleTapListener(new GestureDetectorOnDoubleTapListenerC23416b(this));
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnLongClickListener(View.OnLongClickListener listener) {
        this.f86656q = listener;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnMatrixChangeListener(e listener) {
        this.f86653n = listener;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnPhotoTapListener(f listener) {
        this.f86654o = listener;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnViewTapListener(g listener) {
        this.f86655p = listener;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setPhotoViewRotation(float degrees) {
        this.f86650k.setRotate(degrees % 360.0f);
        m93989m();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setRotationBy(float degrees) {
        this.f86650k.postRotate(degrees % 360.0f);
        m93989m();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setRotationTo(float degrees) {
        this.f86650k.setRotate(degrees % 360.0f);
        m93989m();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setZoomTransitionDuration(int milliseconds) {
        if (milliseconds < 0) {
            milliseconds = 200;
        }
        this.f86640a = milliseconds;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setZoomable(boolean zoomable) {
        this.f86663x = zoomable;
        m93983C();
    }

    /* renamed from: t */
    public ImageView m93995t() {
        WeakReference<ImageView> weakReference = this.f86645f;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m93992q();
            C6335d.m22919d().mo22909i("PhotoViewAttacher", "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    /* renamed from: u */
    public final int m93996u(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: v */
    public final int m93997v(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: w */
    public final float m93998w(Matrix matrix, int whichValue) {
        matrix.getValues(this.f86652m);
        return this.f86652m[whichValue];
    }

    /* renamed from: z */
    public final void m93999z() {
        this.f86650k.reset();
        m93982A(m93994s());
        m93991o();
    }

    public ViewOnTouchListenerC23418d(ImageView imageView) {
        this.f86645f = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m93974B(imageView);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f86647h = C41453f.m167792a(imageView.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
        this.f86646g = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetectorOnDoubleTapListenerC23416b(this));
        setZoomable(true);
    }

    /* renamed from: A */
    public final void m93982A(Matrix matrix) {
        RectF rectFM93993r;
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null) {
            m93990n();
            imageViewM93995t.setImageMatrix(matrix);
            if (this.f86653n != null && (rectFM93993r = m93993r(matrix)) != null) {
                this.f86653n.m94000a(rectFM93993r);
            }
        }
    }

    /* renamed from: C */
    public void m93983C() {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null) {
            if (this.f86663x) {
                m93974B(imageViewM93995t);
                m93984D(imageViewM93995t.getDrawable());
            } else {
                m93999z();
            }
        }
    }

    /* renamed from: D */
    public final void m93984D(Drawable d11) {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null && d11 != null) {
            float fM93997v = m93997v(imageViewM93995t);
            float fM93996u = m93996u(imageViewM93995t);
            int intrinsicWidth = d11.getIntrinsicWidth();
            int intrinsicHeight = d11.getIntrinsicHeight();
            this.f86648i.reset();
            float f11 = intrinsicWidth;
            float f12 = fM93997v / f11;
            float f13 = intrinsicHeight;
            float f14 = fM93996u / f13;
            ImageView.ScaleType scaleType = this.f86664y;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f86648i.postTranslate((fM93997v - f11) / 2.0f, (fM93996u - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f12, f14);
                this.f86648i.postScale(fMax, fMax);
                this.f86648i.postTranslate((fM93997v - (f11 * fMax)) / 2.0f, (fM93996u - (f13 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f12, f14));
                this.f86648i.postScale(fMin, fMin);
                this.f86648i.postTranslate((fM93997v - (f11 * fMin)) / 2.0f, (fM93996u - (f13 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, fM93997v, fM93996u);
                int i11 = b.f86666a[this.f86664y.ordinal()];
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                this.f86648i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f86648i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f86648i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f86648i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m93999z();
        }
    }

    @Override // p1094xp.InterfaceC41452e
    /* renamed from: b */
    public void mo93986b(float startX, float startY, float velocityX, float velocityY) {
        C6335d.m22919d().mo22905d("PhotoViewAttacher", "onFling. sX: " + startX + " sY: " + startY + " Vx: " + velocityX + " Vy: " + velocityY);
        ImageView imageViewM93995t = m93995t();
        d dVar = new d(imageViewM93995t.getContext());
        this.f86661v = dVar;
        dVar.fling(m93997v(imageViewM93995t), m93996u(imageViewM93995t), (int) velocityX, (int) velocityY);
        imageViewM93995t.post(this.f86661v);
    }

    @Override // p1094xp.InterfaceC41452e
    /* renamed from: c */
    public void mo93987c(float scaleFactor, float focusX, float focusY) {
        C6335d.m22919d().mo22905d("PhotoViewAttacher", String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(scaleFactor), Float.valueOf(focusX), Float.valueOf(focusY)));
        if (getScale() >= this.f86643d && scaleFactor >= 1.0f) {
            return;
        }
        this.f86650k.postScale(scaleFactor, scaleFactor, focusX, focusY);
        m93989m();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: e */
    public void mo93965e(float scale, float focalX, float focalY, boolean animate) {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null) {
            if (scale >= this.f86641b && scale <= this.f86643d) {
                if (animate) {
                    imageViewM93995t.post(new c(getScale(), scale, focalX, focalY));
                    return;
                } else {
                    this.f86650k.setScale(scale, scale, focalX, focalY);
                    m93989m();
                    return;
                }
            }
            C6335d.m22919d().mo22909i("PhotoViewAttacher", "Scale must be within the range of minScale and maxScale");
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: f */
    public void mo93966f(float scale, boolean animate) {
        if (m93995t() != null) {
            mo93965e(scale, r0.getRight() / 2, r0.getBottom() / 2, animate);
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public RectF getDisplayRect() {
        m93991o();
        return m93993r(m93994s());
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public Bitmap getVisibleRectangleBitmap() {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t == null) {
            return null;
        }
        return imageViewM93995t.getDrawingCache();
    }

    /* renamed from: m */
    public final void m93989m() {
        if (m93991o()) {
            m93982A(m93994s());
        }
    }

    /* renamed from: n */
    public final void m93990n() {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null && !(imageViewM93995t instanceof InterfaceC23417c) && !ImageView.ScaleType.MATRIX.equals(imageViewM93995t.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: o */
    public final boolean m93991o() {
        RectF rectFM93993r;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t == null || (rectFM93993r = m93993r(m93994s())) == null) {
            return false;
        }
        float fHeight = rectFM93993r.height();
        float fWidth = rectFM93993r.width();
        float fM93996u = m93996u(imageViewM93995t);
        float f17 = 0.0f;
        if (fHeight <= fM93996u) {
            int i11 = b.f86666a[this.f86664y.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    fM93996u = (fM93996u - fHeight) / 2.0f;
                    f12 = rectFM93993r.top;
                } else {
                    fM93996u -= fHeight;
                    f12 = rectFM93993r.top;
                }
                f13 = fM93996u - f12;
            } else {
                f11 = rectFM93993r.top;
                f13 = -f11;
            }
        } else {
            f11 = rectFM93993r.top;
            if (f11 > 0.0f) {
                f13 = -f11;
            } else {
                f12 = rectFM93993r.bottom;
                if (f12 < fM93996u) {
                    f13 = fM93996u - f12;
                } else {
                    f13 = 0.0f;
                }
            }
        }
        float fM93997v = m93997v(imageViewM93995t);
        if (fWidth <= fM93997v) {
            int i12 = b.f86666a[this.f86664y.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f15 = (fM93997v - fWidth) / 2.0f;
                    f16 = rectFM93993r.left;
                } else {
                    f15 = fM93997v - fWidth;
                    f16 = rectFM93993r.left;
                }
                f14 = f15 - f16;
            } else {
                f14 = -rectFM93993r.left;
            }
            f17 = f14;
            this.f86662w = 2;
        } else {
            float f18 = rectFM93993r.left;
            if (f18 > 0.0f) {
                this.f86662w = 0;
                f17 = -f18;
            } else {
                float f19 = rectFM93993r.right;
                if (f19 < fM93997v) {
                    f17 = fM93997v - f19;
                    this.f86662w = 1;
                } else {
                    this.f86662w = -1;
                }
            }
        }
        this.f86650k.postTranslate(f17, f13);
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null) {
            if (this.f86663x) {
                int top2 = imageViewM93995t.getTop();
                int right = imageViewM93995t.getRight();
                int bottom = imageViewM93995t.getBottom();
                int left = imageViewM93995t.getLeft();
                if (top2 != this.f86657r || bottom != this.f86659t || left != this.f86660u || right != this.f86658s) {
                    m93984D(imageViewM93995t.getDrawable());
                    this.f86657r = top2;
                    this.f86658s = right;
                    this.f86659t = bottom;
                    this.f86660u = left;
                    return;
                }
                return;
            }
            m93984D(imageViewM93995t.getDrawable());
        }
    }

    /* renamed from: r */
    public final RectF m93993r(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM93995t = m93995t();
        if (imageViewM93995t != null && (drawable = imageViewM93995t.getDrawable()) != null) {
            this.f86651l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f86651l);
            return this.f86651l;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMaxScale(float maxScale) {
        setMaximumScale(maxScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMidScale(float midScale) {
        setMediumScale(midScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMinScale(float minScale) {
        setMinimumScale(minScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (m93981y(scaleType) && scaleType != this.f86664y) {
            this.f86664y = scaleType;
            m93983C();
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public InterfaceC23417c getIPhotoViewImplementation() {
        return this;
    }
}
