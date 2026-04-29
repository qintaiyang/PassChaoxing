package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.github.chrisbanes.photoview.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewOnTouchListenerC26182l implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: F */
    public static float f100774F = 3.0f;

    /* renamed from: G */
    public static float f100775G = 1.75f;

    /* renamed from: H */
    public static float f100776H = 1.0f;

    /* renamed from: I */
    public static int f100777I = 200;

    /* renamed from: J */
    public static final int f100778J = -1;

    /* renamed from: K */
    public static final int f100779K = 0;

    /* renamed from: L */
    public static final int f100780L = 1;

    /* renamed from: M */
    public static final int f100781M = 2;

    /* renamed from: N */
    public static final int f100782N = -1;

    /* renamed from: O */
    public static final int f100783O = 0;

    /* renamed from: P */
    public static final int f100784P = 1;

    /* renamed from: Q */
    public static final int f100785Q = 2;

    /* renamed from: R */
    public static int f100786R = 1;

    /* renamed from: B */
    public float f100788B;

    /* renamed from: h */
    public ImageView f100799h;

    /* renamed from: i */
    public GestureDetector f100800i;

    /* renamed from: j */
    public C26173c f100801j;

    /* renamed from: p */
    public InterfaceC26175e f100807p;

    /* renamed from: q */
    public InterfaceC26177g f100808q;

    /* renamed from: r */
    public InterfaceC26176f f100809r;

    /* renamed from: s */
    public InterfaceC26181k f100810s;

    /* renamed from: t */
    public View.OnClickListener f100811t;

    /* renamed from: u */
    public View.OnLongClickListener f100812u;

    /* renamed from: v */
    public InterfaceC26178h f100813v;

    /* renamed from: w */
    public InterfaceC26179i f100814w;

    /* renamed from: x */
    public InterfaceC26180j f100815x;

    /* renamed from: y */
    public f f100816y;

    /* renamed from: a */
    public Interpolator f100792a = new AccelerateDecelerateInterpolator();

    /* renamed from: b */
    public int f100793b = f100777I;

    /* renamed from: c */
    public float f100794c = f100776H;

    /* renamed from: d */
    public float f100795d = f100775G;

    /* renamed from: e */
    public float f100796e = f100774F;

    /* renamed from: f */
    public boolean f100797f = true;

    /* renamed from: g */
    public boolean f100798g = false;

    /* renamed from: k */
    public final Matrix f100802k = new Matrix();

    /* renamed from: l */
    public final Matrix f100803l = new Matrix();

    /* renamed from: m */
    public final Matrix f100804m = new Matrix();

    /* renamed from: n */
    public final RectF f100805n = new RectF();

    /* renamed from: o */
    public final float[] f100806o = new float[9];

    /* renamed from: z */
    public int f100817z = 2;

    /* renamed from: A */
    public int f100787A = 2;

    /* renamed from: C */
    public boolean f100789C = true;

    /* renamed from: D */
    public ImageView.ScaleType f100790D = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: E */
    public InterfaceC26174d f100791E = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.github.chrisbanes.photoview.l$a */
    public class a implements InterfaceC26174d {
        public a() {
        }

        @Override // com.github.chrisbanes.photoview.InterfaceC26174d
        /* renamed from: a */
        public void mo107309a(float f11, float f12) {
            if (ViewOnTouchListenerC26182l.this.f100801j.m107306e()) {
                return;
            }
            if (ViewOnTouchListenerC26182l.this.f100815x != null) {
                ViewOnTouchListenerC26182l.this.f100815x.m107316a(f11, f12);
            }
            ViewOnTouchListenerC26182l.this.f100804m.postTranslate(f11, f12);
            ViewOnTouchListenerC26182l.this.m107345B();
            ViewParent parent = ViewOnTouchListenerC26182l.this.f100799h.getParent();
            if (!ViewOnTouchListenerC26182l.this.f100797f || ViewOnTouchListenerC26182l.this.f100801j.m107306e() || ViewOnTouchListenerC26182l.this.f100798g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((ViewOnTouchListenerC26182l.this.f100817z == 2 || ((ViewOnTouchListenerC26182l.this.f100817z == 0 && f11 >= 1.0f) || ((ViewOnTouchListenerC26182l.this.f100817z == 1 && f11 <= -1.0f) || ((ViewOnTouchListenerC26182l.this.f100787A == 0 && f12 >= 1.0f) || (ViewOnTouchListenerC26182l.this.f100787A == 1 && f12 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // com.github.chrisbanes.photoview.InterfaceC26174d
        /* renamed from: b */
        public void mo107310b(float f11, float f12, float f13, float f14) {
            ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = ViewOnTouchListenerC26182l.this;
            viewOnTouchListenerC26182l.f100816y = viewOnTouchListenerC26182l.new f(viewOnTouchListenerC26182l.f100799h.getContext());
            f fVar = ViewOnTouchListenerC26182l.this.f100816y;
            ViewOnTouchListenerC26182l viewOnTouchListenerC26182l2 = ViewOnTouchListenerC26182l.this;
            int iM107353J = viewOnTouchListenerC26182l2.m107353J(viewOnTouchListenerC26182l2.f100799h);
            ViewOnTouchListenerC26182l viewOnTouchListenerC26182l3 = ViewOnTouchListenerC26182l.this;
            fVar.fling(iM107353J, viewOnTouchListenerC26182l3.m107352I(viewOnTouchListenerC26182l3.f100799h), (int) f13, (int) f14);
            ViewOnTouchListenerC26182l.this.f100799h.post(ViewOnTouchListenerC26182l.this.f100816y);
        }

        @Override // com.github.chrisbanes.photoview.InterfaceC26174d
        /* renamed from: c */
        public void mo107311c(float f11, float f12, float f13) {
            if (ViewOnTouchListenerC26182l.this.m107357N() < ViewOnTouchListenerC26182l.this.f100796e || f11 < 1.0f) {
                if (ViewOnTouchListenerC26182l.this.f100813v != null) {
                    ViewOnTouchListenerC26182l.this.f100813v.m107315a(f11, f12, f13);
                }
                ViewOnTouchListenerC26182l.this.f100804m.postScale(f11, f11, f12, f13);
                ViewOnTouchListenerC26182l.this.m107345B();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.github.chrisbanes.photoview.l$b */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (ViewOnTouchListenerC26182l.this.f100814w == null || ViewOnTouchListenerC26182l.this.m107357N() > ViewOnTouchListenerC26182l.f100776H || motionEvent.getPointerCount() > ViewOnTouchListenerC26182l.f100786R || motionEvent2.getPointerCount() > ViewOnTouchListenerC26182l.f100786R) {
                return false;
            }
            return ViewOnTouchListenerC26182l.this.f100814w.onFling(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC26182l.this.f100812u != null) {
                ViewOnTouchListenerC26182l.this.f100812u.onLongClick(ViewOnTouchListenerC26182l.this.f100799h);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.github.chrisbanes.photoview.l$c */
    public class c implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM107357N = ViewOnTouchListenerC26182l.this.m107357N();
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (fM107357N < ViewOnTouchListenerC26182l.this.m107355L()) {
                    ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = ViewOnTouchListenerC26182l.this;
                    viewOnTouchListenerC26182l.m107384o0(viewOnTouchListenerC26182l.m107355L(), x11, y11, true);
                } else if (fM107357N < ViewOnTouchListenerC26182l.this.m107355L() || fM107357N >= ViewOnTouchListenerC26182l.this.m107354K()) {
                    ViewOnTouchListenerC26182l viewOnTouchListenerC26182l2 = ViewOnTouchListenerC26182l.this;
                    viewOnTouchListenerC26182l2.m107384o0(viewOnTouchListenerC26182l2.m107356M(), x11, y11, true);
                } else {
                    ViewOnTouchListenerC26182l viewOnTouchListenerC26182l3 = ViewOnTouchListenerC26182l.this;
                    viewOnTouchListenerC26182l3.m107384o0(viewOnTouchListenerC26182l3.m107354K(), x11, y11, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (ViewOnTouchListenerC26182l.this.f100811t != null) {
                ViewOnTouchListenerC26182l.this.f100811t.onClick(ViewOnTouchListenerC26182l.this.f100799h);
            }
            RectF rectFM107348E = ViewOnTouchListenerC26182l.this.m107348E();
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            if (ViewOnTouchListenerC26182l.this.f100810s != null) {
                ViewOnTouchListenerC26182l.this.f100810s.m107317e(ViewOnTouchListenerC26182l.this.f100799h, x11, y11);
            }
            if (rectFM107348E == null) {
                return false;
            }
            if (!rectFM107348E.contains(x11, y11)) {
                if (ViewOnTouchListenerC26182l.this.f100809r == null) {
                    return false;
                }
                ViewOnTouchListenerC26182l.this.f100809r.m107313a(ViewOnTouchListenerC26182l.this.f100799h);
                return false;
            }
            float fWidth = (x11 - rectFM107348E.left) / rectFM107348E.width();
            float fHeight = (y11 - rectFM107348E.top) / rectFM107348E.height();
            if (ViewOnTouchListenerC26182l.this.f100808q == null) {
                return true;
            }
            ViewOnTouchListenerC26182l.this.f100808q.m107314a(ViewOnTouchListenerC26182l.this.f100799h, fWidth, fHeight);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.github.chrisbanes.photoview.l$e */
    public class e implements Runnable {
        private final float mFocalX;
        private final float mFocalY;
        private final float mZoomEnd;
        private final float mZoomStart;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final long mStartTime = System.currentTimeMillis();

        public e(float f11, float f12, float f13, float f14) {
            this.mFocalX = f13;
            this.mFocalY = f14;
            this.mZoomStart = f11;
            this.mZoomEnd = f12;
        }

        private float interpolate() {
            return ViewOnTouchListenerC26182l.this.f100792a.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.mStartTime) * 1.0f) / ViewOnTouchListenerC26182l.this.f100793b));
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            float fInterpolate = interpolate();
            float f11 = this.mZoomStart;
            ViewOnTouchListenerC26182l.this.f100791E.mo107311c((f11 + ((this.mZoomEnd - f11) * fInterpolate)) / ViewOnTouchListenerC26182l.this.m107357N(), this.mFocalX, this.mFocalY);
            if (fInterpolate < 1.0f) {
                C26172b.m107300a(ViewOnTouchListenerC26182l.this.f100799h, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.github.chrisbanes.photoview.l$f */
    public class f implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final OverScroller mScroller;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f(Context context) {
            this.mScroller = new OverScroller(context);
        }

        public void cancelFling() {
            this.mScroller.forceFinished(true);
        }

        public void fling(int i11, int i12, int i13, int i14) {
            int i15;
            int iRound;
            int i16;
            int iRound2;
            RectF rectFM107348E = ViewOnTouchListenerC26182l.this.m107348E();
            if (rectFM107348E == null) {
                return;
            }
            int iRound3 = Math.round(-rectFM107348E.left);
            float f11 = i11;
            if (f11 < rectFM107348E.width()) {
                iRound = Math.round(rectFM107348E.width() - f11);
                i15 = 0;
            } else {
                i15 = iRound3;
                iRound = i15;
            }
            int iRound4 = Math.round(-rectFM107348E.top);
            float f12 = i12;
            if (f12 < rectFM107348E.height()) {
                iRound2 = Math.round(rectFM107348E.height() - f12);
                i16 = 0;
            } else {
                i16 = iRound4;
                iRound2 = i16;
            }
            this.mCurrentX = iRound3;
            this.mCurrentY = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.fling(iRound3, iRound4, i13, i14, i15, iRound, i16, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mScroller.isFinished()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.mScroller.computeScrollOffset()) {
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                ViewOnTouchListenerC26182l.this.f100804m.postTranslate(this.mCurrentX - currX, this.mCurrentY - currY);
                ViewOnTouchListenerC26182l.this.m107345B();
                this.mCurrentX = currX;
                this.mCurrentY = currY;
                C26172b.m107300a(ViewOnTouchListenerC26182l.this.f100799h, this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: n0 */
    public void m107383n0(float f11) {
        m107385p0(f11, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.github.chrisbanes.photoview.l$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f100821a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f100821a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100821a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f100821a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f100821a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: A */
    public final void m107344A() {
        f fVar = this.f100816y;
        if (fVar != null) {
            fVar.cancelFling();
            this.f100816y = null;
        }
    }

    /* renamed from: F */
    public final RectF m107349F(Matrix matrix) {
        if (this.f100799h.getDrawable() == null) {
            return null;
        }
        this.f100805n.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.f100805n);
        return this.f100805n;
    }

    /* renamed from: G */
    public final Matrix m107350G() {
        this.f100803l.set(this.f100802k);
        this.f100803l.postConcat(this.f100804m);
        return this.f100803l;
    }

    /* renamed from: H */
    public Matrix m107351H() {
        return this.f100803l;
    }

    /* renamed from: K */
    public float m107354K() {
        return this.f100796e;
    }

    /* renamed from: L */
    public float m107355L() {
        return this.f100795d;
    }

    /* renamed from: M */
    public float m107356M() {
        return this.f100794c;
    }

    /* renamed from: N */
    public float m107357N() {
        return (float) Math.sqrt(((float) Math.pow(m107360Q(this.f100804m, 0), 2.0d)) + ((float) Math.pow(m107360Q(this.f100804m, 3), 2.0d)));
    }

    /* renamed from: O */
    public ImageView.ScaleType m107358O() {
        return this.f100790D;
    }

    /* renamed from: P */
    public void m107359P(Matrix matrix) {
        matrix.set(this.f100804m);
    }

    /* renamed from: Q */
    public final float m107360Q(Matrix matrix, int i11) {
        matrix.getValues(this.f100806o);
        return this.f100806o[i11];
    }

    @Deprecated
    /* renamed from: R */
    public boolean m107361R() {
        return this.f100789C;
    }

    /* renamed from: S */
    public boolean m107362S() {
        return this.f100789C;
    }

    /* renamed from: T */
    public final void m107363T() {
        this.f100804m.reset();
        m107381l0(this.f100788B);
        m107367X(m107350G());
        m107346C();
    }

    /* renamed from: U */
    public void m107364U(boolean z11) {
        this.f100797f = z11;
    }

    /* renamed from: V */
    public void m107365V(float f11) {
        this.f100788B = f11 % 360.0f;
        m107391v0();
        m107381l0(this.f100788B);
        m107345B();
    }

    /* renamed from: W */
    public boolean m107366W(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (this.f100799h.getDrawable() == null) {
            return false;
        }
        this.f100804m.set(matrix);
        m107345B();
        return true;
    }

    /* renamed from: X */
    public final void m107367X(Matrix matrix) {
        RectF rectFM107349F;
        this.f100799h.setImageMatrix(matrix);
        if (this.f100807p == null || (rectFM107349F = m107349F(matrix)) == null) {
            return;
        }
        this.f100807p.m107312a(rectFM107349F);
    }

    /* renamed from: Y */
    public void m107368Y(float f11) {
        C26183m.m107393a(this.f100794c, this.f100795d, f11);
        this.f100796e = f11;
    }

    /* renamed from: Z */
    public void m107369Z(float f11) {
        C26183m.m107393a(this.f100794c, f11, this.f100796e);
        this.f100795d = f11;
    }

    /* renamed from: a0 */
    public void m107370a0(float f11) {
        C26183m.m107393a(f11, this.f100795d, this.f100796e);
        this.f100794c = f11;
    }

    /* renamed from: b0 */
    public void m107371b0(View.OnClickListener onClickListener) {
        this.f100811t = onClickListener;
    }

    /* renamed from: c0 */
    public void m107372c0(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f100800i.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: d0 */
    public void m107373d0(View.OnLongClickListener onLongClickListener) {
        this.f100812u = onLongClickListener;
    }

    /* renamed from: e0 */
    public void m107374e0(InterfaceC26175e interfaceC26175e) {
        this.f100807p = interfaceC26175e;
    }

    /* renamed from: f0 */
    public void m107375f0(InterfaceC26176f interfaceC26176f) {
        this.f100809r = interfaceC26176f;
    }

    /* renamed from: g0 */
    public void m107376g0(InterfaceC26177g interfaceC26177g) {
        this.f100808q = interfaceC26177g;
    }

    /* renamed from: h0 */
    public void m107377h0(InterfaceC26178h interfaceC26178h) {
        this.f100813v = interfaceC26178h;
    }

    /* renamed from: i0 */
    public void m107378i0(InterfaceC26179i interfaceC26179i) {
        this.f100814w = interfaceC26179i;
    }

    /* renamed from: j0 */
    public void m107379j0(InterfaceC26180j interfaceC26180j) {
        this.f100815x = interfaceC26180j;
    }

    /* renamed from: k0 */
    public void m107380k0(InterfaceC26181k interfaceC26181k) {
        this.f100810s = interfaceC26181k;
    }

    /* renamed from: l0 */
    public void m107381l0(float f11) {
        this.f100804m.postRotate(f11 % 360.0f);
        m107345B();
    }

    /* renamed from: m0 */
    public void m107382m0(float f11) {
        this.f100804m.setRotate(f11 % 360.0f);
        m107345B();
    }

    /* renamed from: o0 */
    public void m107384o0(float f11, float f12, float f13, boolean z11) {
        if (f11 < this.f100794c || f11 > this.f100796e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z11) {
            this.f100799h.post(new e(m107357N(), f11, f12, f13));
        } else {
            this.f100804m.setScale(f11, f11, f12, f13);
            m107345B();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i11 == i15 && i12 == i16 && i13 == i17 && i14 == i18) {
            return;
        }
        m107392w0(this.f100799h.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z11;
        C26173c c26173c;
        GestureDetector gestureDetector;
        RectF rectFM107348E;
        boolean z12 = false;
        if (!this.f100789C || !C26183m.m107395c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (m107357N() < this.f100794c) {
                    RectF rectFM107348E2 = m107348E();
                    if (rectFM107348E2 != null) {
                        view.post(new e(m107357N(), this.f100794c, rectFM107348E2.centerX(), rectFM107348E2.centerY()));
                        z11 = true;
                    }
                } else if (m107357N() > this.f100796e && (rectFM107348E = m107348E()) != null) {
                    view.post(new e(m107357N(), this.f100796e, rectFM107348E.centerX(), rectFM107348E.centerY()));
                    z11 = true;
                }
            }
            c26173c = this.f100801j;
            if (c26173c != null) {
                boolean zM107306e = c26173c.m107306e();
                boolean zM107305d = this.f100801j.m107305d();
                boolean zM107307f = this.f100801j.m107307f(motionEvent);
                boolean z13 = (zM107306e || this.f100801j.m107306e()) ? false : true;
                boolean z14 = (zM107305d || this.f100801j.m107305d()) ? false : true;
                if (z13 && z14) {
                    z12 = true;
                }
                this.f100798g = z12;
                z11 = zM107307f;
            }
            gestureDetector = this.f100800i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z11;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        m107344A();
        z11 = false;
        c26173c = this.f100801j;
        if (c26173c != null) {
        }
        gestureDetector = this.f100800i;
        if (gestureDetector == null) {
        }
        return z11;
    }

    /* renamed from: p0 */
    public void m107385p0(float f11, boolean z11) {
        m107384o0(f11, this.f100799h.getRight() / 2, this.f100799h.getBottom() / 2, z11);
    }

    /* renamed from: s0 */
    public void m107388s0(Interpolator interpolator) {
        this.f100792a = interpolator;
    }

    /* renamed from: t0 */
    public void m107389t0(int i11) {
        this.f100793b = i11;
    }

    /* renamed from: u0 */
    public void m107390u0(boolean z11) {
        this.f100789C = z11;
        m107391v0();
    }

    /* renamed from: v0 */
    public void m107391v0() {
        if (this.f100789C) {
            m107392w0(this.f100799h.getDrawable());
        } else {
            m107363T();
        }
    }

    /* renamed from: w0 */
    public final void m107392w0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fM107353J = m107353J(this.f100799h);
        float fM107352I = m107352I(this.f100799h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f100802k.reset();
        float f11 = intrinsicWidth;
        float f12 = fM107353J / f11;
        float f13 = intrinsicHeight;
        float f14 = fM107352I / f13;
        ImageView.ScaleType scaleType = this.f100790D;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f100802k.postTranslate((fM107353J - f11) / 2.0f, (fM107352I - f13) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f12, f14);
            this.f100802k.postScale(fMax, fMax);
            this.f100802k.postTranslate((fM107353J - (f11 * fMax)) / 2.0f, (fM107352I - (f13 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f12, f14));
            this.f100802k.postScale(fMin, fMin);
            this.f100802k.postTranslate((fM107353J - (f11 * fMin)) / 2.0f, (fM107352I - (f13 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f11, f13);
            RectF rectF2 = new RectF(0.0f, 0.0f, fM107353J, fM107352I);
            if (((int) this.f100788B) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f13, f11);
            }
            int i11 = d.f100821a[this.f100790D.ordinal()];
            if (i11 == 1) {
                this.f100802k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i11 == 2) {
                this.f100802k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i11 == 3) {
                this.f100802k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i11 == 4) {
                this.f100802k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        m107363T();
    }

    public ViewOnTouchListenerC26182l(ImageView imageView) {
        this.f100799h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f100788B = 0.0f;
        this.f100801j = new C26173c(imageView.getContext(), this.f100791E);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.f100800i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    /* renamed from: B */
    public final void m107345B() {
        if (m107346C()) {
            m107367X(m107350G());
        }
    }

    /* renamed from: C */
    public final boolean m107346C() {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        RectF rectFM107349F = m107349F(m107350G());
        if (rectFM107349F == null) {
            return false;
        }
        float fHeight = rectFM107349F.height();
        float fWidth = rectFM107349F.width();
        float fM107352I = m107352I(this.f100799h);
        float f16 = 0.0f;
        if (fHeight <= fM107352I) {
            int i11 = d.f100821a[this.f100790D.ordinal()];
            if (i11 != 2) {
                if (i11 != 3) {
                    f14 = (fM107352I - fHeight) / 2.0f;
                    f15 = rectFM107349F.top;
                } else {
                    f14 = fM107352I - fHeight;
                    f15 = rectFM107349F.top;
                }
                f11 = f14 - f15;
            } else {
                f11 = -rectFM107349F.top;
            }
            this.f100787A = 2;
        } else {
            float f17 = rectFM107349F.top;
            if (f17 > 0.0f) {
                this.f100787A = 0;
                f11 = -f17;
            } else {
                float f18 = rectFM107349F.bottom;
                if (f18 < fM107352I) {
                    this.f100787A = 1;
                    f11 = fM107352I - f18;
                } else {
                    this.f100787A = -1;
                    f11 = 0.0f;
                }
            }
        }
        float fM107353J = m107353J(this.f100799h);
        if (fWidth <= fM107353J) {
            int i12 = d.f100821a[this.f100790D.ordinal()];
            if (i12 != 2) {
                if (i12 != 3) {
                    f12 = (fM107353J - fWidth) / 2.0f;
                    f13 = rectFM107349F.left;
                } else {
                    f12 = fM107353J - fWidth;
                    f13 = rectFM107349F.left;
                }
                f16 = f12 - f13;
            } else {
                f16 = -rectFM107349F.left;
            }
            this.f100817z = 2;
        } else {
            float f19 = rectFM107349F.left;
            if (f19 > 0.0f) {
                this.f100817z = 0;
                f16 = -f19;
            } else {
                float f21 = rectFM107349F.right;
                if (f21 < fM107353J) {
                    f16 = fM107353J - f21;
                    this.f100817z = 1;
                } else {
                    this.f100817z = -1;
                }
            }
        }
        this.f100804m.postTranslate(f16, f11);
        return true;
    }

    /* renamed from: D */
    public void m107347D(Matrix matrix) {
        matrix.set(m107350G());
    }

    /* renamed from: E */
    public RectF m107348E() {
        m107346C();
        return m107349F(m107350G());
    }

    /* renamed from: I */
    public final int m107352I(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: J */
    public final int m107353J(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: q0 */
    public void m107386q0(float f11, float f12, float f13) {
        C26183m.m107393a(f11, f12, f13);
        this.f100794c = f11;
        this.f100795d = f12;
        this.f100796e = f13;
    }

    /* renamed from: r0 */
    public void m107387r0(ImageView.ScaleType scaleType) {
        if (C26183m.m107396d(scaleType) && scaleType != this.f100790D) {
            this.f100790D = scaleType;
            m107391v0();
        }
    }
}
