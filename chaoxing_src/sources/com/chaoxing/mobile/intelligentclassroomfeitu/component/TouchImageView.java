package com.chaoxing.mobile.intelligentclassroomfeitu.component;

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
import android.util.Log;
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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TouchImageView extends AppCompatImageView {

    /* renamed from: E */
    public static final String f58095E = "DEBUG";

    /* renamed from: F */
    public static final float f58096F = 0.75f;

    /* renamed from: G */
    public static final float f58097G = 1.25f;

    /* renamed from: A */
    public View.OnTouchListener f58098A;

    /* renamed from: B */
    public InterfaceC16240f f58099B;

    /* renamed from: C */
    public boolean f58100C;

    /* renamed from: D */
    public boolean f58101D;

    /* renamed from: a */
    public float f58102a;

    /* renamed from: b */
    public Matrix f58103b;

    /* renamed from: c */
    public Matrix f58104c;

    /* renamed from: d */
    public State f58105d;

    /* renamed from: e */
    public float f58106e;

    /* renamed from: f */
    public float f58107f;

    /* renamed from: g */
    public float f58108g;

    /* renamed from: h */
    public float f58109h;

    /* renamed from: i */
    public float[] f58110i;

    /* renamed from: j */
    public Context f58111j;

    /* renamed from: k */
    public RunnableC16238d f58112k;

    /* renamed from: l */
    public ImageView.ScaleType f58113l;

    /* renamed from: m */
    public boolean f58114m;

    /* renamed from: n */
    public boolean f58115n;

    /* renamed from: o */
    public C16243i f58116o;

    /* renamed from: p */
    public int f58117p;

    /* renamed from: q */
    public int f58118q;

    /* renamed from: r */
    public int f58119r;

    /* renamed from: s */
    public int f58120s;

    /* renamed from: t */
    public float f58121t;

    /* renamed from: u */
    public float f58122u;

    /* renamed from: v */
    public float f58123v;

    /* renamed from: w */
    public float f58124w;

    /* renamed from: x */
    public ScaleGestureDetector f58125x;

    /* renamed from: y */
    public GestureDetector f58126y;

    /* renamed from: z */
    public GestureDetector.OnDoubleTapListener f58127z;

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
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$b */
    public class C16236b {

        /* renamed from: a */
        public Scroller f58129a;

        /* renamed from: b */
        public OverScroller f58130b;

        /* renamed from: c */
        public boolean f58131c = false;

        public C16236b(Context context) {
            this.f58130b = new OverScroller(context);
        }

        /* renamed from: a */
        public boolean m62855a() {
            return this.f58131c ? this.f58129a.computeScrollOffset() : this.f58130b.computeScrollOffset();
        }

        /* renamed from: b */
        public void m62856b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
            if (this.f58131c) {
                this.f58129a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            } else {
                this.f58130b.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            }
        }

        /* renamed from: c */
        public void m62857c(boolean finished) {
            if (this.f58131c) {
                this.f58129a.forceFinished(finished);
            } else {
                this.f58130b.forceFinished(finished);
            }
        }

        /* renamed from: d */
        public int m62858d() {
            return this.f58131c ? this.f58129a.getCurrX() : this.f58130b.getCurrX();
        }

        /* renamed from: e */
        public int m62859e() {
            return this.f58131c ? this.f58129a.getCurrY() : this.f58130b.getCurrY();
        }

        /* renamed from: f */
        public boolean m62860f() {
            return this.f58131c ? this.f58129a.isFinished() : this.f58130b.isFinished();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$c */
    public class RunnableC16237c implements Runnable {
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

        public RunnableC16237c(float targetZoom, float focusX, float focusY, boolean stretchImageToSuper) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = TouchImageView.this.f58102a;
            this.targetZoom = targetZoom;
            this.stretchImageToSuper = stretchImageToSuper;
            PointF pointFM62853W = TouchImageView.this.m62853W(focusX, focusY, false);
            float f11 = pointFM62853W.x;
            this.bitmapX = f11;
            float f12 = pointFM62853W.y;
            this.bitmapY = f12;
            this.startTouch = TouchImageView.this.m62852V(f11, f12);
            this.endTouch = new PointF(TouchImageView.this.f58117p / 2, TouchImageView.this.f58118q / 2);
        }

        private double calculateDeltaScale(float t11) {
            float f11 = this.startZoom;
            return (f11 + (t11 * (this.targetZoom - f11))) / TouchImageView.this.f58102a;
        }

        private void translateImageToCenterTouchPosition(float t11) {
            PointF pointF = this.startTouch;
            float f11 = pointF.x;
            PointF pointF2 = this.endTouch;
            float f12 = f11 + ((pointF2.x - f11) * t11);
            float f13 = pointF.y;
            float f14 = f13 + (t11 * (pointF2.y - f13));
            PointF pointFM62852V = TouchImageView.this.m62852V(this.bitmapX, this.bitmapY);
            TouchImageView.this.f58103b.postTranslate(f12 - pointFM62852V.x, f14 - pointFM62852V.y);
        }

        private float interpolate() {
            return this.interpolator.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / ZOOM_TIME));
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float fInterpolate = interpolate();
            TouchImageView.this.m62845O(calculateDeltaScale(fInterpolate), this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(fInterpolate);
            TouchImageView.this.m62836F();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f58103b);
            if (TouchImageView.this.f58099B != null) {
                TouchImageView.this.f58099B.mo62745Z();
            }
            if (fInterpolate < 1.0f) {
                TouchImageView.this.m62834D(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$d */
    public class RunnableC16238d implements Runnable {
        int currX;
        int currY;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        C16236b scroller;

        public RunnableC16238d(int velocityX, int velocityY) {
            int imageWidth;
            int i11;
            int imageHeight;
            int i12;
            TouchImageView.this.setState(State.FLING);
            this.scroller = TouchImageView.this.new C16236b(TouchImageView.this.f58111j);
            TouchImageView.this.f58103b.getValues(TouchImageView.this.f58110i);
            int i13 = (int) TouchImageView.this.f58110i[2];
            int i14 = (int) TouchImageView.this.f58110i[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f58117p) {
                imageWidth = TouchImageView.this.f58117p - ((int) TouchImageView.this.getImageWidth());
                i11 = 0;
            } else {
                imageWidth = i13;
                i11 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.f58118q) {
                imageHeight = TouchImageView.this.f58118q - ((int) TouchImageView.this.getImageHeight());
                i12 = 0;
            } else {
                imageHeight = i14;
                i12 = imageHeight;
            }
            this.scroller.m62856b(i13, i14, velocityX, velocityY, imageWidth, i11, imageHeight, i12);
            this.currX = i13;
            this.currY = i14;
        }

        public void cancelFling() {
            if (this.scroller != null) {
                TouchImageView.this.setState(State.NONE);
                this.scroller.m62857c(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TouchImageView.this.f58099B != null) {
                TouchImageView.this.f58099B.mo62745Z();
            }
            if (this.scroller.m62860f()) {
                this.scroller = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.scroller.m62855a()) {
                int iM62858d = this.scroller.m62858d();
                int iM62859e = this.scroller.m62859e();
                int i11 = iM62858d - this.currX;
                int i12 = iM62859e - this.currY;
                this.currX = iM62858d;
                this.currY = iM62859e;
                TouchImageView.this.f58103b.postTranslate(i11, i12);
                TouchImageView.this.m62837G();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f58103b);
                TouchImageView.this.m62834D(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$e */
    public class C16239e extends GestureDetector.SimpleOnGestureListener {
        public C16239e() {
        }

        public /* synthetic */ C16239e(TouchImageView touchImageView, C16235a c16235a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            boolean zOnDoubleTap = TouchImageView.this.f58127z != null ? TouchImageView.this.f58127z.onDoubleTap(e11) : false;
            if (TouchImageView.this.f58105d != State.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.this.m62834D(TouchImageView.this.new RunnableC16237c(TouchImageView.this.f58102a == TouchImageView.this.f58106e ? TouchImageView.this.f58107f : TouchImageView.this.f58106e, e11.getX(), e11.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            if (TouchImageView.this.f58127z != null) {
                return TouchImageView.this.f58127z.onDoubleTapEvent(e11);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            if (TouchImageView.this.f58112k != null) {
                TouchImageView.this.f58112k.cancelFling();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.f58112k = touchImageView.new RunnableC16238d((int) velocityX, (int) velocityY);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.m62834D(touchImageView2.f58112k);
            return super.onFling(e12, e22, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            return TouchImageView.this.f58127z != null ? TouchImageView.this.f58127z.onSingleTapConfirmed(e11) : TouchImageView.this.performClick();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$f */
    public interface InterfaceC16240f {
        /* renamed from: Z */
        void mo62745Z();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$g */
    public class ViewOnTouchListenerC16241g implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f58134a;

        public ViewOnTouchListenerC16241g() {
            this.f58134a = new PointF();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouch(View v11, MotionEvent event) {
            TouchImageView.this.f58125x.onTouchEvent(event);
            TouchImageView.this.f58126y.onTouchEvent(event);
            PointF pointF = new PointF(event.getX(), event.getY());
            State state = TouchImageView.this.f58105d;
            State state2 = State.NONE;
            if (state == state2 || TouchImageView.this.f58105d == State.DRAG || TouchImageView.this.f58105d == State.FLING) {
                int action = event.getAction();
                if (action == 0) {
                    this.f58134a.set(pointF);
                    if (TouchImageView.this.f58112k != null) {
                        TouchImageView.this.f58112k.cancelFling();
                    }
                    TouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                    }
                } else if (TouchImageView.this.f58105d == State.DRAG) {
                    float f11 = pointF.x;
                    PointF pointF2 = this.f58134a;
                    float f12 = f11 - pointF2.x;
                    float f13 = pointF.y - pointF2.y;
                    TouchImageView.this.f58103b.postTranslate(TouchImageView.this.m62838H(f12, r2.f58117p, TouchImageView.this.getImageWidth()), TouchImageView.this.m62838H(f13, r2.f58118q, TouchImageView.this.getImageHeight()));
                    TouchImageView.this.m62837G();
                    this.f58134a.set(pointF.x, pointF.y);
                }
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f58103b);
            if (TouchImageView.this.f58098A != null) {
                TouchImageView.this.f58098A.onTouch(v11, event);
            }
            if (TouchImageView.this.f58099B != null) {
                TouchImageView.this.f58099B.mo62745Z();
            }
            return true;
        }

        public /* synthetic */ ViewOnTouchListenerC16241g(TouchImageView touchImageView, C16235a c16235a) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$h */
    public class C16242h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C16242h() {
        }

        public /* synthetic */ C16242h(TouchImageView touchImageView, C16235a c16235a) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            TouchImageView.this.m62845O(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), true);
            if (TouchImageView.this.f58099B == null) {
                return true;
            }
            TouchImageView.this.f58099B.mo62745Z();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            TouchImageView.this.setState(State.DRAG);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            super.onScaleEnd(detector);
            TouchImageView.this.setState(State.NONE);
            float f11 = TouchImageView.this.f58102a;
            boolean z11 = true;
            if (TouchImageView.this.f58102a > TouchImageView.this.f58107f) {
                f11 = TouchImageView.this.f58107f;
            } else if (TouchImageView.this.f58102a < TouchImageView.this.f58106e) {
                f11 = TouchImageView.this.f58106e;
            } else {
                z11 = false;
            }
            float f12 = f11;
            if (z11) {
                TouchImageView.this.m62834D(TouchImageView.this.new RunnableC16237c(f12, r4.f58117p / 2, TouchImageView.this.f58118q / 2, true));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$i */
    public class C16243i {

        /* renamed from: a */
        public float f58137a;

        /* renamed from: b */
        public float f58138b;

        /* renamed from: c */
        public float f58139c;

        /* renamed from: d */
        public ImageView.ScaleType f58140d;

        public C16243i(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
            this.f58137a = scale;
            this.f58138b = focusX;
            this.f58139c = focusY;
            this.f58140d = scaleType;
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.f58127z = null;
        this.f58098A = null;
        this.f58099B = null;
        m62851U(context);
    }

    /* renamed from: I */
    public final float m62839I(float trans, float viewSize, float contentSize) {
        float f11;
        float f12;
        if (contentSize <= viewSize) {
            f12 = viewSize - contentSize;
            f11 = 0.0f;
        } else {
            f11 = viewSize - contentSize;
            f12 = 0.0f;
        }
        if (trans < f11) {
            return (-trans) + f11;
        }
        if (trans > f12) {
            return (-trans) + f12;
        }
        return 0.0f;
    }

    /* renamed from: U */
    public final void m62851U(Context context) {
        super.setClickable(true);
        this.f58111j = context;
        C16235a c16235a = null;
        this.f58125x = new ScaleGestureDetector(context, new C16242h(this, c16235a));
        this.f58126y = new GestureDetector(context, new C16239e(this, c16235a));
        this.f58103b = new Matrix();
        this.f58104c = new Matrix();
        this.f58110i = new float[9];
        this.f58102a = 1.0f;
        if (this.f58113l == null) {
            this.f58113l = ImageView.ScaleType.FIT_CENTER;
        }
        this.f58106e = 1.0f;
        this.f58107f = 3.0f;
        this.f58108g = 1.0f * 0.75f;
        this.f58109h = 3.0f * 1.25f;
        setImageMatrix(this.f58103b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f58115n = false;
        super.setOnTouchListener(new ViewOnTouchListenerC16241g(this, c16235a));
    }

    /* renamed from: X */
    public final void m62854X(int axis, float trans, float prevImageSize, float imageSize, int prevViewSize, int viewSize, int drawableSize) {
        float f11 = viewSize;
        if (imageSize < f11) {
            float[] fArr = this.f58110i;
            fArr[axis] = (f11 - (drawableSize * fArr[0])) * 0.5f;
        } else if (trans > 0.0f) {
            this.f58110i[axis] = -((imageSize - f11) * 0.5f);
        } else {
            this.f58110i[axis] = -((((Math.abs(trans) + (prevViewSize * 0.5f)) / prevImageSize) * imageSize) - (f11 * 0.5f));
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f58115n = true;
        this.f58114m = true;
        C16243i c16243i = this.f58116o;
        if (c16243i != null) {
            m62850T(c16243i.f58137a, c16243i.f58138b, c16243i.f58139c, c16243i.f58140d);
            this.f58116o = null;
        }
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm2) {
        this.f58114m = false;
        super.setImageBitmap(bm2);
        m62844N();
        m62835E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f58114m = false;
        super.setImageDrawable(drawable);
        m62844N();
        m62835E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int resId) {
        this.f58114m = false;
        super.setImageResource(resId);
        m62844N();
        m62835E();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f58114m = false;
        super.setImageURI(uri);
        m62844N();
        m62835E();
    }

    public void setZoom(float scale) {
        m62849S(scale, 0.5f, 0.5f);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.TouchImageView$a */
    public static /* synthetic */ class C16235a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58128a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f58128a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58128a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58128a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58128a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58128a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f58122u * this.f58102a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f58121t * this.f58102a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f58105d = state;
    }

    /* renamed from: G */
    public final void m62837G() {
        this.f58103b.getValues(this.f58110i);
        float[] fArr = this.f58110i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM62839I = m62839I(f11, this.f58117p, getImageWidth());
        float fM62839I2 = m62839I(f12, this.f58118q, getImageHeight());
        if (fM62839I == 0.0f && fM62839I2 == 0.0f) {
            return;
        }
        this.f58103b.postTranslate(fM62839I, fM62839I2);
    }

    /* renamed from: H */
    public final float m62838H(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    /* renamed from: J */
    public boolean m62840J() {
        return this.f58102a != 1.0f;
    }

    /* renamed from: K */
    public final void m62841K(String info) {
        Log.i("mydebug", info + "");
    }

    /* renamed from: L */
    public final void m62842L() {
        float[] fArr = new float[9];
        this.f58103b.getValues(fArr);
        Log.i("DEBUG", "Scale: " + fArr[0] + " TransX: " + fArr[2] + " TransY: " + fArr[5]);
    }

    /* renamed from: M */
    public void m62843M() {
        this.f58102a = 1.0f;
        m62835E();
    }

    /* renamed from: N */
    public final void m62844N() {
        Matrix matrix = this.f58103b;
        if (matrix == null || this.f58118q == 0 || this.f58117p == 0) {
            return;
        }
        matrix.getValues(this.f58110i);
        this.f58104c.setValues(this.f58110i);
        this.f58124w = this.f58122u;
        this.f58123v = this.f58121t;
        this.f58120s = this.f58118q;
        this.f58119r = this.f58117p;
    }

    /* renamed from: O */
    public final void m62845O(double deltaScale, float focusX, float focusY, boolean stretchImageToSuper) {
        float f11;
        float f12;
        if (stretchImageToSuper) {
            f11 = this.f58100C ? this.f58108g : this.f58106e;
            f12 = this.f58101D ? this.f58109h : this.f58107f;
        } else {
            f11 = this.f58106e;
            f12 = this.f58107f;
        }
        float f13 = this.f58102a;
        float f14 = (float) (f13 * deltaScale);
        this.f58102a = f14;
        if (f14 > f12) {
            this.f58102a = f12;
            deltaScale = f12 / f13;
        } else if (f14 < f11) {
            this.f58102a = f11;
            deltaScale = f11 / f13;
        }
        float f15 = (float) deltaScale;
        this.f58103b.postScale(f15, f15, focusX, focusY);
        m62836F();
    }

    /* renamed from: Q */
    public void m62847Q(float focusX, float focusY) {
        m62849S(this.f58102a, focusX, focusY);
    }

    /* renamed from: R */
    public final int m62848R(int mode, int size, int drawableWidth) {
        return mode != Integer.MIN_VALUE ? mode != 0 ? size : drawableWidth : Math.min(drawableWidth, size);
    }

    /* renamed from: S */
    public void m62849S(float scale, float focusX, float focusY) {
        m62850T(scale, focusX, focusY, this.f58113l);
    }

    /* renamed from: T */
    public void m62850T(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
        if (!this.f58115n) {
            this.f58116o = new C16243i(scale, focusX, focusY, scaleType);
            return;
        }
        if (scaleType != this.f58113l) {
            setScaleType(scaleType);
        }
        m62843M();
        m62845O(scale, this.f58117p / 2, this.f58118q / 2, true);
        this.f58103b.getValues(this.f58110i);
        this.f58110i[2] = -((focusX * getImageWidth()) - (this.f58117p * 0.5f));
        this.f58110i[5] = -((getImageHeight() * focusY) - (this.f58118q * 0.5f));
        this.f58103b.setValues(this.f58110i);
        m62837G();
        setImageMatrix(this.f58103b);
    }

    /* renamed from: V */
    public final PointF m62852V(float bx2, float by) {
        this.f58103b.getValues(this.f58110i);
        return new PointF(this.f58110i[2] + (getImageWidth() * (bx2 / getDrawable().getIntrinsicWidth())), this.f58110i[5] + (getImageHeight() * (by / getDrawable().getIntrinsicHeight())));
    }

    /* renamed from: W */
    public final PointF m62853W(float x11, float y11, boolean clipToBitmap) {
        this.f58103b.getValues(this.f58110i);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f58110i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float imageWidth = ((x11 - f11) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((y11 - f12) * intrinsicHeight) / getImageHeight();
        if (clipToBitmap) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        this.f58103b.getValues(this.f58110i);
        float f11 = this.f58110i[2];
        if (getImageWidth() < this.f58117p) {
            return false;
        }
        if (f11 < -1.0f || direction >= 0) {
            return (Math.abs(f11) + ((float) this.f58117p)) + 1.0f < getImageWidth() || direction <= 0;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f58102a;
    }

    public float getMaxZoom() {
        return this.f58107f;
    }

    public float getMinZoom() {
        return this.f58106e;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f58113l;
    }

    public int getScreenOrientation() {
        return this.f58117p - this.f58118q;
    }

    public RectF getZoomedRect() {
        if (this.f58113l == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFM62853W = m62853W(0.0f, 0.0f, true);
        PointF pointFM62853W2 = m62853W(this.f58117p, this.f58118q, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFM62853W.x / intrinsicWidth, pointFM62853W.y / intrinsicHeight, pointFM62853W2.x / intrinsicWidth, pointFM62853W2.y / intrinsicHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof Bundle)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        this.f58102a = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.f58110i = floatArray;
        this.f58104c.setValues(floatArray);
        this.f58124w = bundle.getFloat("matchViewHeight");
        this.f58123v = bundle.getFloat("matchViewWidth");
        this.f58120s = bundle.getInt("viewHeight");
        this.f58119r = bundle.getInt("viewWidth");
        this.f58114m = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f58102a);
        bundle.putFloat("matchViewHeight", this.f58122u);
        bundle.putFloat("matchViewWidth", this.f58121t);
        bundle.putInt("viewWidth", this.f58117p);
        bundle.putInt("viewHeight", this.f58118q);
        this.f58103b.getValues(this.f58110i);
        bundle.putFloatArray("matrix", this.f58110i);
        bundle.putBoolean("imageRendered", this.f58114m);
        return bundle;
    }

    public void setEnableSuperMax(boolean isEnableSuperMax) {
        this.f58101D = isEnableSuperMax;
    }

    public void setEnableSuperMin(boolean isEnableSuperMin) {
        this.f58100C = isEnableSuperMin;
    }

    public void setMaxZoom(float max) {
        this.f58107f = max;
        this.f58109h = max * 1.25f;
    }

    public void setMinZoom(float min) {
        this.f58106e = min;
        this.f58108g = min * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener l11) {
        this.f58127z = l11;
    }

    public void setOnTouchImageViewListener(InterfaceC16240f l11) {
        this.f58099B = l11;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l11) {
        this.f58098A = l11;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        if (type == ImageView.ScaleType.FIT_START || type == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
        if (type == scaleType) {
            super.setScaleType(scaleType);
            return;
        }
        this.f58113l = type;
        if (this.f58115n) {
            setZoom(this);
        }
    }

    public void setZoom(TouchImageView img) {
        PointF scrollPosition = img.getScrollPosition();
        m62850T(img.getCurrentZoom(), scrollPosition.x, scrollPosition.y, img.getScaleType());
    }

    /* renamed from: C */
    public boolean m62833C(int direction) {
        return canScrollHorizontally(direction);
    }

    @TargetApi(16)
    /* renamed from: D */
    public final void m62834D(Runnable runnable) {
        postOnAnimation(runnable);
    }

    /* renamed from: E */
    public final void m62835E() {
        TouchImageView touchImageView;
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.f58103b != null && this.f58104c != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f11 = intrinsicWidth;
            float fMax = this.f58117p / f11;
            float f12 = intrinsicHeight;
            float f13 = this.f58118q / f12;
            int i11 = C16235a.f58128a[this.f58113l.ordinal()];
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
            int i12 = this.f58117p;
            float f14 = i12 - (fMax * f11);
            int i13 = this.f58118q;
            float f15 = i13 - (f13 * f12);
            this.f58121t = i12 - f14;
            this.f58122u = i13 - f15;
            if (!m62840J() && !this.f58114m) {
                this.f58103b.setScale(fMax, f13);
                this.f58103b.postTranslate(f14 / 2.0f, f15 / 2.0f);
                this.f58102a = 1.0f;
                touchImageView = this;
            } else {
                if (this.f58123v == 0.0f || this.f58124w == 0.0f) {
                    m62844N();
                }
                this.f58104c.getValues(this.f58110i);
                float[] fArr = this.f58110i;
                float f16 = this.f58121t / f11;
                float f17 = this.f58102a;
                fArr[0] = f16 * f17;
                fArr[4] = (this.f58122u / f12) * f17;
                float f18 = fArr[2];
                float f19 = fArr[5];
                m62854X(2, f18, this.f58123v * f17, getImageWidth(), this.f58119r, this.f58117p, intrinsicWidth);
                m62854X(5, f19, this.f58102a * this.f58124w, getImageHeight(), this.f58120s, this.f58118q, intrinsicHeight);
                touchImageView = this;
                touchImageView.f58103b.setValues(touchImageView.f58110i);
            }
            m62837G();
            setImageMatrix(touchImageView.f58103b);
        }
    }

    /* renamed from: F */
    public final void m62836F() {
        m62837G();
        this.f58103b.getValues(this.f58110i);
        float imageWidth = getImageWidth();
        int i11 = this.f58117p;
        if (imageWidth < i11) {
            this.f58110i[2] = (i11 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i12 = this.f58118q;
        if (imageHeight < i12) {
            this.f58110i[5] = (i12 - getImageHeight()) / 2.0f;
        }
        this.f58103b.setValues(this.f58110i);
    }

    /* renamed from: P */
    public void m62846P(float scale, float focusX, float focusY) {
        float f11;
        float f12;
        if (getImageWidth() <= this.f58117p) {
            f11 = 0.5f;
        } else {
            f11 = focusX;
        }
        if (getImageHeight() <= this.f58118q) {
            f12 = 0.5f;
        } else {
            f12 = focusY;
        }
        if (!this.f58115n) {
            this.f58116o = new C16243i(scale, focusX, focusY, this.f58113l);
            return;
        }
        m62843M();
        m62845O(scale, this.f58117p / 2, this.f58118q / 2, true);
        this.f58103b.getValues(this.f58110i);
        this.f58110i[2] = -((f11 * getImageWidth()) - (this.f58117p * 0.5f));
        this.f58110i[5] = -((f12 * getImageHeight()) - (this.f58118q * 0.5f));
        this.f58103b.setValues(this.f58110i);
        m62837G();
        setImageMatrix(this.f58103b);
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFM62853W = m62853W(this.f58117p / 2, this.f58118q / 2, true);
        pointFM62853W.x /= intrinsicWidth;
        pointFM62853W.y /= intrinsicHeight;
        return pointFM62853W;
    }

    public PointF getScrollPositionCrossed() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f58103b.getValues(this.f58110i);
        float intrinsicWidth2 = getDrawable().getIntrinsicWidth();
        float intrinsicHeight2 = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f58110i;
        PointF pointF = new PointF(Math.min(Math.max((((this.f58118q / 2) - fArr[5]) * intrinsicWidth2) / getImageHeight(), 0.0f), intrinsicWidth2), Math.min(Math.max((((this.f58117p / 2) - fArr[2]) * intrinsicHeight2) / getImageWidth(), 0.0f), intrinsicHeight2));
        pointF.x /= intrinsicWidth;
        pointF.y /= intrinsicHeight;
        return pointF;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m62844N();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            this.f58117p = m62848R(mode, size, intrinsicWidth);
            int iM62848R = m62848R(mode2, size2, intrinsicHeight);
            this.f58118q = iM62848R;
            setMeasuredDimension(this.f58117p, iM62848R);
            m62835E();
            return;
        }
        setMeasuredDimension(0, 0);
    }

    public TouchImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f58127z = null;
        this.f58098A = null;
        this.f58099B = null;
        m62851U(context);
    }

    public TouchImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f58127z = null;
        this.f58098A = null;
        this.f58099B = null;
        m62851U(context);
    }
}
