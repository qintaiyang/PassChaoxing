package com.chaoxing.aivoiceui.image.photoview;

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
import com.chaoxing.aivoiceui.image.photoview.AbstractC5450d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC5448b implements InterfaceC5447a, View.OnTouchListener, AbstractC5450d.d, GestureDetector.OnDoubleTapListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: B */
    public static final int f15914B = -1;

    /* renamed from: C */
    public static final int f15915C = 0;

    /* renamed from: D */
    public static final int f15916D = 1;

    /* renamed from: E */
    public static final int f15917E = 2;

    /* renamed from: F */
    public static final float f15918F = 3.0f;

    /* renamed from: G */
    public static final float f15919G = 1.75f;

    /* renamed from: H */
    public static final float f15920H = 1.0f;

    /* renamed from: e */
    public WeakReference<ImageView> f15926e;

    /* renamed from: f */
    public ViewTreeObserver f15927f;

    /* renamed from: g */
    public GestureDetector f15928g;

    /* renamed from: h */
    public AbstractC5450d f15929h;

    /* renamed from: n */
    public e f15935n;

    /* renamed from: o */
    public f f15936o;

    /* renamed from: p */
    public g f15937p;

    /* renamed from: q */
    public View.OnLongClickListener f15938q;

    /* renamed from: r */
    public int f15939r;

    /* renamed from: s */
    public int f15940s;

    /* renamed from: t */
    public int f15941t;

    /* renamed from: u */
    public int f15942u;

    /* renamed from: v */
    public d f15943v;

    /* renamed from: x */
    public boolean f15945x;

    /* renamed from: z */
    public static final String f15921z = "PhotoViewAttacher";

    /* renamed from: A */
    public static final boolean f15913A = Log.isLoggable(f15921z, 3);

    /* renamed from: a */
    public float f15922a = 1.0f;

    /* renamed from: b */
    public float f15923b = 1.75f;

    /* renamed from: c */
    public float f15924c = 3.0f;

    /* renamed from: d */
    public boolean f15925d = true;

    /* renamed from: i */
    public final Matrix f15930i = new Matrix();

    /* renamed from: j */
    public final Matrix f15931j = new Matrix();

    /* renamed from: k */
    public final Matrix f15932k = new Matrix();

    /* renamed from: l */
    public final RectF f15933l = new RectF();

    /* renamed from: m */
    public final float[] f15934m = new float[9];

    /* renamed from: w */
    public int f15944w = 2;

    /* renamed from: y */
    public ImageView.ScaleType f15946y = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC5448b.this.f15938q != null) {
                ViewOnTouchListenerC5448b.this.f15938q.onLongClick((View) ViewOnTouchListenerC5448b.this.f15926e.get());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$c */
    public class c implements Runnable {
        static final float ANIMATION_SCALE_PER_ITERATION_IN = 1.07f;
        static final float ANIMATION_SCALE_PER_ITERATION_OUT = 0.93f;
        private final float mDeltaScale;
        private final float mFocalX;
        private final float mFocalY;
        private final float mTargetZoom;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(float f10, float f11, float f12, float f13) {
            this.mTargetZoom = f11;
            this.mFocalX = f12;
            this.mFocalY = f13;
            if (f10 < f11) {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_IN;
            } else {
                this.mDeltaScale = ANIMATION_SCALE_PER_ITERATION_OUT;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM17223s = ViewOnTouchListenerC5448b.this.m17223s();
            if (imageViewM17223s != null) {
                Matrix matrix = ViewOnTouchListenerC5448b.this.f15932k;
                float f10 = this.mDeltaScale;
                matrix.postScale(f10, f10, this.mFocalX, this.mFocalY);
                ViewOnTouchListenerC5448b.this.m17207l();
                float scale = ViewOnTouchListenerC5448b.this.getScale();
                float f11 = this.mDeltaScale;
                if ((f11 > 1.0f && scale < this.mTargetZoom) || (f11 < 1.0f && this.mTargetZoom < scale)) {
                    imageViewM17223s.postOnAnimation(this);
                } else {
                    float f12 = this.mTargetZoom / scale;
                    ViewOnTouchListenerC5448b.this.f15932k.postScale(f12, f12, this.mFocalX, this.mFocalY);
                    ViewOnTouchListenerC5448b.this.m17207l();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$d */
    public class d implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final AbstractC5449c mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC5449c.m17228f(context);
        }

        public void cancelFling() {
            this.mScroller.mo17231c(true);
        }

        public void fling(int i9, int i10, int i11, int i12) {
            int i13;
            int iRound;
            int i14;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC5448b.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f10 = i9;
            if (f10 < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f10);
                i13 = 0;
            } else {
                i13 = iRound3;
                iRound = i13;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f11 = i10;
            if (f11 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f11);
                i14 = 0;
            } else {
                i14 = iRound4;
                iRound2 = i14;
            }
            this.mCurrentX = iRound3;
            this.mCurrentY = iRound4;
            if (ViewOnTouchListenerC5448b.f15913A) {
                Log.d(ViewOnTouchListenerC5448b.f15921z, "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            }
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo17230b(iRound3, iRound4, i11, i12, i13, iRound, i14, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM17223s = ViewOnTouchListenerC5448b.this.m17223s();
            if (imageViewM17223s != null && this.mScroller.mo17229a()) {
                int iMo17232d = this.mScroller.mo17232d();
                int iMo17233e = this.mScroller.mo17233e();
                ViewOnTouchListenerC5448b.this.f15932k.postTranslate(this.mCurrentX - iMo17232d, this.mCurrentY - iMo17233e);
                ViewOnTouchListenerC5448b viewOnTouchListenerC5448b = ViewOnTouchListenerC5448b.this;
                viewOnTouchListenerC5448b.m17216x(viewOnTouchListenerC5448b.m17222q());
                this.mCurrentX = iMo17232d;
                this.mCurrentY = iMo17233e;
                imageViewM17223s.postOnAnimation(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$e */
    public interface e {
        /* renamed from: a */
        void m17225a(RectF rectF);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$f */
    public interface f {
        /* renamed from: j */
        void m17226j(View view, float f10, float f11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$g */
    public interface g {
        /* renamed from: e */
        void mo17227e(View view, float f10, float f11);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15948a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f15948a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15948a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15948a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15948a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15948a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: k */
    private void m17206k() {
        d dVar = this.f15943v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f15943v = null;
        }
    }

    /* renamed from: o */
    private static void m17210o(float f10, float f11, float f12) {
        if (f10 >= f11) {
            throw new IllegalArgumentException("MinZoom should be less than MidZoom");
        }
        if (f11 >= f12) {
            throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
        }
    }

    /* renamed from: t */
    private float m17212t(Matrix matrix, int i9) {
        matrix.getValues(this.f15934m);
        return this.f15934m[i9];
    }

    /* renamed from: u */
    private static boolean m17213u(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: v */
    private static boolean m17214v(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f15948a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: w */
    private void m17215w() {
        this.f15932k.reset();
        m17216x(m17222q());
        m17209n();
    }

    /* renamed from: y */
    private static void m17217y(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    /* renamed from: d */
    public final boolean mo17198d() {
        return this.f15945x;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public float getMaxScale() {
        return this.f15924c;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public float getMidScale() {
        return this.f15923b;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public float getMinScale() {
        return this.f15922a;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final float getScale() {
        return m17212t(this.f15932k, 0);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final ImageView.ScaleType getScaleType() {
        return this.f15946y;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewOnTouchListenerC5448b viewOnTouchListenerC5448b;
        RectF displayRect;
        boolean z9 = false;
        if (!this.f15945x) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            viewOnTouchListenerC5448b = this;
            view.getParent().requestDisallowInterceptTouchEvent(true);
            m17206k();
        } else if ((action == 1 || action == 3) && getScale() < this.f15922a && (displayRect = getDisplayRect()) != null) {
            viewOnTouchListenerC5448b = this;
            view.post(viewOnTouchListenerC5448b.new c(getScale(), this.f15922a, displayRect.centerX(), displayRect.centerY()));
            z9 = true;
        } else {
            viewOnTouchListenerC5448b = this;
        }
        GestureDetector gestureDetector = viewOnTouchListenerC5448b.f15928g;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            z9 = true;
        }
        AbstractC5450d abstractC5450d = viewOnTouchListenerC5448b.f15929h;
        if (abstractC5450d == null || !abstractC5450d.mo17236c(motionEvent)) {
            return z9;
        }
        return true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public final void m17221p() {
        WeakReference<ImageView> weakReference = this.f15926e;
        if (weakReference != null && weakReference.get() != null) {
            this.f15926e.get().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        ViewTreeObserver viewTreeObserver = this.f15927f;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        this.f15927f.removeOnGlobalLayoutListener(this);
        this.f15927f = null;
        this.f15935n = null;
        this.f15936o = null;
        this.f15937p = null;
        this.f15926e = null;
    }

    /* renamed from: q */
    public Matrix m17222q() {
        this.f15931j.set(this.f15930i);
        this.f15931j.postConcat(this.f15932k);
        return this.f15931j;
    }

    /* renamed from: s */
    public final ImageView m17223s() {
        WeakReference<ImageView> weakReference = this.f15926e;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView != null) {
            return imageView;
        }
        m17221p();
        throw new IllegalStateException("ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public void setAllowParentInterceptOnEdge(boolean z9) {
        this.f15925d = z9;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public void setMaxScale(float f10) {
        m17210o(this.f15922a, this.f15923b, f10);
        this.f15924c = f10;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public void setMidScale(float f10) {
        m17210o(this.f15922a, f10, this.f15924c);
        this.f15923b = f10;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public void setMinScale(float f10) {
        m17210o(f10, this.f15923b, this.f15924c);
        this.f15922a = f10;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f15938q = onLongClickListener;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setOnMatrixChangeListener(e eVar) {
        this.f15935n = eVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setOnPhotoTapListener(f fVar) {
        this.f15936o = fVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setOnViewTapListener(g gVar) {
        this.f15937p = gVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setZoomable(boolean z9) {
        this.f15945x = z9;
        m17224z();
    }

    public ViewOnTouchListenerC5448b(ImageView imageView) {
        this.f15926e = new WeakReference<>(imageView);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        this.f15927f = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this);
        m17217y(imageView);
        if (!imageView.isInEditMode()) {
            this.f15929h = AbstractC5450d.m17234b(imageView.getContext(), this);
            GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
            this.f15928g = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            setZoomable(true);
        }
    }

    /* renamed from: A */
    private void m17200A(Drawable drawable) {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null && drawable != null) {
            float width = imageViewM17223s.getWidth();
            float height = imageViewM17223s.getHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f15930i.reset();
            float f10 = intrinsicWidth;
            float f11 = width / f10;
            float f12 = intrinsicHeight;
            float f13 = height / f12;
            ImageView.ScaleType scaleType = this.f15946y;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f15930i.postTranslate((width - f10) / 2.0f, (height - f12) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f11, f13);
                this.f15930i.postScale(fMax, fMax);
                this.f15930i.postTranslate((width - (f10 * fMax)) / 2.0f, (height - (f12 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f11, f13));
                this.f15930i.postScale(fMin, fMin);
                this.f15930i.postTranslate((width - (f10 * fMin)) / 2.0f, (height - (f12 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f10, f12);
                RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
                int i9 = b.f15948a[this.f15946y.ordinal()];
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            if (i9 == 5) {
                                this.f15930i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f15930i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f15930i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f15930i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m17215w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m17207l() {
        m17209n();
        m17216x(m17222q());
    }

    /* renamed from: m */
    private void m17208m() {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null && !(imageViewM17223s instanceof PhotoView) && imageViewM17223s.getScaleType() != ImageView.ScaleType.MATRIX) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: n */
    private void m17209n() {
        RectF rectFM17211r;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s == null || (rectFM17211r = m17211r(m17222q())) == null) {
            return;
        }
        float fHeight = rectFM17211r.height();
        float fWidth = rectFM17211r.width();
        float height = imageViewM17223s.getHeight();
        float f16 = 0.0f;
        if (fHeight <= height) {
            int i9 = b.f15948a[this.f15946y.ordinal()];
            if (i9 != 2) {
                if (i9 != 3) {
                    height = (height - fHeight) / 2.0f;
                    f11 = rectFM17211r.top;
                } else {
                    height -= fHeight;
                    f11 = rectFM17211r.top;
                }
                f12 = height - f11;
            } else {
                f10 = rectFM17211r.top;
                f12 = -f10;
            }
        } else {
            f10 = rectFM17211r.top;
            if (f10 > 0.0f) {
                f12 = -f10;
            } else {
                f11 = rectFM17211r.bottom;
                if (f11 < height) {
                    f12 = height - f11;
                } else {
                    f12 = 0.0f;
                }
            }
        }
        float width = imageViewM17223s.getWidth();
        if (fWidth <= width) {
            int i10 = b.f15948a[this.f15946y.ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    f14 = (width - fWidth) / 2.0f;
                    f15 = rectFM17211r.left;
                } else {
                    f14 = width - fWidth;
                    f15 = rectFM17211r.left;
                }
                f13 = f14 - f15;
            } else {
                f13 = -rectFM17211r.left;
            }
            f16 = f13;
            this.f15944w = 2;
        } else {
            float f17 = rectFM17211r.left;
            if (f17 > 0.0f) {
                this.f15944w = 0;
                f16 = -f17;
            } else {
                float f18 = rectFM17211r.right;
                if (f18 < width) {
                    f16 = width - f18;
                    this.f15944w = 1;
                } else {
                    this.f15944w = -1;
                }
            }
        }
        this.f15932k.postTranslate(f16, f12);
    }

    /* renamed from: r */
    private RectF m17211r(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null && (drawable = imageViewM17223s.getDrawable()) != null) {
            this.f15933l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f15933l);
            return this.f15933l;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m17216x(Matrix matrix) {
        RectF rectFM17211r;
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null) {
            m17208m();
            imageViewM17223s.setImageMatrix(matrix);
            if (this.f15935n != null && (rectFM17211r = m17211r(matrix)) != null) {
                this.f15935n.m17225a(rectFM17211r);
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.d
    /* renamed from: a */
    public final void mo17218a(float f10, float f11) {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null && m17213u(imageViewM17223s)) {
            this.f15932k.postTranslate(f10, f11);
            m17207l();
            if (this.f15925d && !this.f15929h.mo17235a()) {
                int i9 = this.f15944w;
                if (i9 == 2 || ((i9 == 0 && f10 >= 1.0f) || (i9 == 1 && f10 <= -1.0f))) {
                    imageViewM17223s.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.d
    /* renamed from: b */
    public final void mo17219b(float f10, float f11, float f12, float f13) {
        ImageView imageViewM17223s = m17223s();
        if (m17213u(imageViewM17223s)) {
            d dVar = new d(imageViewM17223s.getContext());
            this.f15943v = dVar;
            dVar.fling(imageViewM17223s.getWidth(), imageViewM17223s.getHeight(), (int) f12, (int) f13);
            imageViewM17223s.post(this.f15943v);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5450d.d
    /* renamed from: c */
    public final void mo17220c(float f10, float f11, float f12) {
        if (m17213u(m17223s())) {
            if (getScale() < this.f15924c || f10 < 1.0f) {
                this.f15932k.postScale(f10, f10, f11, f12);
                m17207l();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    /* renamed from: e */
    public final void mo17199e(float f10, float f11, float f12) {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null) {
            imageViewM17223s.post(new c(getScale(), f10, f11, f12));
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final RectF getDisplayRect() {
        m17209n();
        return m17211r(m17222q());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: ArrayIndexOutOfBoundsException -> 0x0029, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0029, blocks: (B:2:0x0000, B:4:0x0012, B:7:0x001a, B:9:0x0020, B:10:0x0024), top: B:15:0x0000 }] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            float scale = getScale();
            float x9 = motionEvent.getX();
            float y9 = motionEvent.getY();
            float f10 = this.f15923b;
            if (scale < f10) {
                mo17199e(f10, x9, y9);
            } else if (scale >= f10) {
                float f11 = this.f15924c;
                if (scale < f11) {
                    mo17199e(f11, x9, y9);
                } else {
                    mo17199e(this.f15922a, x9, y9);
                }
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null && this.f15945x) {
            int top2 = imageViewM17223s.getTop();
            int right = imageViewM17223s.getRight();
            int bottom = imageViewM17223s.getBottom();
            int left = imageViewM17223s.getLeft();
            if (top2 != this.f15939r || bottom != this.f15941t || left != this.f15942u || right != this.f15940s) {
                m17200A(imageViewM17223s.getDrawable());
                this.f15939r = top2;
                this.f15940s = right;
                this.f15941t = bottom;
                this.f15942u = left;
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ImageView imageViewM17223s;
        RectF displayRect;
        try {
            imageViewM17223s = m17223s();
        } catch (Exception e10) {
            e10.printStackTrace();
            imageViewM17223s = null;
        }
        if (imageViewM17223s != null) {
            if (this.f15936o != null && (displayRect = getDisplayRect()) != null) {
                float x9 = motionEvent.getX();
                float y9 = motionEvent.getY();
                if (displayRect.contains(x9, y9)) {
                    this.f15936o.m17226j(imageViewM17223s, (x9 - displayRect.left) / displayRect.width(), (y9 - displayRect.top) / displayRect.height());
                    return true;
                }
            }
            g gVar = this.f15937p;
            if (gVar != null) {
                gVar.mo17227e(imageViewM17223s, motionEvent.getX(), motionEvent.getY());
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5447a
    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (m17214v(scaleType) && scaleType != this.f15946y) {
            this.f15946y = scaleType;
            m17224z();
        }
    }

    /* renamed from: z */
    public final void m17224z() {
        ImageView imageViewM17223s = m17223s();
        if (imageViewM17223s != null) {
            if (this.f15945x) {
                m17217y(imageViewM17223s);
                m17200A(imageViewM17223s.getDrawable());
            } else {
                m17215w();
            }
        }
    }
}
