package com.toofifi.mobile.component.photo;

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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TouchImageView extends ImageView {

    /* renamed from: A */
    public View.OnTouchListener f116353A;

    /* renamed from: B */
    public InterfaceC30550f f116354B;

    /* renamed from: C */
    public float f116355C;

    /* renamed from: D */
    public boolean f116356D;

    /* renamed from: E */
    public boolean f116357E;

    /* renamed from: a */
    public float f116358a;

    /* renamed from: b */
    public Matrix f116359b;

    /* renamed from: c */
    public Matrix f116360c;

    /* renamed from: d */
    public State f116361d;

    /* renamed from: e */
    public float f116362e;

    /* renamed from: f */
    public float f116363f;

    /* renamed from: g */
    public float f116364g;

    /* renamed from: h */
    public float f116365h;

    /* renamed from: i */
    public float[] f116366i;

    /* renamed from: j */
    public Context f116367j;

    /* renamed from: k */
    public RunnableC30548d f116368k;

    /* renamed from: l */
    public ImageView.ScaleType f116369l;

    /* renamed from: m */
    public boolean f116370m;

    /* renamed from: n */
    public boolean f116371n;

    /* renamed from: o */
    public C30553i f116372o;

    /* renamed from: p */
    public int f116373p;

    /* renamed from: q */
    public int f116374q;

    /* renamed from: r */
    public int f116375r;

    /* renamed from: s */
    public int f116376s;

    /* renamed from: t */
    public float f116377t;

    /* renamed from: u */
    public float f116378u;

    /* renamed from: v */
    public float f116379v;

    /* renamed from: w */
    public float f116380w;

    /* renamed from: x */
    public ScaleGestureDetector f116381x;

    /* renamed from: y */
    public GestureDetector f116382y;

    /* renamed from: z */
    public GestureDetector.OnDoubleTapListener f116383z;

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
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$b */
    public class C30546b {

        /* renamed from: a */
        public Scroller f116386a;

        /* renamed from: b */
        public OverScroller f116387b;

        /* renamed from: c */
        public boolean f116388c = false;

        /* renamed from: a */
        public void m123921a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (this.f116388c) {
                this.f116386a.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            } else {
                this.f116387b.fling(i11, i12, i13, i14, i15, i16, i17, i18);
            }
        }

        public C30546b(TouchImageView touchImageView, Context context) {
            this.f116387b = new OverScroller(context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$c */
    public class RunnableC30547c implements Runnable {

        /* renamed from: a */
        private float f116389a;

        /* renamed from: a */
        private long f116390a;

        /* renamed from: a */
        private PointF f116391a;

        /* renamed from: a */
        private boolean f116394a;

        /* renamed from: b */
        private float f116395b;

        /* renamed from: b */
        private PointF f116396b;

        /* renamed from: c */
        private float f116397c;

        /* renamed from: d */
        private float f116398d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        private AccelerateDecelerateInterpolator f116392a = new AccelerateDecelerateInterpolator();

        public RunnableC30547c(float f11, float f12, float f13, boolean z11) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.f116390a = System.currentTimeMillis();
            this.f116389a = TouchImageView.this.f116358a;
            this.f116395b = f11;
            this.f116394a = z11;
            PointF pointFM123914g = TouchImageView.this.m123914g(f12, f13, false);
            float f14 = pointFM123914g.x;
            this.f116397c = f14;
            float f15 = pointFM123914g.y;
            this.f116398d = f15;
            this.f116391a = TouchImageView.m123896h(TouchImageView.this, f14, f15);
            this.f116396b = new PointF(TouchImageView.this.f116373p / 2, TouchImageView.this.f116374q / 2);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float interpolation = this.f116392a.getInterpolation(Math.min(1.0f, (System.currentTimeMillis() - this.f116390a) / 500.0f));
            float f11 = this.f116389a;
            TouchImageView.this.m123916s((f11 + ((this.f116395b - f11) * interpolation)) / TouchImageView.this.f116358a, this.f116397c, this.f116398d, this.f116394a);
            PointF pointF = this.f116391a;
            float f12 = pointF.x;
            PointF pointF2 = this.f116396b;
            float f13 = f12 + ((pointF2.x - f12) * interpolation);
            float f14 = pointF.y;
            float f15 = f14 + ((pointF2.y - f14) * interpolation);
            PointF pointFM123896h = TouchImageView.m123896h(TouchImageView.this, this.f116397c, this.f116398d);
            TouchImageView.this.f116359b.postTranslate(f13 - pointFM123896h.x, f15 - pointFM123896h.y);
            TouchImageView.this.m123909E();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f116359b);
            if (TouchImageView.this.f116354B != null) {
                ((PagerActivity) TouchImageView.this.f116354B).m123881K5();
            }
            if (interpolation >= 1.0f) {
                TouchImageView.this.setState(State.NONE);
            } else {
                TouchImageView.m123882A(TouchImageView.this, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$d */
    public class RunnableC30548d implements Runnable {

        /* renamed from: a */
        int f116399a;

        /* renamed from: a */
        C30546b f116400a;

        /* renamed from: b */
        int f116402b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30548d(int i11, int i12) {
            int imageWidth;
            int i13;
            int imageHeight;
            int i14;
            TouchImageView.this.setState(State.FLING);
            this.f116400a = new C30546b(TouchImageView.this, TouchImageView.this.f116367j);
            TouchImageView.this.f116359b.getValues(TouchImageView.this.f116366i);
            int i15 = (int) TouchImageView.this.f116366i[2];
            int i16 = (int) TouchImageView.this.f116366i[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.f116373p) {
                imageWidth = TouchImageView.this.f116373p - ((int) TouchImageView.this.getImageWidth());
                i13 = 0;
            } else {
                imageWidth = i15;
                i13 = imageWidth;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.f116374q) {
                imageHeight = TouchImageView.this.f116374q - ((int) TouchImageView.this.getImageHeight());
                i14 = 0;
            } else {
                imageHeight = i16;
                i14 = imageHeight;
            }
            this.f116400a.m123921a(i15, i16, i11, i12, imageWidth, i13, imageHeight, i14);
            this.f116399a = i15;
            this.f116402b = i16;
        }

        /* renamed from: a */
        public void m123922a() {
            if (this.f116400a != null) {
                TouchImageView.this.setState(State.NONE);
                C30546b c30546b = this.f116400a;
                if (c30546b.f116388c) {
                    c30546b.f116386a.forceFinished(true);
                } else {
                    c30546b.f116387b.forceFinished(true);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsFinished;
            boolean zComputeScrollOffset;
            int currX;
            int currY;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TouchImageView.this.f116354B != null) {
                ((PagerActivity) TouchImageView.this.f116354B).m123881K5();
            }
            C30546b c30546b = this.f116400a;
            if (c30546b.f116388c) {
                zIsFinished = c30546b.f116386a.isFinished();
            } else {
                zIsFinished = c30546b.f116387b.isFinished();
            }
            if (zIsFinished) {
                this.f116400a = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C30546b c30546b2 = this.f116400a;
            if (c30546b2.f116388c) {
                zComputeScrollOffset = c30546b2.f116386a.computeScrollOffset();
            } else {
                zComputeScrollOffset = c30546b2.f116387b.computeScrollOffset();
            }
            if (zComputeScrollOffset) {
                C30546b c30546b3 = this.f116400a;
                if (c30546b3.f116388c) {
                    currX = c30546b3.f116386a.getCurrX();
                } else {
                    currX = c30546b3.f116387b.getCurrX();
                }
                C30546b c30546b4 = this.f116400a;
                if (c30546b4.f116388c) {
                    currY = c30546b4.f116386a.getCurrY();
                } else {
                    currY = c30546b4.f116387b.getCurrY();
                }
                int i11 = currX - this.f116399a;
                int i12 = currY - this.f116402b;
                this.f116399a = currX;
                this.f116402b = currY;
                TouchImageView.this.f116359b.postTranslate(i11, i12);
                TouchImageView.this.m123910H();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f116359b);
                TouchImageView.m123882A(TouchImageView.this, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$e */
    public class C30549e extends GestureDetector.SimpleOnGestureListener {
        public C30549e() {
        }

        public /* synthetic */ C30549e(TouchImageView touchImageView, C30545a c30545a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = TouchImageView.this.f116383z != null ? TouchImageView.this.f116383z.onDoubleTap(motionEvent) : false;
            if (TouchImageView.this.f116361d != State.NONE) {
                return zOnDoubleTap;
            }
            TouchImageView.m123882A(TouchImageView.this, TouchImageView.this.new RunnableC30547c(TouchImageView.this.f116358a == TouchImageView.this.f116362e ? TouchImageView.this.f116363f : TouchImageView.this.f116362e, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (TouchImageView.this.f116383z != null) {
                return TouchImageView.this.f116383z.onDoubleTapEvent(motionEvent);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (TouchImageView.this.f116368k != null) {
                TouchImageView.this.f116368k.m123922a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.f116368k = touchImageView.new RunnableC30548d((int) f11, (int) f12);
            TouchImageView touchImageView2 = TouchImageView.this;
            TouchImageView.m123882A(touchImageView2, touchImageView2.f116368k);
            return super.onFling(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return TouchImageView.this.f116383z != null ? TouchImageView.this.f116383z.onSingleTapConfirmed(motionEvent) : TouchImageView.this.performClick();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$f */
    public interface InterfaceC30550f {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$g */
    public class ViewOnTouchListenerC30551g implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f116404a;

        public ViewOnTouchListenerC30551g() {
            this.f116404a = new PointF();
        }

        public /* synthetic */ ViewOnTouchListenerC30551g(TouchImageView touchImageView, C30545a c30545a) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TouchImageView.this.f116381x.onTouchEvent(motionEvent);
            TouchImageView.this.f116382y.onTouchEvent(motionEvent);
            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
            State state = TouchImageView.this.f116361d;
            State state2 = State.NONE;
            if (state == state2 || TouchImageView.this.f116361d == State.DRAG || TouchImageView.this.f116361d == State.FLING) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f116404a.set(pointF);
                    if (TouchImageView.this.f116368k != null) {
                        TouchImageView.this.f116368k.m123922a();
                    }
                    TouchImageView.this.setState(State.DRAG);
                } else if (action == 1) {
                    TouchImageView.this.setState(state2);
                } else if (action != 2) {
                    if (action == 6) {
                    }
                } else if (TouchImageView.this.f116361d == State.DRAG) {
                    float f11 = pointF.x;
                    PointF pointF2 = this.f116404a;
                    float f12 = f11 - pointF2.x;
                    float f13 = pointF.y - pointF2.y;
                    TouchImageView touchImageView = TouchImageView.this;
                    float f14 = touchImageView.f116373p;
                    float imageWidth = TouchImageView.this.getImageWidth();
                    touchImageView.getClass();
                    if (imageWidth <= f14) {
                        f12 = 0.0f;
                    }
                    TouchImageView touchImageView2 = TouchImageView.this;
                    TouchImageView.this.f116359b.postTranslate(f12, TouchImageView.m123892c(touchImageView2, f13, touchImageView2.getImageHeight()));
                    TouchImageView.m123906x(TouchImageView.this);
                    this.f116404a.set(pointF.x, pointF.y);
                }
            }
            TouchImageView touchImageView3 = TouchImageView.this;
            touchImageView3.setImageMatrix(touchImageView3.f116359b);
            if (TouchImageView.this.f116353A != null) {
                TouchImageView.this.f116353A.onTouch(view, motionEvent);
            }
            if (TouchImageView.this.f116354B != null) {
                ((PagerActivity) TouchImageView.this.f116354B).m123881K5();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$h */
    public class C30552h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C30552h() {
        }

        public /* synthetic */ C30552h(TouchImageView touchImageView, C30545a c30545a) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.m123916s(scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (TouchImageView.this.f116354B == null) {
                return true;
            }
            ((PagerActivity) TouchImageView.this.f116354B).m123881K5();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(State.DRAG);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(State.NONE);
            float f11 = TouchImageView.this.f116358a;
            boolean z11 = true;
            if (TouchImageView.this.f116358a > TouchImageView.this.f116363f) {
                f11 = TouchImageView.this.f116363f;
            } else if (TouchImageView.this.f116358a < TouchImageView.this.f116362e) {
                f11 = TouchImageView.this.f116362e;
            } else {
                z11 = false;
            }
            float f12 = f11;
            if (z11) {
                TouchImageView.m123882A(TouchImageView.this, TouchImageView.this.new RunnableC30547c(f12, r4.f116373p / 2, TouchImageView.this.f116374q / 2, true));
            }
        }
    }

    public TouchImageView(Context context) {
        super(context);
        this.f116383z = null;
        this.f116353A = null;
        this.f116354B = null;
        this.f116355C = 0.0f;
        m123920w(context);
    }

    /* renamed from: a */
    public final float m123913a(float f11, float f12, float f13) {
        float f14;
        float f15 = f12 - f13;
        if (f13 <= f12) {
            f14 = f15;
            f15 = 0.0f;
        } else {
            f14 = 0.0f;
        }
        return f11 > f14 ? (-f11) + f14 : f11 < f15 ? (-f11) + f15 : 0.0f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f116371n = true;
        this.f116370m = true;
        C30553i c30553i = this.f116372o;
        if (c30553i != null) {
            m123918u(c30553i.f116407a, c30553i.f116408b, c30553i.f116409c, c30553i.f116410d);
            this.f116372o = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f116370m = false;
        super.setImageBitmap(bitmap);
        m123912M();
        m123915r();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f116370m = false;
        super.setImageDrawable(drawable);
        m123912M();
        m123915r();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        this.f116370m = false;
        super.setImageResource(i11);
        m123912M();
        m123915r();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        this.f116370m = false;
        super.setImageURI(uri);
        m123912M();
        m123915r();
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        m123918u(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }

    /* renamed from: v */
    public final void m123919v(int i11, float f11, float f12, float f13, int i12, int i13, int i14) {
        float f14 = i13;
        if (f13 < f14) {
            float[] fArr = this.f116366i;
            fArr[i11] = (f14 - (i14 * fArr[0])) * 0.5f;
        } else if (f11 > 0.0f) {
            this.f116366i[i11] = -((f13 - f14) * 0.5f);
        } else {
            this.f116366i[i11] = -((((Math.abs(f11) + (i12 * 0.5f)) / f12) * f13) - (f14 * 0.5f));
        }
    }

    /* renamed from: w */
    public final void m123920w(Context context) {
        super.setClickable(true);
        this.f116367j = context;
        C30545a c30545a = null;
        this.f116381x = new ScaleGestureDetector(context, new C30552h(this, c30545a));
        this.f116382y = new GestureDetector(context, new C30549e(this, c30545a));
        this.f116359b = new Matrix();
        this.f116360c = new Matrix();
        this.f116366i = new float[9];
        this.f116358a = 1.0f;
        if (this.f116369l == null) {
            this.f116369l = ImageView.ScaleType.FIT_CENTER;
        }
        this.f116362e = 1.0f;
        this.f116363f = 3.0f;
        this.f116364g = 0.75f;
        this.f116365h = 3.75f;
        setImageMatrix(this.f116359b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.f116371n = false;
        super.setOnTouchListener(new ViewOnTouchListenerC30551g(this, c30545a));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$a */
    public static /* synthetic */ class C30545a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f116385a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f116385a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f116385a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f116385a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f116385a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f116385a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.photo.TouchImageView$i */
    public class C30553i {

        /* renamed from: a */
        public float f116407a;

        /* renamed from: b */
        public float f116408b;

        /* renamed from: c */
        public float f116409c;

        /* renamed from: d */
        public ImageView.ScaleType f116410d;

        public C30553i(TouchImageView touchImageView, float f11, float f12, float f13, ImageView.ScaleType scaleType) {
            this.f116407a = f11;
            this.f116408b = f12;
            this.f116409c = f13;
            this.f116410d = scaleType;
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116383z = null;
        this.f116353A = null;
        this.f116354B = null;
        this.f116355C = 0.0f;
        m123920w(context);
    }

    /* renamed from: c */
    public static float m123892c(TouchImageView touchImageView, float f11, float f12) {
        float fAbs = Math.abs(touchImageView.f116366i[5] - touchImageView.f116355C);
        Log.i("TouchImageView", "getFixYDragTrans() abs_my=" + fAbs + ",ORG_ABS_Y=" + touchImageView.f116355C + ",matchViewHeight=" + touchImageView.f116378u);
        if (f12 > touchImageView.f116378u || fAbs >= 10.0f) {
            return f11;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.f116378u * this.f116358a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.f116377t * this.f116358a;
    }

    /* renamed from: h */
    public static PointF m123896h(TouchImageView touchImageView, float f11, float f12) {
        touchImageView.f116359b.getValues(touchImageView.f116366i);
        return new PointF(touchImageView.f116366i[2] + (touchImageView.getImageWidth() * (f11 / touchImageView.getDrawable().getIntrinsicWidth())), touchImageView.f116366i[5] + (touchImageView.getImageHeight() * (f12 / touchImageView.getDrawable().getIntrinsicHeight())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f116361d = state;
    }

    /* renamed from: x */
    public static void m123906x(TouchImageView touchImageView) {
        touchImageView.f116359b.getValues(touchImageView.f116366i);
        float[] fArr = touchImageView.f116366i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM123913a = touchImageView.m123913a(f11, touchImageView.f116373p, touchImageView.getImageWidth());
        float f13 = touchImageView.f116374q;
        float imageHeight = touchImageView.getImageHeight();
        float f14 = ((int) (0.1d * r4)) - imageHeight;
        float f15 = (int) (f13 * 0.9d);
        float f16 = f12 < f14 ? (-f12) + f14 : 0.0f;
        if (f12 > f15) {
            f16 = (-f12) + f15;
        }
        Log.i("getFixYTrans", "trans=" + f12 + ",viewSize=" + f13 + ",contentSize=" + imageHeight + ",minTrans=" + f14 + ",maxTrans=" + f15 + ",tempFixYTrans=" + f16);
        if (fM123913a == 0.0f && f16 == 0.0f) {
            return;
        }
        touchImageView.f116359b.postTranslate(fM123913a, f16);
    }

    /* renamed from: H */
    public final void m123910H() {
        this.f116359b.getValues(this.f116366i);
        float[] fArr = this.f116366i;
        float f11 = fArr[2];
        float f12 = fArr[5];
        float fM123913a = m123913a(f11, this.f116373p, getImageWidth());
        float fM123913a2 = m123913a(f12, this.f116374q, getImageHeight());
        if (fM123913a == 0.0f && fM123913a2 == 0.0f) {
            return;
        }
        this.f116359b.postTranslate(fM123913a, fM123913a2);
    }

    /* renamed from: K */
    public void m123911K() {
        this.f116358a = 1.0f;
        m123915r();
    }

    /* renamed from: M */
    public final void m123912M() {
        Matrix matrix = this.f116359b;
        if (matrix == null || this.f116374q == 0 || this.f116373p == 0) {
            return;
        }
        matrix.getValues(this.f116366i);
        this.f116360c.setValues(this.f116366i);
        this.f116380w = this.f116378u;
        this.f116379v = this.f116377t;
        this.f116376s = this.f116374q;
        this.f116375r = this.f116373p;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i11) {
        this.f116359b.getValues(this.f116366i);
        float f11 = this.f116366i[2];
        if (getImageWidth() < this.f116373p) {
            return false;
        }
        if (f11 < -1.0f || i11 >= 0) {
            return (Math.abs(f11) + ((float) this.f116373p)) + 1.0f < getImageWidth() || i11 <= 0;
        }
        return false;
    }

    /* renamed from: g */
    public final PointF m123914g(float f11, float f12, boolean z11) {
        this.f116359b.getValues(this.f116366i);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f116366i;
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

    public float getCurrentZoom() {
        return this.f116358a;
    }

    public float getMaxZoom() {
        return this.f116363f;
    }

    public float getMinZoom() {
        return this.f116362e;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f116369l;
    }

    public int getScreenOrientation() {
        return this.f116373p - this.f116374q;
    }

    public RectF getZoomedRect() {
        if (this.f116369l == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF pointFM123914g = m123914g(0.0f, 0.0f, true);
        PointF pointFM123914g2 = m123914g(this.f116373p, this.f116374q, true);
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        return new RectF(pointFM123914g.x / intrinsicWidth, pointFM123914g.y / intrinsicHeight, pointFM123914g2.x / intrinsicWidth, pointFM123914g2.y / intrinsicHeight);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f116358a = bundle.getFloat("saveScale");
        float[] floatArray = bundle.getFloatArray("matrix");
        this.f116366i = floatArray;
        this.f116360c.setValues(floatArray);
        this.f116380w = bundle.getFloat("matchViewHeight");
        this.f116379v = bundle.getFloat("matchViewWidth");
        this.f116376s = bundle.getInt("viewHeight");
        this.f116375r = bundle.getInt("viewWidth");
        this.f116370m = bundle.getBoolean("imageRendered");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f116358a);
        bundle.putFloat("matchViewHeight", this.f116378u);
        bundle.putFloat("matchViewWidth", this.f116377t);
        bundle.putInt("viewWidth", this.f116373p);
        bundle.putInt("viewHeight", this.f116374q);
        this.f116359b.getValues(this.f116366i);
        bundle.putFloatArray("matrix", this.f116366i);
        bundle.putBoolean("imageRendered", this.f116370m);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m123916s(double d11, float f11, float f12, boolean z11) {
        float f13;
        float f14;
        float f15;
        if (z11) {
            f13 = this.f116356D ? this.f116364g : this.f116362e;
            if (this.f116357E) {
                f14 = this.f116365h;
            }
            float f16 = this.f116358a;
            f15 = (float) (f16 * d11);
            this.f116358a = f15;
            if (f15 <= f14) {
                this.f116358a = f14;
                d11 = f14 / f16;
            } else if (f15 < f13) {
                this.f116358a = f13;
                d11 = f13 / f16;
            }
            float f17 = (float) d11;
            this.f116359b.postScale(f17, f17, f11, f12);
            m123909E();
        }
        f13 = this.f116362e;
        f14 = this.f116363f;
        float f162 = this.f116358a;
        f15 = (float) (f162 * d11);
        this.f116358a = f15;
        if (f15 <= f14) {
        }
        float f172 = (float) d11;
        this.f116359b.postScale(f172, f172, f11, f12);
        m123909E();
    }

    public void setEnableSuperMax(boolean z11) {
        this.f116357E = z11;
    }

    public void setEnableSuperMin(boolean z11) {
        this.f116356D = z11;
    }

    public void setMaxZoom(float f11) {
        this.f116363f = f11;
        this.f116365h = f11 * 1.25f;
    }

    public void setMinZoom(float f11) {
        this.f116362e = f11;
        this.f116364g = f11 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f116383z = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(InterfaceC30550f interfaceC30550f) {
        this.f116354B = interfaceC30550f;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f116353A = onTouchListener;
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
        this.f116369l = scaleType;
        if (this.f116371n) {
            setZoom(this);
        }
    }

    public void setZoom(float f11) {
        m123918u(f11, 0.5f, 0.5f, this.f116369l);
    }

    /* renamed from: t */
    public void m123917t(float f11, float f12, float f13) {
        m123918u(f11, f12, f13, this.f116369l);
    }

    /* renamed from: u */
    public void m123918u(float f11, float f12, float f13, ImageView.ScaleType scaleType) {
        if (!this.f116371n) {
            this.f116372o = new C30553i(this, f11, f12, f13, scaleType);
            return;
        }
        if (scaleType != this.f116369l) {
            setScaleType(scaleType);
        }
        m123911K();
        m123916s(f11, this.f116373p / 2, this.f116374q / 2, true);
        this.f116359b.getValues(this.f116366i);
        this.f116366i[2] = -((f12 * getImageWidth()) - (this.f116373p * 0.5f));
        this.f116366i[5] = -((getImageHeight() * f13) - (this.f116374q * 0.5f));
        this.f116359b.setValues(this.f116366i);
        m123910H();
        setImageMatrix(this.f116359b);
    }

    public TouchImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116383z = null;
        this.f116353A = null;
        this.f116354B = null;
        this.f116355C = 0.0f;
        m123920w(context);
    }

    /* renamed from: A */
    public static void m123882A(TouchImageView touchImageView, Runnable runnable) {
        touchImageView.getClass();
        touchImageView.postOnAnimation(runnable);
    }

    /* renamed from: E */
    public final void m123909E() {
        m123910H();
        this.f116359b.getValues(this.f116366i);
        float imageWidth = getImageWidth();
        float f11 = this.f116373p;
        if (imageWidth < f11) {
            this.f116366i[2] = (f11 - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        float f12 = this.f116374q;
        if (imageHeight < f12) {
            this.f116366i[5] = (f12 - getImageHeight()) / 2.0f;
        }
        this.f116359b.setValues(this.f116366i);
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF pointFM123914g = m123914g(this.f116373p / 2, this.f116374q / 2, true);
        pointFM123914g.x /= intrinsicWidth;
        pointFM123914g.y /= intrinsicHeight;
        return pointFM123914g;
    }

    public PointF getScrollPositionCrossed() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f116359b.getValues(this.f116366i);
        float intrinsicWidth2 = getDrawable().getIntrinsicWidth();
        float intrinsicHeight2 = getDrawable().getIntrinsicHeight();
        float[] fArr = this.f116366i;
        PointF pointF = new PointF(Math.min(Math.max((((this.f116374q / 2) - fArr[5]) * intrinsicWidth2) / getImageHeight(), 0.0f), intrinsicWidth2), Math.min(Math.max((((this.f116373p / 2) - fArr[2]) * intrinsicHeight2) / getImageWidth(), 0.0f), intrinsicHeight2));
        pointF.x /= intrinsicWidth;
        pointF.y /= intrinsicHeight;
        return pointF;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m123912M();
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
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    intrinsicWidth = size;
                }
            } else {
                intrinsicWidth = Math.min(intrinsicWidth, size);
            }
            this.f116373p = intrinsicWidth;
            if (mode2 != Integer.MIN_VALUE) {
                if (mode2 != 0) {
                    intrinsicHeight = size2;
                }
            } else {
                intrinsicHeight = Math.min(intrinsicHeight, size2);
            }
            this.f116374q = intrinsicHeight;
            setMeasuredDimension(this.f116373p, intrinsicHeight);
            m123915r();
            return;
        }
        setMeasuredDimension(0, 0);
    }

    /* renamed from: r */
    public final void m123915r() {
        TouchImageView touchImageView;
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.f116359b != null && this.f116360c != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f11 = intrinsicWidth;
            float fMax = this.f116373p / f11;
            float f12 = intrinsicHeight;
            float f13 = this.f116374q / f12;
            int i11 = C30545a.f116385a[this.f116369l.ordinal()];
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
            float f14 = this.f116373p;
            float f15 = f14 - (fMax * f11);
            float f16 = this.f116374q;
            float f17 = f16 - (f13 * f12);
            this.f116377t = f14 - f15;
            this.f116378u = f16 - f17;
            if (this.f116358a == 1.0f && !this.f116370m) {
                this.f116359b.setScale(fMax, f13);
                this.f116359b.postTranslate(f15 / 2.0f, f17 / 2.0f);
                this.f116358a = 1.0f;
                touchImageView = this;
            } else {
                if (this.f116379v == 0.0f || this.f116380w == 0.0f) {
                    m123912M();
                }
                this.f116360c.getValues(this.f116366i);
                float[] fArr = this.f116366i;
                float f18 = this.f116377t / f11;
                float f19 = this.f116358a;
                fArr[0] = f18 * f19;
                fArr[4] = (this.f116378u / f12) * f19;
                float f21 = fArr[2];
                float f22 = fArr[5];
                this.f116355C = f22;
                m123919v(2, f21, this.f116379v * f19, getImageWidth(), this.f116375r, this.f116373p, intrinsicWidth);
                m123919v(5, f22, this.f116358a * this.f116380w, getImageHeight(), this.f116376s, this.f116374q, intrinsicHeight);
                touchImageView = this;
                touchImageView.f116359b.setValues(touchImageView.f116366i);
            }
            m123910H();
            setImageMatrix(touchImageView.f116359b);
        }
    }
}
