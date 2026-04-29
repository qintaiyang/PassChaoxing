package com.chaoxing.mobile.widget;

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
import com.chaoxing.mobile.util.C22768g;
import com.chaoxing.mobile.widget.C23411l;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnTouchListenerC23405f implements InterfaceC23403d, View.OnTouchListener, C23411l.c, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: B */
    public static final String f86526B = "PhotoViewAttacher";

    /* renamed from: C */
    public static final Interpolator f86527C = new AccelerateDecelerateInterpolator();

    /* renamed from: D */
    public static final int f86528D = 200;

    /* renamed from: E */
    public static final int f86529E = -1;

    /* renamed from: F */
    public static final int f86530F = 0;

    /* renamed from: G */
    public static final int f86531G = 1;

    /* renamed from: H */
    public static final int f86532H = 2;

    /* renamed from: I */
    public static final float f86533I = 3.0f;

    /* renamed from: J */
    public static final float f86534J = 1.75f;

    /* renamed from: K */
    public static final float f86535K = 1.0f;

    /* renamed from: f */
    public WeakReference<ImageView> f86542f;

    /* renamed from: g */
    public GestureDetector f86543g;

    /* renamed from: h */
    public C23411l.b f86544h;

    /* renamed from: n */
    public e f86550n;

    /* renamed from: o */
    public f f86551o;

    /* renamed from: p */
    public g f86552p;

    /* renamed from: q */
    public View.OnLongClickListener f86553q;

    /* renamed from: r */
    public int f86554r;

    /* renamed from: s */
    public int f86555s;

    /* renamed from: t */
    public int f86556t;

    /* renamed from: u */
    public int f86557u;

    /* renamed from: v */
    public d f86558v;

    /* renamed from: y */
    public boolean f86561y;

    /* renamed from: a */
    public float f86537a = 1.0f;

    /* renamed from: b */
    public float f86538b = 1.75f;

    /* renamed from: c */
    public float f86539c = 3.0f;

    /* renamed from: d */
    public final float f86540d = 0.5f;

    /* renamed from: e */
    public boolean f86541e = true;

    /* renamed from: i */
    public final Matrix f86545i = new Matrix();

    /* renamed from: j */
    public final Matrix f86546j = new Matrix();

    /* renamed from: k */
    public final Matrix f86547k = new Matrix();

    /* renamed from: l */
    public final RectF f86548l = new RectF();

    /* renamed from: m */
    public final float[] f86549m = new float[9];

    /* renamed from: w */
    public int f86559w = 2;

    /* renamed from: x */
    public boolean f86560x = false;

    /* renamed from: z */
    public ImageView.ScaleType f86562z = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: A */
    public float f86536A = 0.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.f$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            if (ViewOnTouchListenerC23405f.this.f86553q != null) {
                ViewOnTouchListenerC23405f.this.f86553q.onLongClick(ViewOnTouchListenerC23405f.this.m93907v());
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            ImageView imageView;
            if (ViewOnTouchListenerC23405f.this.f86551o != null && ViewOnTouchListenerC23405f.this.f86542f != null && (imageView = (ImageView) ViewOnTouchListenerC23405f.this.f86542f.get()) != null) {
                ViewOnTouchListenerC23405f.this.f86551o.m93912j(imageView, e11.getX(), e11.getY());
            }
            return super.onSingleTapUp(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.f$c */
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
            return ViewOnTouchListenerC23405f.f86527C.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.mStartTime) * 1.0f) / 200.0f));
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM93907v = ViewOnTouchListenerC23405f.this.m93907v();
            if (imageViewM93907v == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            float fInterpolate = interpolate();
            float f11 = this.mZoomStart;
            float scale = (f11 + ((this.mZoomEnd - f11) * fInterpolate)) / ViewOnTouchListenerC23405f.this.getScale();
            ViewOnTouchListenerC23405f.this.f86547k.postScale(scale, scale, this.mFocalX, this.mFocalY);
            ViewOnTouchListenerC23405f.this.m93901o();
            if (fInterpolate < 1.0f) {
                C22768g.m91343d(imageViewM93907v, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.f$d */
    public class d implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final AbstractC23406g mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC23406g.m93914f(context);
        }

        public void fling(int viewWidth, int viewHeight, int velocityX, int velocityY) {
            int i11;
            int iRound;
            int i12;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC23405f.this.getDisplayRect();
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
            C6335d.m22919d().mo22907e("PhotoViewAttacher", "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo93916b(iRound3, iRound4, velocityX, velocityY, i11, iRound, i12, iRound2, 0, 0);
        }

        public void cancelFling() {
            C6335d.m22919d().mo22907e("PhotoViewAttacher", "Cancel Fling");
            this.mScroller.mo93917c(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mScroller.mo93920g()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ImageView imageViewM93907v = ViewOnTouchListenerC23405f.this.m93907v();
            if (imageViewM93907v != null && this.mScroller.mo93915a()) {
                int iMo93918d = this.mScroller.mo93918d();
                int iMo93919e = this.mScroller.mo93919e();
                C6335d.m22919d().mo22907e("PhotoViewAttacher", "fling run(). CurrentX:" + this.mCurrentX + " CurrentY:" + this.mCurrentY + " NewX:" + iMo93918d + " NewY:" + iMo93919e);
                ViewOnTouchListenerC23405f.this.f86547k.postTranslate((float) (this.mCurrentX - iMo93918d), (float) (this.mCurrentY - iMo93919e));
                ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = ViewOnTouchListenerC23405f.this;
                viewOnTouchListenerC23405f.m93893C(viewOnTouchListenerC23405f.m93906u());
                this.mCurrentX = iMo93918d;
                this.mCurrentY = iMo93919e;
                C22768g.m91343d(imageViewM93907v, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.f$e */
    public interface e {
        /* renamed from: a */
        void m93911a(RectF rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.f$f */
    public interface f {
        /* renamed from: j */
        void m93912j(View view, float x11, float y11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.f$g */
    public interface g {
        /* renamed from: e */
        void m93913e(View view, float x11, float y11);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setScale(float scale) {
        mo93801f(scale, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.f$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86564a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f86564a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86564a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86564a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86564a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86564a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: A */
    public static boolean m93882A(final ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f86564a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: D */
    public static void m93883D(ImageView imageView) {
        if (imageView == null || (imageView instanceof InterfaceC23403d)) {
            return;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (scaleType.equals(imageView.getScaleType())) {
            return;
        }
        imageView.setScaleType(scaleType);
    }

    /* renamed from: r */
    public static void m93890r(float minZoom, float midZoom, float maxZoom) {
        if (minZoom >= midZoom) {
            throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
        }
        if (midZoom >= maxZoom) {
            throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
        }
    }

    /* renamed from: z */
    public static boolean m93891z(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: B */
    public final void m93892B() {
        this.f86547k.reset();
        m93893C(m93906u());
        m93903q();
    }

    /* renamed from: E */
    public void m93894E(GestureDetector.OnDoubleTapListener newOnDoubleTapListener) {
        if (newOnDoubleTapListener != null) {
            this.f86543g.setOnDoubleTapListener(newOnDoubleTapListener);
        }
    }

    @Override // com.chaoxing.mobile.widget.C23411l.c
    /* renamed from: a */
    public final void mo93897a(float dx2, float dy2) {
        if (this.f86544h.mo93943a()) {
            return;
        }
        ImageView imageViewM93907v = m93907v();
        this.f86547k.postTranslate(dx2, dy2);
        m93901o();
        ViewParent parent = imageViewM93907v.getParent();
        if (!this.f86541e) {
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        int i11 = this.f86559w;
        if ((i11 == 2 || ((i11 == 0 && dx2 >= 1.0f) || (i11 == 1 && dx2 <= -1.0f))) && parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: d */
    public final boolean mo93799d() {
        return this.f86561y;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: g */
    public boolean mo93802g(Matrix finalMatrix) {
        if (finalMatrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v == null || imageViewM93907v.getDrawable() == null) {
            return false;
        }
        this.f86547k.set(finalMatrix);
        m93893C(m93906u());
        m93903q();
        return true;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public Matrix getDisplayMatrix() {
        return new Matrix(m93906u());
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMaximumScale() {
        return this.f86539c;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMediumScale() {
        return this.f86538b;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMinimumScale() {
        return this.f86537a;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final f getOnPhotoTapListener() {
        return this.f86551o;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final g getOnViewTapListener() {
        return this.f86552p;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m93910y(this.f86547k, 0), 2.0d)) + ((float) Math.pow(m93910y(this.f86547k, 3), 2.0d)));
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final ImageView.ScaleType getScaleType() {
        return this.f86562z;
    }

    /* renamed from: n */
    public final void m93900n() {
        d dVar = this.f86558v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f86558v = null;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v11, MotionEvent ev2) {
        C23411l.b bVar;
        boolean z11 = false;
        if (this.f86561y && m93891z((ImageView) v11)) {
            ViewParent parent = v11.getParent();
            int action = ev2.getAction() & 255;
            if (action == 0) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                } else {
                    C6335d.m22919d().mo22909i("PhotoViewAttacher", "onTouch getParent() returned null");
                }
                m93900n();
            } else if (action == 1 || action == 3 || action == 6) {
                if (getScale() < this.f86537a) {
                    RectF displayRect = getDisplayRect();
                    if (displayRect != null) {
                        v11.post(new c(getScale(), this.f86537a, displayRect.centerX(), displayRect.centerY()));
                        z11 = true;
                    }
                } else if (getScale() > this.f86539c) {
                    C22768g.m91343d(v11, new c(getScale(), this.f86539c, v11.getWidth() / 2, v11.getHeight() / 2));
                }
            }
            if (!z11 && (bVar = this.f86544h) != null && bVar.onTouchEvent(ev2)) {
                z11 = true;
            }
            GestureDetector gestureDetector = this.f86543g;
            if (gestureDetector != null && gestureDetector.onTouchEvent(ev2)) {
                return true;
            }
        }
        return z11;
    }

    /* renamed from: s */
    public final void m93904s() {
        WeakReference<ImageView> weakReference = this.f86542f;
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
            m93900n();
        }
        GestureDetector gestureDetector = this.f86543g;
        if (gestureDetector != null) {
            gestureDetector.setOnDoubleTapListener(null);
        }
        this.f86550n = null;
        this.f86551o = null;
        this.f86552p = null;
        this.f86542f = null;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f86541e = allow;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMaximumScale(float maximumScale) {
        m93890r(this.f86537a, this.f86538b, maximumScale);
        this.f86539c = maximumScale;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMediumScale(float mediumScale) {
        m93890r(this.f86537a, mediumScale, this.f86539c);
        this.f86538b = mediumScale;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMinimumScale(float minimumScale) {
        m93890r(minimumScale, this.f86538b, this.f86539c);
        this.f86537a = minimumScale;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setOnLongClickListener(View.OnLongClickListener listener) {
        this.f86553q = listener;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setOnMatrixChangeListener(e listener) {
        this.f86550n = listener;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setOnPhotoTapListener(f listener) {
        this.f86551o = listener;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setOnViewTapListener(g listener) {
        this.f86552p = listener;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setPhotoViewRotation(float degrees) {
        float f11 = degrees % 360.0f;
        this.f86547k.postRotate(this.f86536A - f11);
        this.f86536A = f11;
        m93901o();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setZoomable(boolean zoomable) {
        this.f86561y = zoomable;
        m93895F();
    }

    /* renamed from: u */
    public Matrix m93906u() {
        this.f86546j.set(this.f86545i);
        this.f86546j.postConcat(this.f86547k);
        return this.f86546j;
    }

    /* renamed from: v */
    public final ImageView m93907v() {
        WeakReference<ImageView> weakReference = this.f86542f;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m93904s();
            C6335d.m22919d().mo22909i("PhotoViewAttacher", "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    /* renamed from: w */
    public final int m93908w(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: x */
    public final int m93909x(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: y */
    public final float m93910y(Matrix matrix, int whichValue) {
        matrix.getValues(this.f86549m);
        return this.f86549m[whichValue];
    }

    public ViewOnTouchListenerC23405f(ImageView imageView) {
        this.f86542f = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m93883D(imageView);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f86544h = C23410k.m93941b().m93942a(imageView.getContext(), this);
        this.f86543g = new GestureDetector(imageView.getContext(), new a());
        setZoomable(true);
    }

    /* renamed from: C */
    public final void m93893C(Matrix matrix) {
        RectF rectFM93905t;
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null) {
            m93902p();
            imageViewM93907v.setImageMatrix(matrix);
            if (this.f86550n != null && (rectFM93905t = m93905t(matrix)) != null) {
                this.f86550n.m93911a(rectFM93905t);
            }
        }
    }

    /* renamed from: F */
    public final void m93895F() {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null) {
            if (this.f86561y) {
                m93883D(imageViewM93907v);
                m93896G(imageViewM93907v.getDrawable());
            } else {
                m93892B();
            }
        }
    }

    /* renamed from: G */
    public final void m93896G(Drawable d11) {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null && d11 != null) {
            float fM93909x = m93909x(imageViewM93907v);
            float fM93908w = m93908w(imageViewM93907v);
            int intrinsicWidth = d11.getIntrinsicWidth();
            int intrinsicHeight = d11.getIntrinsicHeight();
            this.f86545i.reset();
            float f11 = intrinsicWidth;
            float f12 = fM93909x / f11;
            float f13 = intrinsicHeight;
            float f14 = fM93908w / f13;
            ImageView.ScaleType scaleType = this.f86562z;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f86545i.postTranslate((fM93909x - f11) / 2.0f, (fM93908w - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f12, f14);
                this.f86545i.postScale(fMax, fMax);
                this.f86545i.postTranslate((fM93909x - (f11 * fMax)) / 2.0f, (fM93908w - (f13 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f12, f14));
                this.f86545i.postScale(fMin, fMin);
                this.f86545i.postTranslate((fM93909x - (f11 * fMin)) / 2.0f, (fM93908w - (f13 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, fM93909x, fM93908w);
                int i11 = b.f86564a[this.f86562z.ordinal()];
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                this.f86545i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f86545i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f86545i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f86545i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m93892B();
        }
    }

    @Override // com.chaoxing.mobile.widget.C23411l.c
    /* renamed from: b */
    public final void mo93898b(float startX, float startY, float velocityX, float velocityY) {
        ImageView imageViewM93907v = m93907v();
        d dVar = new d(imageViewM93907v.getContext());
        this.f86558v = dVar;
        dVar.fling(m93909x(imageViewM93907v), m93908w(imageViewM93907v), (int) velocityX, (int) velocityY);
        imageViewM93907v.post(this.f86558v);
    }

    @Override // com.chaoxing.mobile.widget.C23411l.c
    /* renamed from: c */
    public final void mo93899c(float scaleFactor, float focusX, float focusY) {
        if (getScale() <= 0.5f && scaleFactor >= 1.0f) {
            return;
        }
        this.f86547k.postScale(scaleFactor, scaleFactor, focusX, focusY);
        m93901o();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: e */
    public void mo93800e(float scale, float focalX, float focalY, boolean animate) {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null && scale >= this.f86537a && scale <= this.f86539c) {
            if (animate) {
                imageViewM93907v.post(new c(getScale(), scale, focalX, focalY));
            } else {
                this.f86547k.setScale(scale, scale, focalX, focalY);
                m93901o();
            }
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: f */
    public void mo93801f(float scale, boolean animate) {
        if (m93907v() != null) {
            mo93800e(scale, r0.getRight() / 2, r0.getBottom() / 2, animate);
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final RectF getDisplayRect() {
        m93903q();
        return m93905t(m93906u());
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public Bitmap getVisibleRectangleBitmap() {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v == null) {
            return null;
        }
        return imageViewM93907v.getDrawingCache();
    }

    /* renamed from: o */
    public final void m93901o() {
        if (m93903q()) {
            m93893C(m93906u());
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null) {
            if (this.f86561y) {
                int top2 = imageViewM93907v.getTop();
                int right = imageViewM93907v.getRight();
                int bottom = imageViewM93907v.getBottom();
                int left = imageViewM93907v.getLeft();
                if (top2 != this.f86554r || bottom != this.f86556t || left != this.f86557u || right != this.f86555s) {
                    m93896G(imageViewM93907v.getDrawable());
                    this.f86554r = top2;
                    this.f86555s = right;
                    this.f86556t = bottom;
                    this.f86557u = left;
                    return;
                }
                return;
            }
            m93896G(imageViewM93907v.getDrawable());
        }
    }

    /* renamed from: p */
    public final void m93902p() {
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null && !(imageViewM93907v instanceof InterfaceC23403d) && !ImageView.ScaleType.MATRIX.equals(imageViewM93907v.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: q */
    public final boolean m93903q() {
        RectF rectFM93905t;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v == null || (rectFM93905t = m93905t(m93906u())) == null) {
            return false;
        }
        float fHeight = rectFM93905t.height();
        float fWidth = rectFM93905t.width();
        float fM93908w = m93908w(imageViewM93907v);
        float f17 = 0.0f;
        if (fHeight <= fM93908w) {
            int i11 = b.f86564a[this.f86562z.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    fM93908w = (fM93908w - fHeight) / 2.0f;
                    f12 = rectFM93905t.top;
                } else {
                    fM93908w -= fHeight;
                    f12 = rectFM93905t.top;
                }
                f13 = fM93908w - f12;
            } else {
                f11 = rectFM93905t.top;
                f13 = -f11;
            }
        } else {
            f11 = rectFM93905t.top;
            if (f11 > 0.0f) {
                f13 = -f11;
            } else {
                f12 = rectFM93905t.bottom;
                if (f12 < fM93908w) {
                    f13 = fM93908w - f12;
                } else {
                    f13 = 0.0f;
                }
            }
        }
        float fM93909x = m93909x(imageViewM93907v);
        if (fWidth <= fM93909x) {
            int i12 = b.f86564a[this.f86562z.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f15 = (fM93909x - fWidth) / 2.0f;
                    f16 = rectFM93905t.left;
                } else {
                    f15 = fM93909x - fWidth;
                    f16 = rectFM93905t.left;
                }
                f14 = f15 - f16;
            } else {
                f14 = -rectFM93905t.left;
            }
            f17 = f14;
            this.f86559w = 2;
        } else {
            float f18 = rectFM93905t.left;
            if (f18 > 0.0f) {
                this.f86559w = 0;
                f17 = -f18;
            } else {
                float f19 = rectFM93905t.right;
                if (f19 < fM93909x) {
                    f17 = fM93909x - f19;
                    this.f86559w = 1;
                } else {
                    this.f86559w = -1;
                }
            }
        }
        this.f86547k.postTranslate(f17, f13);
        return true;
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMaxScale(float maxScale) {
        setMaximumScale(maxScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMidScale(float midScale) {
        setMediumScale(midScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMinScale(float minScale) {
        setMinimumScale(minScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (m93882A(scaleType) && scaleType != this.f86562z) {
            this.f86562z = scaleType;
            m93895F();
        }
    }

    /* renamed from: t */
    public final RectF m93905t(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM93907v = m93907v();
        if (imageViewM93907v != null && (drawable = imageViewM93907v.getDrawable()) != null) {
            this.f86548l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f86548l);
            return this.f86548l;
        }
        return null;
    }
}
