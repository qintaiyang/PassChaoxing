package com.chaoxing.reminder.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TouchImageView extends AppCompatImageView {

    /* renamed from: C */
    public static final String f90324C = "DEBUG";

    /* renamed from: D */
    public static final float f90325D = 0.75f;

    /* renamed from: E */
    public static final float f90326E = 1.25f;

    /* renamed from: A */
    public View.OnTouchListener f90327A;

    /* renamed from: B */
    public InterfaceC23980f f90328B;

    /* renamed from: a */
    public float f90329a;

    /* renamed from: b */
    public Matrix f90330b;

    /* renamed from: c */
    public Matrix f90331c;

    /* renamed from: d */
    public State f90332d;

    /* renamed from: e */
    public float f90333e;

    /* renamed from: f */
    public float f90334f;

    /* renamed from: g */
    public float f90335g;

    /* renamed from: h */
    public float f90336h;

    /* renamed from: i */
    public float[] f90337i;

    /* renamed from: j */
    public Context f90338j;

    /* renamed from: k */
    public RunnableC23978d f90339k;

    /* renamed from: l */
    public ImageView.ScaleType f90340l;

    /* renamed from: m */
    public boolean f90341m;

    /* renamed from: n */
    public boolean f90342n;

    /* renamed from: o */
    public C23983i f90343o;

    /* renamed from: p */
    public int f90344p;

    /* renamed from: q */
    public int f90345q;

    /* renamed from: r */
    public int f90346r;

    /* renamed from: s */
    public int f90347s;

    /* renamed from: t */
    public float f90348t;

    /* renamed from: u */
    public float f90349u;

    /* renamed from: v */
    public float f90350v;

    /* renamed from: w */
    public float f90351w;

    /* renamed from: x */
    public ScaleGestureDetector f90352x;

    /* renamed from: y */
    public GestureDetector f90353y;

    /* renamed from: z */
    public GestureDetector.OnDoubleTapListener f90354z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$b */
    public class C23976b {

        /* renamed from: a */
        public Scroller f90356a;

        /* renamed from: b */
        public OverScroller f90357b;

        /* renamed from: c */
        public boolean f90358c = false;

        public C23976b(Context context) {
            this.f90357b = new OverScroller(context);
        }

        /* renamed from: a */
        public boolean m97792a() {
            if (this.f90358c) {
                return this.f90356a.computeScrollOffset();
            }
            this.f90357b.computeScrollOffset();
            return this.f90357b.computeScrollOffset();
        }

        /* renamed from: b */
        public void m97793b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (this.f90358c) {
                this.f90356a.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            } else {
                this.f90357b.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            }
        }

        /* renamed from: c */
        public void m97794c(boolean z11) {
            if (this.f90358c) {
                this.f90356a.forceFinished(z11);
            } else {
                this.f90357b.forceFinished(z11);
            }
        }

        /* renamed from: d */
        public int m97795d() {
            return this.f90358c ? this.f90356a.getCurrX() : this.f90357b.getCurrX();
        }

        /* renamed from: e */
        public int m97796e() {
            return this.f90358c ? this.f90356a.getCurrY() : this.f90357b.getCurrY();
        }

        /* renamed from: f */
        public boolean m97797f() {
            return this.f90358c ? this.f90356a.isFinished() : this.f90357b.isFinished();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$c */
    public class RunnableC23977c implements Runnable {
        private static final float ZOOM_TIME = 500.0f;
        private float bitmapX;
        private float bitmapY;
        private PointF endTouch;
        private long startTime;
        private PointF startTouch;
        private float startZoom;
        private boolean stretchImageToSuper;
        private float targetZoom;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();

        public RunnableC23977c(float f11, float f12, float f13, boolean z11) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = TouchImageView.this.f90329a;
            this.targetZoom = f11;
            this.stretchImageToSuper = z11;
            PointF pointFM97760U = TouchImageView.this.m97760U(f12, f13, false);
            float f14 = pointFM97760U.x;
            this.bitmapX = f14;
            float f15 = pointFM97760U.y;
            this.bitmapY = f15;
            this.startTouch = TouchImageView.this.m97759T(f14, f15);
            this.endTouch = new PointF(TouchImageView.this.f90344p / 2, TouchImageView.this.f90345q / 2);
        }

        private double calculateDeltaScale(float f11) {
            float f12 = this.startZoom;
            return (f12 + (f11 * (this.targetZoom - f12))) / TouchImageView.this.f90329a;
        }

        private void translateImageToCenterTouchPosition(float f11) {
            PointF pointF = this.startTouch;
            float f12 = pointF.x;
            PointF pointF2 = this.endTouch;
            float f13 = f12 + ((pointF2.x - f12) * f11);
            float f14 = pointF.y;
            float f15 = f14 + (f11 * (pointF2.y - f14));
            PointF pointFM97759T = TouchImageView.this.m97759T(this.bitmapX, this.bitmapY);
            TouchImageView.this.f90330b.postTranslate(f13 - pointFM97759T.x, f15 - pointFM97759T.y);
        }

        private float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / ZOOM_TIME));
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float fInterpolate = interpolate();
            TouchImageView.this.m97756N(calculateDeltaScale(fInterpolate), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            TouchImageView.this.m97750F();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f90330b);
            if (TouchImageView.this.f90328B != null) {
                TouchImageView.this.f90328B.m97798Z();
            }
            if (fInterpolate < 1.0f) {
                TouchImageView.this.m97748D(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$d */
    public class RunnableC23978d implements Runnable {
        int currX;
        int currY;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        C23976b scroller;

        public RunnableC23978d(int i11, int i12) {
            int imageWidth;
            int i13;
            int imageHeight;
            int i14;
            TouchImageView.this.setState(State.FLING);
            this.scroller = TouchImageView.this.new C23976b(TouchImageView.this.f90338j);
            TouchImageView.this.f90330b.getValues(TouchImageView.this.f90337i);
            int i15 = (int) TouchImageView.this.f90337i[2];
            int i16 = (int) TouchImageView.this.f90337i[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f90344p) {
                imageWidth = TouchImageView.this.f90344p - ((int) TouchImageView.this.getImageWidth());
                i13 = 0;
            } else {
                imageWidth = i15;
                i13 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.f90345q) {
                imageHeight = TouchImageView.this.f90345q - ((int) TouchImageView.this.getImageHeight());
                i14 = 0;
            } else {
                imageHeight = i16;
                i14 = imageHeight;
            }
            this.scroller.m97793b(i15, i16, i11, i12, imageWidth, i13, imageHeight, i14);
            this.currX = i15;
            this.currY = i16;
        }

        public void cancelFling() {
            if (this.scroller != null) {
                TouchImageView.this.setState(State.NONE);
                this.scroller.m97794c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TouchImageView.this.f90328B != null) {
                TouchImageView.this.f90328B.m97798Z();
            }
            if (this.scroller.m97797f()) {
                this.scroller = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.scroller.m97792a()) {
                int iM97795d = this.scroller.m97795d();
                int iM97796e = this.scroller.m97796e();
                int i11 = iM97795d - this.currX;
                int i12 = iM97796e - this.currY;
                this.currX = iM97795d;
                this.currY = iM97796e;
                TouchImageView.this.f90330b.postTranslate(i11, i12);
                TouchImageView.this.m97751G();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f90330b);
                TouchImageView.this.m97748D(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$e */
    public class C23979e extends GestureDetector.SimpleOnGestureListener {
        public C23979e() {
        }

        public /* synthetic */ C23979e(TouchImageView touchImageView, C23975a c23975a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = TouchImageView.this.f90354z != null ? TouchImageView.this.f90354z.onDoubleTap(motionEvent) : false;
            if (TouchImageView.this.f90332d != State.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.this.m97748D(TouchImageView.this.new RunnableC23977c(TouchImageView.this.f90329a == TouchImageView.this.f90333e ? TouchImageView.this.f90334f : TouchImageView.this.f90333e, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchImageView.this.f90354z != null) {
                return TouchImageView.this.f90354z.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (TouchImageView.this.f90339k != null) {
                TouchImageView.this.f90339k.cancelFling();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.f90339k = touchImageView.new RunnableC23978d((int) f11, (int) f12);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.m97748D(touchImageView2.f90339k);
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return TouchImageView.this.f90354z != null ? TouchImageView.this.f90354z.onSingleTapConfirmed(motionEvent) : TouchImageView.this.performClick();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$f */
    public interface InterfaceC23980f {
        /* renamed from: Z */
        void m97798Z();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$g */
    public class ViewOnTouchListenerC23981g implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f90361a;

        public ViewOnTouchListenerC23981g() {
            this.f90361a = new PointF();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TouchImageView.this.f90352x.onTouchEvent(motionEvent);
            TouchImageView.this.f90353y.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            State state = TouchImageView.this.f90332d;
            State state2 = State.NONE;
            if (state == state2 || TouchImageView.this.f90332d == State.DRAG || TouchImageView.this.f90332d == State.FLING) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f90361a.set(pointF);
                    if (TouchImageView.this.f90339k != null) {
                        TouchImageView.this.f90339k.cancelFling();
                    }
                    TouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                    }
                } else if (TouchImageView.this.f90332d == State.DRAG) {
                    float f11 = pointF.x;
                    PointF pointF2 = this.f90361a;
                    float f12 = f11 - pointF2.x;
                    float f13 = pointF.y - pointF2.y;
                    TouchImageView.this.f90330b.postTranslate(TouchImageView.this.m97752H(f12, r2.f90344p, TouchImageView.this.getImageWidth()), TouchImageView.this.m97752H(f13, r2.f90345q, TouchImageView.this.getImageHeight()));
                    TouchImageView.this.m97751G();
                    this.f90361a.set(pointF.x, pointF.y);
                }
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f90330b);
            if (TouchImageView.this.f90327A != null) {
                TouchImageView.this.f90327A.onTouch(view, motionEvent);
            }
            if (TouchImageView.this.f90328B != null) {
                TouchImageView.this.f90328B.m97798Z();
            }
            return true;
        }

        public /* synthetic */ ViewOnTouchListenerC23981g(TouchImageView touchImageView, C23975a c23975a) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$h */
    public class C23982h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C23982h() {
        }

        public /* synthetic */ C23982h(TouchImageView touchImageView, C23975a c23975a) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.m97756N(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (TouchImageView.this.f90328B == null) {
                return true;
            }
            TouchImageView.this.f90328B.m97798Z();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(State.NONE);
            float f11 = TouchImageView.this.f90329a;
            boolean z11 = true;
            if (TouchImageView.this.f90329a > TouchImageView.this.f90334f) {
                f11 = TouchImageView.this.f90334f;
            } else if (TouchImageView.this.f90329a < TouchImageView.this.f90333e) {
                f11 = TouchImageView.this.f90333e;
            } else {
                z11 = false;
            }
            float f12 = f11;
            if (z11) {
                TouchImageView.this.m97748D(TouchImageView.this.new RunnableC23977c(f12, r4.f90344p / 2, TouchImageView.this.f90345q / 2, true));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$i */
    public class C23983i {

        /* renamed from: a */
        public float f90364a;

        /* renamed from: b */
        public float f90365b;

        /* renamed from: c */
        public float f90366c;

        /* renamed from: d */
        public ImageView.ScaleType f90367d;

        public C23983i(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
            this.f90364a = f11;
            this.f90365b = f12;
            this.f90366c = f13;
            this.f90367d = scaleType;
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.f90354z = null;
        this.f90327A = null;
        this.f90328B = null;
        m97758S(context);
    }

    /* renamed from: I */
    private float m97753I(float f11, float f12, float f13) {
        float f14;
        float f15;
        if (f13 <= f12) {
            f15 = f12 - f13;
            f14 = 0.0f;
        } else {
            f14 = f12 - f13;
            f15 = 0.0f;
        }
        if (f11 < f14) {
            return (-f11) + f14;
        }
        if (f11 > f15) {
            return (-f11) + f15;
        }
        return 0.0f;
    }

    /* renamed from: S */
    private void m97758S(Context context) {
        super.setClickable(true);
        this.f90338j = context;
        C23975a c23975a = null;
        this.f90352x = new ScaleGestureDetector(context, new C23982h(this, c23975a));
        this.f90353y = new GestureDetector(context, new C23979e(this, c23975a));
        this.f90330b = new Matrix();
        this.f90331c = new Matrix();
        this.f90337i = new float[9];
        this.f90329a = 1.0f;
        if (this.f90340l == null) {
            this.f90340l = ImageView.ScaleType.FIT_CENTER;
        }
        this.f90333e = 1.0f;
        this.f90334f = 3.0f;
        this.f90335g = 1.0f * 0.75f;
        this.f90336h = 3.0f * 1.25f;
        setImageMatrix(this.f90330b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f90342n = false;
        super.setOnTouchListener(new ViewOnTouchListenerC23981g(this, c23975a));
    }

    /* renamed from: V */
    private void m97761V(int i11, float f11, float f12, float f13, int i12, int i13, int i14) {
        float f14 = i13;
        if (f13 < f14) {
            float[] fArr = this.f90337i;
            fArr[i11] = (f14 - (i14 * fArr[0])) * 0.5f;
        } else if (f11 > 0.0f) {
            this.f90337i[i11] = -((f13 - f14) * 0.5f);
        } else {
            this.f90337i[i11] = -((((Math.abs(f11) + (i12 * 0.5f)) / f12) * f13) - (f14 * 0.5f));
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f90342n = true;
        this.f90341m = true;
        C23983i c23983i = this.f90343o;
        if (c23983i != null) {
            m97791R(c23983i.f90364a, c23983i.f90365b, c23983i.f90366c, c23983i.f90367d);
            this.f90343o = null;
        }
        super.onDraw(canvas);
    }

    public void setZoom(float f11) {
        m97790Q(f11, 0.5f, 0.5f);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.view.TouchImageView$a */
    public static /* synthetic */ class C23975a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f90355a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f90355a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90355a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90355a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90355a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90355a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m97751G() {
        this.f90330b.getValues(this.f90337i);
        float[] fArr = this.f90337i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM97753I = m97753I(f11, this.f90344p, getImageWidth());
        float fM97753I2 = m97753I(f12, this.f90345q, getImageHeight());
        if (fM97753I == 0.0f && fM97753I2 == 0.0f) {
            return;
        }
        this.f90330b.postTranslate(fM97753I, fM97753I2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public float m97752H(float f11, float f12, float f13) {
        if (f13 <= f12) {
            return 0.0f;
        }
        return f11;
    }

    /* renamed from: K */
    private void m97754K() {
        this.f90330b.getValues(new float[9]);
    }

    /* renamed from: M */
    private void m97755M() {
        Matrix matrix = this.f90330b;
        if (matrix == null || this.f90345q == 0 || this.f90344p == 0) {
            return;
        }
        matrix.getValues(this.f90337i);
        this.f90331c.setValues(this.f90337i);
        this.f90351w = this.f90349u;
        this.f90350v = this.f90348t;
        this.f90347s = this.f90345q;
        this.f90346r = this.f90344p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m97756N(double d11, float f11, float f12, boolean z11) {
        float f13;
        float f14;
        if (z11) {
            f13 = this.f90335g;
            f14 = this.f90336h;
        } else {
            f13 = this.f90333e;
            f14 = this.f90334f;
        }
        float f15 = this.f90329a;
        float f16 = (float) (f15 * d11);
        this.f90329a = f16;
        if (f16 > f14) {
            this.f90329a = f14;
            d11 = f14 / f15;
        } else if (f16 < f13) {
            this.f90329a = f13;
            d11 = f13 / f15;
        }
        float f17 = (float) d11;
        this.f90330b.postScale(f17, f17, f11, f12);
        m97750F();
    }

    /* renamed from: P */
    private int m97757P(int i11, int i12, int i13) {
        return i11 != Integer.MIN_VALUE ? i11 != 0 ? i12 : i13 : Math.min(i13, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public PointF m97759T(float f11, float f12) {
        this.f90330b.getValues(this.f90337i);
        return new PointF(this.f90337i[2] + (getImageWidth() * (f11 / getDrawable().getIntrinsicWidth())), this.f90337i[5] + (getImageHeight() * (f12 / getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public PointF m97760U(float f11, float f12, boolean z11) {
        this.f90330b.getValues(this.f90337i);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f90337i;
        float f13 = fArr[2];
        float f14 = fArr[5];
        float imageWidth = ((f11 - f13) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f12 - f14) * intrinsicHeight) / getImageHeight();
        if (z11) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f90349u * this.f90329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f90348t * this.f90329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f90332d = state;
    }

    /* renamed from: J */
    public boolean m97787J() {
        return this.f90329a != 1.0f;
    }

    /* renamed from: L */
    public void m97788L() {
        this.f90329a = 1.0f;
        m97749E();
    }

    /* renamed from: O */
    public void m97789O(float f11, float f12) {
        m97790Q(this.f90329a, f11, f12);
    }

    /* renamed from: Q */
    public void m97790Q(float f11, float f12, float f13) {
        m97791R(f11, f12, f13, this.f90340l);
    }

    /* renamed from: R */
    public void m97791R(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
        if (!this.f90342n) {
            this.f90343o = new C23983i(f11, f12, f13, scaleType);
            return;
        }
        if (scaleType != this.f90340l) {
            setScaleType(scaleType);
        }
        m97788L();
        m97756N(f11, this.f90344p / 2, this.f90345q / 2, true);
        this.f90330b.getValues(this.f90337i);
        this.f90337i[2] = -((f12 * getImageWidth()) - (this.f90344p * 0.5f));
        this.f90337i[5] = -((getImageHeight() * f13) - (this.f90345q * 0.5f));
        this.f90330b.setValues(this.f90337i);
        m97751G();
        setImageMatrix(this.f90330b);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        this.f90330b.getValues(this.f90337i);
        float f11 = this.f90337i[2];
        if (getImageWidth() < this.f90344p) {
            return false;
        }
        if (f11 < -1.0f || i11 >= 0) {
            return (Math.abs(f11) + ((float) this.f90344p)) + 1.0f < getImageWidth() || i11 <= 0;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f90329a;
    }

    public float getMaxZoom() {
        return this.f90334f;
    }

    public float getMinZoom() {
        return this.f90333e;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f90340l;
    }

    public RectF getZoomedRect() {
        if (this.f90340l == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFM97760U = m97760U(0.0f, 0.0f, true);
        PointF pointFM97760U2 = m97760U(this.f90344p, this.f90345q, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFM97760U.x / intrinsicWidth, pointFM97760U.y / intrinsicHeight, pointFM97760U2.x / intrinsicWidth, pointFM97760U2.y / intrinsicHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f90329a = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.f90337i = floatArray;
        this.f90331c.setValues(floatArray);
        this.f90351w = bundle.getFloat("matchViewHeight");
        this.f90350v = bundle.getFloat("matchViewWidth");
        this.f90347s = bundle.getInt("viewHeight");
        this.f90346r = bundle.getInt("viewWidth");
        this.f90341m = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f90329a);
        bundle.putFloat("matchViewHeight", this.f90349u);
        bundle.putFloat("matchViewWidth", this.f90348t);
        bundle.putInt("viewWidth", this.f90344p);
        bundle.putInt("viewHeight", this.f90345q);
        this.f90330b.getValues(this.f90337i);
        bundle.putFloatArray("matrix", this.f90337i);
        bundle.putBoolean("imageRendered", this.f90341m);
        return bundle;
    }

    public void setMaxZoom(float f11) {
        this.f90334f = f11;
        this.f90336h = f11 * 1.25f;
    }

    public void setMinZoom(float f11) {
        this.f90333e = f11;
        this.f90335g = f11 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f90354z = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(InterfaceC23980f interfaceC23980f) {
        this.f90328B = interfaceC23980f;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f90327A = onTouchListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f90340l = scaleType;
        if (this.f90342n) {
            setZoom(this);
        }
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        m97791R(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(16)
    /* renamed from: D */
    public void m97748D(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* renamed from: E */
    private void m97749E() {
        TouchImageView touchImageView;
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.f90330b != null && this.f90331c != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f11 = intrinsicWidth;
            float fMax = this.f90344p / f11;
            float f12 = intrinsicHeight;
            float f13 = this.f90345q / f12;
            int i11 = C23975a.f90355a[this.f90340l.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                            }
                        }
                    } else {
                        fMax = Math.min(1.0f, Math.min(fMax, f13));
                        f13 = fMax;
                    }
                    fMax = Math.min(fMax, f13);
                } else {
                    fMax = Math.max(fMax, f13);
                }
                f13 = fMax;
            } else {
                fMax = 1.0f;
                f13 = 1.0f;
            }
            int i12 = this.f90344p;
            float f14 = i12 - (fMax * f11);
            int i13 = this.f90345q;
            float f15 = i13 - (f13 * f12);
            this.f90348t = i12 - f14;
            this.f90349u = i13 - f15;
            if (!m97787J() && !this.f90341m) {
                this.f90330b.setScale(fMax, f13);
                this.f90330b.postTranslate(f14 / 2.0f, f15 / 2.0f);
                this.f90329a = 1.0f;
                touchImageView = this;
            } else {
                if (this.f90350v == 0.0f || this.f90351w == 0.0f) {
                    m97755M();
                }
                this.f90331c.getValues(this.f90337i);
                float[] fArr = this.f90337i;
                float f16 = this.f90348t / f11;
                float f17 = this.f90329a;
                fArr[0] = f16 * f17;
                fArr[4] = (this.f90349u / f12) * f17;
                float f18 = fArr[2];
                float f19 = fArr[5];
                m97761V(2, f18, this.f90350v * f17, getImageWidth(), this.f90346r, this.f90344p, intrinsicWidth);
                m97761V(5, f19, this.f90329a * this.f90351w, getImageHeight(), this.f90347s, this.f90345q, intrinsicHeight);
                touchImageView = this;
                touchImageView.f90330b.setValues(touchImageView.f90337i);
            }
            m97751G();
            setImageMatrix(touchImageView.f90330b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m97750F() {
        m97751G();
        this.f90330b.getValues(this.f90337i);
        float imageWidth = getImageWidth();
        int i11 = this.f90344p;
        if (imageWidth < i11) {
            this.f90337i[2] = (i11 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i12 = this.f90345q;
        if (imageHeight < i12) {
            this.f90337i[5] = (i12 - getImageHeight()) / 2.0f;
        }
        this.f90330b.setValues(this.f90337i);
    }

    /* renamed from: C */
    public boolean m97786C(int i11) {
        return canScrollHorizontally(i11);
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFM97760U = m97760U(this.f90344p / 2, this.f90345q / 2, true);
        pointFM97760U.x /= intrinsicWidth;
        pointFM97760U.y /= intrinsicHeight;
        return pointFM97760U;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m97755M();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i12);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.f90344p = m97757P(mode, size, intrinsicWidth);
            int iM97757P = m97757P(mode2, size2, intrinsicHeight);
            this.f90345q = iM97757P;
            setMeasuredDimension(this.f90344p, iM97757P);
            m97749E();
            return;
        }
        setMeasuredDimension(0, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m97755M();
        m97749E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m97755M();
        m97749E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        super.setImageResource(i11);
        m97755M();
        m97749E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m97755M();
        m97749E();
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90354z = null;
        this.f90327A = null;
        this.f90328B = null;
        m97758S(context);
    }

    public TouchImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f90354z = null;
        this.f90327A = null;
        this.f90328B = null;
        m97758S(context);
    }
}
