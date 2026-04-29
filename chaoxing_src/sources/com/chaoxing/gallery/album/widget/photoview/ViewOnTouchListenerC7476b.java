package com.chaoxing.gallery.album.widget.photoview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.gallery.album.widget.photoview.AbstractC7478d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.gallery.album.widget.photoview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnTouchListenerC7476b implements InterfaceC7475a, View.OnTouchListener, AbstractC7478d.d, GestureDetector.OnDoubleTapListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: A */
    public static final boolean f23733A = Log.isLoggable("PhotoViewAttacher", 3);

    /* renamed from: B */
    public static final int f23734B = -1;

    /* renamed from: C */
    public static final int f23735C = 0;

    /* renamed from: D */
    public static final int f23736D = 1;

    /* renamed from: E */
    public static final int f23737E = 2;

    /* renamed from: F */
    public static final float f23738F = 3.0f;

    /* renamed from: G */
    public static final float f23739G = 1.75f;

    /* renamed from: H */
    public static final float f23740H = 1.0f;

    /* renamed from: z */
    public static final String f23741z = "PhotoViewAttacher";

    /* renamed from: e */
    public WeakReference<ImageView> f23746e;

    /* renamed from: f */
    public ViewTreeObserver f23747f;

    /* renamed from: g */
    public GestureDetector f23748g;

    /* renamed from: h */
    public AbstractC7478d f23749h;

    /* renamed from: n */
    public e f23755n;

    /* renamed from: o */
    public f f23756o;

    /* renamed from: p */
    public g f23757p;

    /* renamed from: q */
    public View.OnLongClickListener f23758q;

    /* renamed from: r */
    public int f23759r;

    /* renamed from: s */
    public int f23760s;

    /* renamed from: t */
    public int f23761t;

    /* renamed from: u */
    public int f23762u;

    /* renamed from: v */
    public d f23763v;

    /* renamed from: x */
    public boolean f23765x;

    /* renamed from: a */
    public float f23742a = 1.0f;

    /* renamed from: b */
    public float f23743b = 1.75f;

    /* renamed from: c */
    public float f23744c = 3.0f;

    /* renamed from: d */
    public boolean f23745d = true;

    /* renamed from: i */
    public final Matrix f23750i = new Matrix();

    /* renamed from: j */
    public final Matrix f23751j = new Matrix();

    /* renamed from: k */
    public final Matrix f23752k = new Matrix();

    /* renamed from: l */
    public final RectF f23753l = new RectF();

    /* renamed from: m */
    public final float[] f23754m = new float[9];

    /* renamed from: w */
    public int f23764w = 2;

    /* renamed from: y */
    public ImageView.ScaleType f23766y = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC7476b.this.f23758q != null) {
                ViewOnTouchListenerC7476b.this.f23758q.onLongClick((View) ViewOnTouchListenerC7476b.this.f23746e.get());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$c */
    public class c implements Runnable {
        static final float ANIMATION_SCALE_PER_ITERATION_IN = 1.07f;
        static final float ANIMATION_SCALE_PER_ITERATION_OUT = 0.93f;
        private final float mDeltaScale;
        private final float mFocalX;
        private final float mFocalY;
        private final float mTargetZoom;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(float f11, float f12, float f13, float f14) {
            this.mTargetZoom = f12;
            this.mFocalX = f13;
            this.mFocalY = f14;
            if (f11 < f12) {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_IN;
            } else {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_OUT;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM27814s = ViewOnTouchListenerC7476b.this.m27814s();
            if (imageViewM27814s != null) {
                Matrix matrix = ViewOnTouchListenerC7476b.this.f23752k;
                float f11 = this.mDeltaScale;
                matrix.postScale(f11, f11, this.mFocalX, this.mFocalY);
                ViewOnTouchListenerC7476b.this.m27808l();
                float scale = ViewOnTouchListenerC7476b.this.getScale();
                float f12 = this.mDeltaScale;
                if ((f12 > 1.0f && scale < this.mTargetZoom) || (f12 < 1.0f && this.mTargetZoom < scale)) {
                    imageViewM27814s.postOnAnimation(this);
                } else {
                    float f13 = this.mTargetZoom / scale;
                    ViewOnTouchListenerC7476b.this.f23752k.postScale(f13, f13, this.mFocalX, this.mFocalY);
                    ViewOnTouchListenerC7476b.this.m27808l();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$d */
    public class d implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final AbstractC7477c mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC7477c.m27820f(context);
        }

        public void cancelFling() {
            if (ViewOnTouchListenerC7476b.f23733A) {
                C6335d.m22919d().mo22905d("PhotoViewAttacher", "Cancel Fling");
            }
            this.mScroller.mo27823c(true);
        }

        public void fling(int i11, int i12, int i13, int i14) {
            int i15;
            int iRound;
            int i16;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC7476b.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f11 = i11;
            if (f11 < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f11);
                i15 = 0;
            } else {
                i15 = iRound3;
                iRound = i15;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f12 = i12;
            if (f12 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f12);
                i16 = 0;
            } else {
                i16 = iRound4;
                iRound2 = i16;
            }
            this.mCurrentX = iRound3;
            this.mCurrentY = iRound4;
            if (ViewOnTouchListenerC7476b.f23733A) {
                Log.d("PhotoViewAttacher", "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            }
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo27822b(iRound3, iRound4, i13, i14, i15, iRound, i16, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM27814s = ViewOnTouchListenerC7476b.this.m27814s();
            if (imageViewM27814s != null && this.mScroller.mo27821a()) {
                int iMo27824d = this.mScroller.mo27824d();
                int iMo27825e = this.mScroller.mo27825e();
                if (ViewOnTouchListenerC7476b.f23733A) {
                    C6335d.m22919d().mo22905d("PhotoViewAttacher", "fling run(). CurrentX:" + this.mCurrentX + " CurrentY:" + this.mCurrentY + " NewX:" + iMo27824d + " NewY:" + iMo27825e);
                }
                ViewOnTouchListenerC7476b.this.f23752k.postTranslate(this.mCurrentX - iMo27824d, this.mCurrentY - iMo27825e);
                ViewOnTouchListenerC7476b viewOnTouchListenerC7476b = ViewOnTouchListenerC7476b.this;
                viewOnTouchListenerC7476b.m27817x(viewOnTouchListenerC7476b.m27812q());
                this.mCurrentX = iMo27824d;
                this.mCurrentY = iMo27825e;
                imageViewM27814s.postOnAnimation(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$e */
    public interface e {
        /* renamed from: a */
        void m27819a(RectF rectF);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$f */
    public interface f {
        /* renamed from: j */
        void mo27691j(View view, float f11, float f12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$g */
    public interface g {
        /* renamed from: e */
        void mo27690e(View view, float f11, float f12);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.b$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23768a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f23768a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23768a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23768a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23768a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23768a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: o */
    public static void m27799o(float f11, float f12, float f13) {
        if (f11 >= f12) {
            throw new IllegalArgumentException("MinZoom should be less than MidZoom");
        }
        if (f12 >= f13) {
            throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
        }
    }

    /* renamed from: u */
    public static boolean m27800u(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: v */
    public static boolean m27801v(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f23768a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: y */
    public static void m27802y(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.d
    /* renamed from: a */
    public final void mo27804a(float f11, float f12) {
        if (f23733A) {
            C6335d.m22919d().mo22905d("PhotoViewAttacher", String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f11), Float.valueOf(f12)));
        }
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s == null || !m27800u(imageViewM27814s)) {
            return;
        }
        this.f23752k.postTranslate(f11, f12);
        m27808l();
        if (!this.f23745d || this.f23749h.mo27827a()) {
            return;
        }
        int i11 = this.f23764w;
        if (i11 == 2 || ((i11 == 0 && f11 >= 1.0f) || (i11 == 1 && f11 <= -1.0f))) {
            imageViewM27814s.getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.d
    /* renamed from: b */
    public final void mo27805b(float f11, float f12, float f13, float f14) {
        if (f23733A) {
            C6335d.m22919d().mo22905d("PhotoViewAttacher", "onFling. sX: " + f11 + " sY: " + f12 + " Vx: " + f13 + " Vy: " + f14);
        }
        ImageView imageViewM27814s = m27814s();
        if (m27800u(imageViewM27814s)) {
            d dVar = new d(imageViewM27814s.getContext());
            this.f23763v = dVar;
            dVar.fling(imageViewM27814s.getWidth(), imageViewM27814s.getHeight(), (int) f13, (int) f14);
            imageViewM27814s.post(this.f23763v);
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7478d.d
    /* renamed from: c */
    public final void mo27806c(float f11, float f12, float f13) {
        if (f23733A) {
            C6335d.m22919d().mo22905d("PhotoViewAttacher", String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13)));
        }
        if (m27800u(m27814s())) {
            if (getScale() < this.f23744c || f11 < 1.0f) {
                this.f23752k.postScale(f11, f11, f12, f13);
                m27808l();
            }
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    /* renamed from: d */
    public final boolean mo27792d() {
        return this.f23765x;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMaxScale() {
        return this.f23744c;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMidScale() {
        return this.f23743b;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMinScale() {
        return this.f23742a;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final float getScale() {
        return m27815t(this.f23752k, 0);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final ImageView.ScaleType getScaleType() {
        return this.f23766y;
    }

    /* renamed from: k */
    public final void m27807k() {
        d dVar = this.f23763v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f23763v = null;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewOnTouchListenerC7476b viewOnTouchListenerC7476b;
        RectF displayRect;
        boolean z11 = false;
        if (!this.f23765x) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            viewOnTouchListenerC7476b = this;
            view.getParent().requestDisallowInterceptTouchEvent(true);
            m27807k();
        } else if ((action == 1 || action == 3) && getScale() < this.f23742a && (displayRect = getDisplayRect()) != null) {
            viewOnTouchListenerC7476b = this;
            view.post(viewOnTouchListenerC7476b.new c(getScale(), this.f23742a, displayRect.centerX(), displayRect.centerY()));
            z11 = true;
        } else {
            viewOnTouchListenerC7476b = this;
        }
        GestureDetector gestureDetector = viewOnTouchListenerC7476b.f23748g;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            z11 = true;
        }
        AbstractC7478d abstractC7478d = viewOnTouchListenerC7476b.f23749h;
        if (abstractC7478d == null || !abstractC7478d.mo27828c(motionEvent)) {
            return z11;
        }
        return true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public final void m27811p() {
        WeakReference<ImageView> weakReference = this.f23746e;
        if (weakReference != null && weakReference.get() != null) {
            this.f23746e.get().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        ViewTreeObserver viewTreeObserver = this.f23747f;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        this.f23747f.removeOnGlobalLayoutListener(this);
        this.f23747f = null;
        this.f23755n = null;
        this.f23756o = null;
        this.f23757p = null;
        this.f23746e = null;
    }

    /* renamed from: q */
    public Matrix m27812q() {
        this.f23751j.set(this.f23750i);
        this.f23751j.postConcat(this.f23752k);
        return this.f23751j;
    }

    /* renamed from: s */
    public final ImageView m27814s() {
        WeakReference<ImageView> weakReference = this.f23746e;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView != null) {
            return imageView;
        }
        m27811p();
        throw new IllegalStateException("ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setAllowParentInterceptOnEdge(boolean z11) {
        this.f23745d = z11;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMaxScale(float f11) {
        m27799o(this.f23742a, this.f23743b, f11);
        this.f23744c = f11;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMidScale(float f11) {
        m27799o(this.f23742a, f11, this.f23744c);
        this.f23743b = f11;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMinScale(float f11) {
        m27799o(f11, this.f23743b, this.f23744c);
        this.f23742a = f11;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f23758q = onLongClickListener;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setOnMatrixChangeListener(e eVar) {
        this.f23755n = eVar;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setOnPhotoTapListener(f fVar) {
        this.f23756o = fVar;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setOnViewTapListener(g gVar) {
        this.f23757p = gVar;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setZoomable(boolean z11) {
        this.f23765x = z11;
        m27818z();
    }

    /* renamed from: t */
    public final float m27815t(Matrix matrix, int i11) {
        matrix.getValues(this.f23754m);
        return this.f23754m[i11];
    }

    /* renamed from: w */
    public final void m27816w() {
        this.f23752k.reset();
        m27817x(m27812q());
        m27810n();
    }

    public ViewOnTouchListenerC7476b(ImageView imageView) {
        this.f23746e = new WeakReference<>(imageView);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        this.f23747f = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this);
        m27802y(imageView);
        if (!imageView.isInEditMode()) {
            this.f23749h = AbstractC7478d.m27826b(imageView.getContext(), this);
            GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
            this.f23748g = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            setZoomable(true);
        }
    }

    /* renamed from: A */
    public final void m27803A(Drawable drawable) {
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null && drawable != null) {
            float width = imageViewM27814s.getWidth();
            float height = imageViewM27814s.getHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f23750i.reset();
            float f11 = intrinsicWidth;
            float f12 = width / f11;
            float f13 = intrinsicHeight;
            float f14 = height / f13;
            ImageView.ScaleType scaleType = this.f23766y;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f23750i.postTranslate((width - f11) / 2.0f, (height - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f12, f14);
                this.f23750i.postScale(fMax, fMax);
                this.f23750i.postTranslate((width - (f11 * fMax)) / 2.0f, (height - (f13 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f12, f14));
                this.f23750i.postScale(fMin, fMin);
                this.f23750i.postTranslate((width - (f11 * fMin)) / 2.0f, (height - (f13 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
                int i11 = b.f23768a[this.f23766y.ordinal()];
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                this.f23750i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f23750i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f23750i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f23750i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m27816w();
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    /* renamed from: e */
    public final void mo27793e(float f11, float f12, float f13) {
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null) {
            imageViewM27814s.post(new c(getScale(), f11, f12, f13));
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final RectF getDisplayRect() {
        m27810n();
        return m27813r(m27812q());
    }

    /* renamed from: l */
    public final void m27808l() {
        m27810n();
        m27817x(m27812q());
    }

    /* renamed from: m */
    public final void m27809m() {
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null && !(imageViewM27814s instanceof PhotoView) && imageViewM27814s.getScaleType() != ImageView.ScaleType.MATRIX) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: n */
    public final void m27810n() {
        RectF rectFM27813r;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s == null || (rectFM27813r = m27813r(m27812q())) == null) {
            return;
        }
        float fHeight = rectFM27813r.height();
        float fWidth = rectFM27813r.width();
        float height = imageViewM27814s.getHeight();
        float f17 = 0.0f;
        if (fHeight <= height) {
            int i11 = b.f23768a[this.f23766y.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    height = (height - fHeight) / 2.0f;
                    f12 = rectFM27813r.top;
                } else {
                    height -= fHeight;
                    f12 = rectFM27813r.top;
                }
                f13 = height - f12;
            } else {
                f11 = rectFM27813r.top;
                f13 = -f11;
            }
        } else {
            f11 = rectFM27813r.top;
            if (f11 > 0.0f) {
                f13 = -f11;
            } else {
                f12 = rectFM27813r.bottom;
                if (f12 < height) {
                    f13 = height - f12;
                } else {
                    f13 = 0.0f;
                }
            }
        }
        float width = imageViewM27814s.getWidth();
        if (fWidth <= width) {
            int i12 = b.f23768a[this.f23766y.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f15 = (width - fWidth) / 2.0f;
                    f16 = rectFM27813r.left;
                } else {
                    f15 = width - fWidth;
                    f16 = rectFM27813r.left;
                }
                f14 = f15 - f16;
            } else {
                f14 = -rectFM27813r.left;
            }
            f17 = f14;
            this.f23764w = 2;
        } else {
            float f18 = rectFM27813r.left;
            if (f18 > 0.0f) {
                this.f23764w = 0;
                f17 = -f18;
            } else {
                float f19 = rectFM27813r.right;
                if (f19 < width) {
                    f17 = width - f19;
                    this.f23764w = 1;
                } else {
                    this.f23764w = -1;
                }
            }
        }
        this.f23752k.postTranslate(f17, f13);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: ArrayIndexOutOfBoundsException -> 0x0029, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0029, blocks: (B:2:0x0000, B:4:0x0012, B:7:0x001a, B:9:0x0020, B:10:0x0024), top: B:15:0x0000 }] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            float scale = getScale();
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float f11 = this.f23743b;
            if (scale < f11) {
                mo27793e(f11, x11, y11);
            } else if (scale >= f11) {
                float f12 = this.f23744c;
                if (scale < f12) {
                    mo27793e(f12, x11, y11);
                } else {
                    mo27793e(this.f23742a, x11, y11);
                }
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null && this.f23765x) {
            int top2 = imageViewM27814s.getTop();
            int right = imageViewM27814s.getRight();
            int bottom = imageViewM27814s.getBottom();
            int left = imageViewM27814s.getLeft();
            if (top2 != this.f23759r || bottom != this.f23761t || left != this.f23762u || right != this.f23760s) {
                m27803A(imageViewM27814s.getDrawable());
                this.f23759r = top2;
                this.f23760s = right;
                this.f23761t = bottom;
                this.f23762u = left;
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ImageView imageViewM27814s;
        RectF displayRect;
        try {
            imageViewM27814s = m27814s();
        } catch (Exception e11) {
            e11.printStackTrace();
            imageViewM27814s = null;
        }
        if (imageViewM27814s != null) {
            if (this.f23756o != null && (displayRect = getDisplayRect()) != null) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (displayRect.contains(x11, y11)) {
                    this.f23756o.mo27691j(imageViewM27814s, (x11 - displayRect.left) / displayRect.width(), (y11 - displayRect.top) / displayRect.height());
                    return true;
                }
            }
            g gVar = this.f23757p;
            if (gVar != null) {
                gVar.mo27690e(imageViewM27814s, motionEvent.getX(), motionEvent.getY());
                return false;
            }
            return false;
        }
        return false;
    }

    /* renamed from: r */
    public final RectF m27813r(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null && (drawable = imageViewM27814s.getDrawable()) != null) {
            this.f23753l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f23753l);
            return this.f23753l;
        }
        return null;
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (m27801v(scaleType) && scaleType != this.f23766y) {
            this.f23766y = scaleType;
            m27818z();
        }
    }

    /* renamed from: x */
    public final void m27817x(Matrix matrix) {
        RectF rectFM27813r;
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null) {
            m27809m();
            imageViewM27814s.setImageMatrix(matrix);
            if (this.f23755n != null && (rectFM27813r = m27813r(matrix)) != null) {
                this.f23755n.m27819a(rectFM27813r);
            }
        }
    }

    /* renamed from: z */
    public final void m27818z() {
        ImageView imageViewM27814s = m27814s();
        if (imageViewM27814s != null) {
            if (this.f23765x) {
                m27802y(imageViewM27814s);
                m27803A(imageViewM27814s.getDrawable());
            } else {
                m27816w();
            }
        }
    }
}
