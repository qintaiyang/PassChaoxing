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
import com.chaoxing.aivoiceui.image.photoview.AbstractC5976d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnTouchListenerC5974b implements InterfaceC5973a, View.OnTouchListener, AbstractC5976d.d, GestureDetector.OnDoubleTapListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: A */
    public static final boolean f17640A = Log.isLoggable("PhotoViewAttacher", 3);

    /* renamed from: B */
    public static final int f17641B = -1;

    /* renamed from: C */
    public static final int f17642C = 0;

    /* renamed from: D */
    public static final int f17643D = 1;

    /* renamed from: E */
    public static final int f17644E = 2;

    /* renamed from: F */
    public static final float f17645F = 3.0f;

    /* renamed from: G */
    public static final float f17646G = 1.75f;

    /* renamed from: H */
    public static final float f17647H = 1.0f;

    /* renamed from: z */
    public static final String f17648z = "PhotoViewAttacher";

    /* renamed from: e */
    public WeakReference<ImageView> f17653e;

    /* renamed from: f */
    public ViewTreeObserver f17654f;

    /* renamed from: g */
    public GestureDetector f17655g;

    /* renamed from: h */
    public AbstractC5976d f17656h;

    /* renamed from: n */
    public e f17662n;

    /* renamed from: o */
    public f f17663o;

    /* renamed from: p */
    public g f17664p;

    /* renamed from: q */
    public View.OnLongClickListener f17665q;

    /* renamed from: r */
    public int f17666r;

    /* renamed from: s */
    public int f17667s;

    /* renamed from: t */
    public int f17668t;

    /* renamed from: u */
    public int f17669u;

    /* renamed from: v */
    public d f17670v;

    /* renamed from: x */
    public boolean f17672x;

    /* renamed from: a */
    public float f17649a = 1.0f;

    /* renamed from: b */
    public float f17650b = 1.75f;

    /* renamed from: c */
    public float f17651c = 3.0f;

    /* renamed from: d */
    public boolean f17652d = true;

    /* renamed from: i */
    public final Matrix f17657i = new Matrix();

    /* renamed from: j */
    public final Matrix f17658j = new Matrix();

    /* renamed from: k */
    public final Matrix f17659k = new Matrix();

    /* renamed from: l */
    public final RectF f17660l = new RectF();

    /* renamed from: m */
    public final float[] f17661m = new float[9];

    /* renamed from: w */
    public int f17671w = 2;

    /* renamed from: y */
    public ImageView.ScaleType f17673y = ImageView.ScaleType.FIT_CENTER;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC5974b.this.f17665q != null) {
                ViewOnTouchListenerC5974b.this.f17665q.onLongClick((View) ViewOnTouchListenerC5974b.this.f17653e.get());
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
            ImageView imageViewM20482s = ViewOnTouchListenerC5974b.this.m20482s();
            if (imageViewM20482s != null) {
                Matrix matrix = ViewOnTouchListenerC5974b.this.f17659k;
                float f11 = this.mDeltaScale;
                matrix.postScale(f11, f11, this.mFocalX, this.mFocalY);
                ViewOnTouchListenerC5974b.this.m20466l();
                float scale = ViewOnTouchListenerC5974b.this.getScale();
                float f12 = this.mDeltaScale;
                if ((f12 > 1.0f && scale < this.mTargetZoom) || (f12 < 1.0f && this.mTargetZoom < scale)) {
                    imageViewM20482s.postOnAnimation(this);
                } else {
                    float f13 = this.mTargetZoom / scale;
                    ViewOnTouchListenerC5974b.this.f17659k.postScale(f13, f13, this.mFocalX, this.mFocalY);
                    ViewOnTouchListenerC5974b.this.m20466l();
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
        private final AbstractC5975c mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Context context) {
            this.mScroller = AbstractC5975c.m20487f(context);
        }

        public void cancelFling() {
            this.mScroller.mo20490c(true);
        }

        public void fling(int i11, int i12, int i13, int i14) {
            int i15;
            int iRound;
            int i16;
            int iRound2;
            RectF displayRect = ViewOnTouchListenerC5974b.this.getDisplayRect();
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
            if (ViewOnTouchListenerC5974b.f17640A) {
                Log.d("PhotoViewAttacher", "fling. StartX:" + iRound3 + " StartY:" + iRound4 + " MaxX:" + iRound + " MaxY:" + iRound2);
            }
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.mo20489b(iRound3, iRound4, i13, i14, i15, iRound, i16, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageView imageViewM20482s = ViewOnTouchListenerC5974b.this.m20482s();
            if (imageViewM20482s != null && this.mScroller.mo20488a()) {
                int iMo20491d = this.mScroller.mo20491d();
                int iMo20492e = this.mScroller.mo20492e();
                ViewOnTouchListenerC5974b.this.f17659k.postTranslate(this.mCurrentX - iMo20491d, this.mCurrentY - iMo20492e);
                ViewOnTouchListenerC5974b viewOnTouchListenerC5974b = ViewOnTouchListenerC5974b.this;
                viewOnTouchListenerC5974b.m20475x(viewOnTouchListenerC5974b.m20481q());
                this.mCurrentX = iMo20491d;
                this.mCurrentY = iMo20492e;
                imageViewM20482s.postOnAnimation(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$e */
    public interface e {
        /* renamed from: a */
        void m20484a(RectF rectF);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$f */
    public interface f {
        /* renamed from: j */
        void m20485j(View view, float f11, float f12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$g */
    public interface g {
        /* renamed from: e */
        void mo20486e(View view, float f11, float f12);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.b$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17675a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f17675a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17675a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17675a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17675a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17675a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: k */
    private void m20465k() {
        d dVar = this.f17670v;
        if (dVar != null) {
            dVar.cancelFling();
            this.f17670v = null;
        }
    }

    /* renamed from: o */
    private static void m20469o(float f11, float f12, float f13) {
        if (f11 >= f12) {
            throw new IllegalArgumentException("MinZoom should be less than MidZoom");
        }
        if (f12 >= f13) {
            throw new IllegalArgumentException("MidZoom should be less than MaxZoom");
        }
    }

    /* renamed from: t */
    private float m20471t(Matrix matrix, int i11) {
        matrix.getValues(this.f17661m);
        return this.f17661m[i11];
    }

    /* renamed from: u */
    private static boolean m20472u(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* renamed from: v */
    private static boolean m20473v(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (b.f17675a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: w */
    private void m20474w() {
        this.f17659k.reset();
        m20475x(m20481q());
        m20468n();
    }

    /* renamed from: y */
    private static void m20476y(ImageView imageView) {
        if (imageView == null || (imageView instanceof PhotoView)) {
            return;
        }
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    /* renamed from: d */
    public final boolean mo20457d() {
        return this.f17672x;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMaxScale() {
        return this.f17651c;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMidScale() {
        return this.f17650b;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMinScale() {
        return this.f17649a;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final float getScale() {
        return m20471t(this.f17659k, 0);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final ImageView.ScaleType getScaleType() {
        return this.f17673y;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ViewOnTouchListenerC5974b viewOnTouchListenerC5974b;
        RectF displayRect;
        boolean z11 = false;
        if (!this.f17672x) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            viewOnTouchListenerC5974b = this;
            view.getParent().requestDisallowInterceptTouchEvent(true);
            m20465k();
        } else if ((action == 1 || action == 3) && getScale() < this.f17649a && (displayRect = getDisplayRect()) != null) {
            viewOnTouchListenerC5974b = this;
            view.post(viewOnTouchListenerC5974b.new c(getScale(), this.f17649a, displayRect.centerX(), displayRect.centerY()));
            z11 = true;
        } else {
            viewOnTouchListenerC5974b = this;
        }
        GestureDetector gestureDetector = viewOnTouchListenerC5974b.f17655g;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            z11 = true;
        }
        AbstractC5976d abstractC5976d = viewOnTouchListenerC5974b.f17656h;
        if (abstractC5976d == null || !abstractC5976d.mo20495c(motionEvent)) {
            return z11;
        }
        return true;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: p */
    public final void m20480p() {
        WeakReference<ImageView> weakReference = this.f17653e;
        if (weakReference != null && weakReference.get() != null) {
            this.f17653e.get().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        ViewTreeObserver viewTreeObserver = this.f17654f;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        this.f17654f.removeOnGlobalLayoutListener(this);
        this.f17654f = null;
        this.f17662n = null;
        this.f17663o = null;
        this.f17664p = null;
        this.f17653e = null;
    }

    /* renamed from: q */
    public Matrix m20481q() {
        this.f17658j.set(this.f17657i);
        this.f17658j.postConcat(this.f17659k);
        return this.f17658j;
    }

    /* renamed from: s */
    public final ImageView m20482s() {
        WeakReference<ImageView> weakReference = this.f17653e;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView != null) {
            return imageView;
        }
        m20480p();
        throw new IllegalStateException("ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setAllowParentInterceptOnEdge(boolean z11) {
        this.f17652d = z11;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMaxScale(float f11) {
        m20469o(this.f17649a, this.f17650b, f11);
        this.f17651c = f11;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMidScale(float f11) {
        m20469o(this.f17649a, f11, this.f17651c);
        this.f17650b = f11;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMinScale(float f11) {
        m20469o(f11, this.f17650b, this.f17651c);
        this.f17649a = f11;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17665q = onLongClickListener;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setOnMatrixChangeListener(e eVar) {
        this.f17662n = eVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setOnPhotoTapListener(f fVar) {
        this.f17663o = fVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setOnViewTapListener(g gVar) {
        this.f17664p = gVar;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setZoomable(boolean z11) {
        this.f17672x = z11;
        m20483z();
    }

    public ViewOnTouchListenerC5974b(ImageView imageView) {
        this.f17653e = new WeakReference<>(imageView);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        this.f17654f = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this);
        m20476y(imageView);
        if (!imageView.isInEditMode()) {
            this.f17656h = AbstractC5976d.m20493b(imageView.getContext(), this);
            GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
            this.f17655g = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            setZoomable(true);
        }
    }

    /* renamed from: A */
    private void m20459A(Drawable drawable) {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null && drawable != null) {
            float width = imageViewM20482s.getWidth();
            float height = imageViewM20482s.getHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f17657i.reset();
            float f11 = intrinsicWidth;
            float f12 = width / f11;
            float f13 = intrinsicHeight;
            float f14 = height / f13;
            ImageView.ScaleType scaleType = this.f17673y;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.f17657i.postTranslate((width - f11) / 2.0f, (height - f13) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float fMax = Math.max(f12, f14);
                this.f17657i.postScale(fMax, fMax);
                this.f17657i.postTranslate((width - (f11 * fMax)) / 2.0f, (height - (f13 * fMax)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin = Math.min(1.0f, Math.min(f12, f14));
                this.f17657i.postScale(fMin, fMin);
                this.f17657i.postTranslate((width - (f11 * fMin)) / 2.0f, (height - (f13 * fMin)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
                RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
                int i11 = b.f17675a[this.f17673y.ordinal()];
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                this.f17657i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                            }
                        } else {
                            this.f17657i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                        }
                    } else {
                        this.f17657i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    }
                } else {
                    this.f17657i.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                }
            }
            m20474w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m20466l() {
        m20468n();
        m20475x(m20481q());
    }

    /* renamed from: m */
    private void m20467m() {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null && !(imageViewM20482s instanceof PhotoView) && imageViewM20482s.getScaleType() != ImageView.ScaleType.MATRIX) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: n */
    private void m20468n() {
        RectF rectFM20470r;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s == null || (rectFM20470r = m20470r(m20481q())) == null) {
            return;
        }
        float fHeight = rectFM20470r.height();
        float fWidth = rectFM20470r.width();
        float height = imageViewM20482s.getHeight();
        float f17 = 0.0f;
        if (fHeight <= height) {
            int i11 = b.f17675a[this.f17673y.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    height = (height - fHeight) / 2.0f;
                    f12 = rectFM20470r.top;
                } else {
                    height -= fHeight;
                    f12 = rectFM20470r.top;
                }
                f13 = height - f12;
            } else {
                f11 = rectFM20470r.top;
                f13 = -f11;
            }
        } else {
            f11 = rectFM20470r.top;
            if (f11 > 0.0f) {
                f13 = -f11;
            } else {
                f12 = rectFM20470r.bottom;
                if (f12 < height) {
                    f13 = height - f12;
                } else {
                    f13 = 0.0f;
                }
            }
        }
        float width = imageViewM20482s.getWidth();
        if (fWidth <= width) {
            int i12 = b.f17675a[this.f17673y.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f15 = (width - fWidth) / 2.0f;
                    f16 = rectFM20470r.left;
                } else {
                    f15 = width - fWidth;
                    f16 = rectFM20470r.left;
                }
                f14 = f15 - f16;
            } else {
                f14 = -rectFM20470r.left;
            }
            f17 = f14;
            this.f17671w = 2;
        } else {
            float f18 = rectFM20470r.left;
            if (f18 > 0.0f) {
                this.f17671w = 0;
                f17 = -f18;
            } else {
                float f19 = rectFM20470r.right;
                if (f19 < width) {
                    f17 = width - f19;
                    this.f17671w = 1;
                } else {
                    this.f17671w = -1;
                }
            }
        }
        this.f17659k.postTranslate(f17, f13);
    }

    /* renamed from: r */
    private RectF m20470r(Matrix matrix) {
        Drawable drawable;
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null && (drawable = imageViewM20482s.getDrawable()) != null) {
            this.f17660l.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f17660l);
            return this.f17660l;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m20475x(Matrix matrix) {
        RectF rectFM20470r;
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null) {
            m20467m();
            imageViewM20482s.setImageMatrix(matrix);
            if (this.f17662n != null && (rectFM20470r = m20470r(matrix)) != null) {
                this.f17662n.m20484a(rectFM20470r);
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.d
    /* renamed from: a */
    public final void mo20477a(float f11, float f12) {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null && m20472u(imageViewM20482s)) {
            this.f17659k.postTranslate(f11, f12);
            m20466l();
            if (this.f17652d && !this.f17656h.mo20494a()) {
                int i11 = this.f17671w;
                if (i11 == 2 || ((i11 == 0 && f11 >= 1.0f) || (i11 == 1 && f11 <= -1.0f))) {
                    imageViewM20482s.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.d
    /* renamed from: b */
    public final void mo20478b(float f11, float f12, float f13, float f14) {
        ImageView imageViewM20482s = m20482s();
        if (m20472u(imageViewM20482s)) {
            d dVar = new d(imageViewM20482s.getContext());
            this.f17670v = dVar;
            dVar.fling(imageViewM20482s.getWidth(), imageViewM20482s.getHeight(), (int) f13, (int) f14);
            imageViewM20482s.post(this.f17670v);
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5976d.d
    /* renamed from: c */
    public final void mo20479c(float f11, float f12, float f13) {
        if (m20472u(m20482s())) {
            if (getScale() < this.f17651c || f11 < 1.0f) {
                this.f17659k.postScale(f11, f11, f12, f13);
                m20466l();
            }
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    /* renamed from: e */
    public final void mo20458e(float f11, float f12, float f13) {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null) {
            imageViewM20482s.post(new c(getScale(), f11, f12, f13));
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final RectF getDisplayRect() {
        m20468n();
        return m20470r(m20481q());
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
            float f11 = this.f17650b;
            if (scale < f11) {
                mo20458e(f11, x11, y11);
            } else if (scale >= f11) {
                float f12 = this.f17651c;
                if (scale < f12) {
                    mo20458e(f12, x11, y11);
                } else {
                    mo20458e(this.f17649a, x11, y11);
                }
            }
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null && this.f17672x) {
            int top2 = imageViewM20482s.getTop();
            int right = imageViewM20482s.getRight();
            int bottom = imageViewM20482s.getBottom();
            int left = imageViewM20482s.getLeft();
            if (top2 != this.f17666r || bottom != this.f17668t || left != this.f17669u || right != this.f17667s) {
                m20459A(imageViewM20482s.getDrawable());
                this.f17666r = top2;
                this.f17667s = right;
                this.f17668t = bottom;
                this.f17669u = left;
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ImageView imageViewM20482s;
        RectF displayRect;
        try {
            imageViewM20482s = m20482s();
        } catch (Exception e11) {
            e11.printStackTrace();
            imageViewM20482s = null;
        }
        if (imageViewM20482s != null) {
            if (this.f17663o != null && (displayRect = getDisplayRect()) != null) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (displayRect.contains(x11, y11)) {
                    this.f17663o.m20485j(imageViewM20482s, (x11 - displayRect.left) / displayRect.width(), (y11 - displayRect.top) / displayRect.height());
                    return true;
                }
            }
            g gVar = this.f17664p;
            if (gVar != null) {
                gVar.mo20486e(imageViewM20482s, motionEvent.getX(), motionEvent.getY());
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public final void setScaleType(ImageView.ScaleType scaleType) {
        if (m20473v(scaleType) && scaleType != this.f17673y) {
            this.f17673y = scaleType;
            m20483z();
        }
    }

    /* renamed from: z */
    public final void m20483z() {
        ImageView imageViewM20482s = m20482s();
        if (imageViewM20482s != null) {
            if (this.f17672x) {
                m20476y(imageViewM20482s);
                m20459A(imageViewM20482s.getDrawable());
            } else {
                m20474w();
            }
        }
    }
}
