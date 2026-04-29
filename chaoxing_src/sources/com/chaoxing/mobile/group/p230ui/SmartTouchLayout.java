package com.chaoxing.mobile.group.p230ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SmartTouchLayout extends FrameLayout implements GestureDetector.OnGestureListener {

    /* renamed from: R */
    public static final int f53672R = 0;

    /* renamed from: S */
    public static final int f53673S = 1;

    /* renamed from: A */
    public ScaleGestureDetector f53674A;

    /* renamed from: B */
    public boolean f53675B;

    /* renamed from: C */
    public boolean f53676C;

    /* renamed from: D */
    public boolean f53677D;

    /* renamed from: E */
    public boolean f53678E;

    /* renamed from: F */
    public boolean f53679F;

    /* renamed from: G */
    public int f53680G;

    /* renamed from: H */
    public int f53681H;

    /* renamed from: I */
    public long f53682I;

    /* renamed from: J */
    public float f53683J;

    /* renamed from: K */
    public float f53684K;

    /* renamed from: L */
    public float f53685L;

    /* renamed from: M */
    public float f53686M;

    /* renamed from: N */
    public float f53687N;

    /* renamed from: O */
    public float f53688O;

    /* renamed from: P */
    public RunnableC15336d f53689P;

    /* renamed from: Q */
    public HandlerC15337e f53690Q;

    /* renamed from: a */
    public String f53691a;

    /* renamed from: b */
    public final float f53692b;

    /* renamed from: c */
    public final float f53693c;

    /* renamed from: d */
    public final int f53694d;

    /* renamed from: e */
    public int f53695e;

    /* renamed from: f */
    public int f53696f;

    /* renamed from: g */
    public int f53697g;

    /* renamed from: h */
    public boolean f53698h;

    /* renamed from: i */
    public int f53699i;

    /* renamed from: j */
    public int f53700j;

    /* renamed from: k */
    public int f53701k;

    /* renamed from: l */
    public int f53702l;

    /* renamed from: m */
    public int f53703m;

    /* renamed from: n */
    public int f53704n;

    /* renamed from: o */
    public float f53705o;

    /* renamed from: p */
    public EndViewScaleSide f53706p;

    /* renamed from: q */
    public int f53707q;

    /* renamed from: r */
    public int f53708r;

    /* renamed from: s */
    public float f53709s;

    /* renamed from: t */
    public float f53710t;

    /* renamed from: u */
    public float f53711u;

    /* renamed from: v */
    public float f53712v;

    /* renamed from: w */
    public boolean f53713w;

    /* renamed from: x */
    public InterfaceC15338f f53714x;

    /* renamed from: y */
    public GestureDetector f53715y;

    /* renamed from: z */
    public float f53716z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EndViewScaleSide {
        Width,
        Height
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$a */
    public class C15333a implements ValueAnimator.AnimatorUpdateListener {
        public C15333a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            if (SmartTouchLayout.this.f53712v < animation.getAnimatedFraction()) {
                ((ViewGroup) SmartTouchLayout.this.getParent()).setBackgroundColor(SmartTouchLayout.this.m59239x(animation.getAnimatedFraction()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$b */
    public class C15334b implements Animator.AnimatorListener {
        public C15334b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SmartTouchLayout.this.m59221E();
            SmartTouchLayout.this.m59240y();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$c */
    public class C15335c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C15335c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            float scaleFactor = detector.getScaleFactor();
            if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
                SmartTouchLayout.this.f53676C = true;
                SmartTouchLayout.m59213j(SmartTouchLayout.this, scaleFactor);
                if (SmartTouchLayout.this.f53716z < 0.7f) {
                    SmartTouchLayout.this.f53716z = 0.7f;
                }
                SmartTouchLayout smartTouchLayout = SmartTouchLayout.this;
                smartTouchLayout.setScaleX(smartTouchLayout.f53716z);
                SmartTouchLayout smartTouchLayout2 = SmartTouchLayout.this;
                smartTouchLayout2.setScaleY(smartTouchLayout2.f53716z);
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            super.onScaleEnd(detector);
            SmartTouchLayout.this.m59225I();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$e */
    public class HandlerC15337e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC15337e() {
        }

        public /* synthetic */ HandlerC15337e(SmartTouchLayout smartTouchLayout, C15333a c15333a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.arg1 == 1) {
                SmartTouchLayout smartTouchLayout = SmartTouchLayout.this;
                smartTouchLayout.m59223G(smartTouchLayout.f53709s, SmartTouchLayout.this.f53710t);
            } else {
                SmartTouchLayout smartTouchLayout2 = SmartTouchLayout.this;
                smartTouchLayout2.m59222F(smartTouchLayout2.f53709s, SmartTouchLayout.this.f53710t);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$f */
    public interface InterfaceC15338f {
        /* renamed from: a */
        void m59242a();

        /* renamed from: b */
        void m59243b();
    }

    public SmartTouchLayout(Context context) {
        super(context);
        this.f53691a = "Jagger--->";
        this.f53692b = 4.0f;
        this.f53693c = 0.7f;
        this.f53694d = 300;
        this.f53698h = false;
        this.f53712v = 1.0f;
        this.f53713w = false;
        C15333a c15333a = null;
        this.f53714x = null;
        this.f53716z = 1.0f;
        this.f53675B = false;
        this.f53676C = false;
        this.f53677D = false;
        this.f53678E = true;
        this.f53679F = true;
        this.f53680G = 0;
        this.f53681H = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f53682I = 0L;
        this.f53683J = 0.0f;
        this.f53684K = 0.0f;
        this.f53689P = new RunnableC15336d(this, c15333a);
        this.f53690Q = new HandlerC15337e(this, c15333a);
        m59218B(context, null, 0);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return false;
    }

    /* renamed from: s */
    public final void m59234s() {
        this.f53684K = 0.0f;
        animate().setDuration(200L).translationY(0.0f).start();
    }

    /* renamed from: t */
    public final void m59235t() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        float width = iArr[0] - (((this.f53716z * getWidth()) - this.f53696f) * (-1.0f));
        float height = iArr[1] - (((this.f53716z * getHeight()) - this.f53697g) * (-1.0f));
        if (iArr[0] > 0) {
            this.f53683J = (((1.0f - this.f53716z) * getWidth()) / 2.0f) * (-1.0f);
            m59238w(iArr[1], height);
            m59233r(this.f53683J, this.f53684K);
        } else if (width >= 0.0f) {
            m59238w(iArr[1], height);
            m59233r(this.f53683J, this.f53684K);
        } else {
            this.f53683J += Math.abs(width);
            m59238w(iArr[1], height);
            m59233r(this.f53683J, this.f53684K);
        }
    }

    /* renamed from: w */
    public final void m59238w(float top2, float bottomOffset) {
        if (top2 > 0.0f) {
            this.f53684K = (((1.0f - this.f53716z) * getHeight()) / 2.0f) * (-1.0f);
        } else if (bottomOffset < 0.0f) {
            this.f53684K += Math.abs(bottomOffset);
        }
    }

    /* renamed from: x */
    public int m59239x(float percent) {
        String lowerCase = Integer.toHexString((int) (Math.min(1.0f, Math.max(0.0f, percent)) * 255.0f)).toLowerCase();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("#");
        sb2.append(lowerCase.length() < 2 ? "0" : "");
        sb2.append(lowerCase);
        sb2.append("000000");
        return Color.parseColor(sb2.toString());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SmartTouchLayout$d */
    public class RunnableC15336d implements Runnable {
        public boolean isLongClick;
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ SmartTouchLayout this$0;
        public int touchCount;

        private RunnableC15336d(final SmartTouchLayout this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.touchCount = 0;
            this.isLongClick = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Message message = new Message();
            int i11 = this.touchCount;
            if (i11 == 0) {
                this.isLongClick = true;
            } else {
                message.arg1 = i11;
                this.this$0.f53690Q.sendMessage(message);
                this.touchCount = 0;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ RunnableC15336d(SmartTouchLayout smartTouchLayout, C15333a c15333a) {
            this(smartTouchLayout);
            this.nbsHandler = new NBSRunnableInspect();
        }
    }

    /* renamed from: j */
    public static /* synthetic */ float m59213j(SmartTouchLayout smartTouchLayout, float f11) {
        float f12 = smartTouchLayout.f53716z * f11;
        smartTouchLayout.f53716z = f12;
        return f12;
    }

    /* renamed from: A */
    public final int m59217A(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: C */
    public boolean m59219C() {
        return this.f53678E;
    }

    /* renamed from: D */
    public boolean m59220D() {
        return this.f53679F;
    }

    /* renamed from: E */
    public final void m59221E() {
        InterfaceC15338f interfaceC15338f = this.f53714x;
        if (interfaceC15338f != null) {
            interfaceC15338f.m59242a();
        }
    }

    /* renamed from: F */
    public final void m59222F(float clickX, float clickY) {
        float f11 = this.f53716z;
        if (f11 < 4.0f) {
            float f12 = f11 + 1.0f;
            this.f53716z = f12;
            if (f12 > 4.0f) {
                this.f53716z = 4.0f;
            }
        } else {
            this.f53716z = 1.0f;
        }
        this.f53676C = true;
        if (this.f53716z > 1.0f) {
            this.f53683J -= clickX - (getWidth() / 2.0f);
            this.f53684K -= clickY - (getHeight() / 2.0f);
            m59232q();
        } else {
            this.f53683J = 0.0f;
            this.f53684K = 0.0f;
            m59232q();
            this.f53676C = false;
        }
    }

    /* renamed from: G */
    public final void m59223G(float clickX, float clickY) {
        if (this.f53676C || this.f53677D) {
            return;
        }
        this.f53713w = false;
        m59229n();
    }

    /* renamed from: H */
    public final void m59224H() {
        this.f53716z = 1.0f;
        setScaleX(1.0f);
        setScaleY(this.f53716z);
        this.f53676C = false;
    }

    /* renamed from: I */
    public final void m59225I() {
        float f11 = this.f53716z;
        if (f11 <= 1.0f) {
            m59224H();
            this.f53676C = false;
        } else if (f11 > 4.0f) {
            m59227K();
        }
    }

    /* renamed from: J */
    public void m59226J(int w11, int h11, int left, int top2, EndViewScaleSide scaleSide) {
        this.f53699i = w11;
        this.f53700j = h11;
        this.f53701k = left;
        this.f53702l = top2;
        this.f53698h = true;
        this.f53706p = scaleSide;
    }

    /* renamed from: K */
    public final void m59227K() {
        this.f53716z = 4.0f;
        setScaleX(4.0f);
        setScaleY(this.f53716z);
    }

    /* renamed from: L */
    public final void m59228L() {
        this.f53674A = new ScaleGestureDetector(getContext(), new C15335c());
    }

    /* renamed from: o */
    public final void m59230o(float deltaX, float deltaY) {
        if (Math.abs(this.f53711u) < this.f53707q / 4) {
            float fAbs = 1.0f - (Math.abs(this.f53711u) / this.f53707q);
            this.f53712v = 1.0f - (Math.abs(deltaY) / (this.f53707q / 2));
            setScaleX(fAbs);
            setScaleY(fAbs);
            ((ViewGroup) getParent()).setBackgroundColor(m59239x(this.f53712v));
        }
        setTranslationX(deltaX);
        setTranslationY(deltaY);
        this.f53675B = true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        if (!this.f53676C || this.f53677D || e12 == null || e22 == null) {
            return true;
        }
        this.f53683J -= e12.getX() - e22.getX();
        this.f53684K -= e12.getY() - e22.getY();
        setTranslationX(this.f53683J);
        setTranslationY(this.f53684K);
        return true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        boolean z11 = this.f53679F;
        if (!z11 && !this.f53678E) {
            return true;
        }
        if (z11) {
            this.f53674A.onTouchEvent(event);
        }
        if (!this.f53674A.isInProgress()) {
            this.f53715y.onTouchEvent(event);
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    m59237v(event.getRawX(), event.getRawY());
                } else if (action == 2) {
                    this.f53713w = false;
                    float rawX = event.getRawX() - this.f53709s;
                    this.f53711u = event.getRawY() - this.f53710t;
                    if (this.f53676C) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        if (!this.f53677D) {
                            if (this.f53675B || this.f53711u >= 0.0f) {
                                m59230o(rawX, this.f53711u);
                            }
                        }
                    }
                    if (Math.abs(rawX) <= Math.abs(this.f53711u)) {
                        float f11 = this.f53711u;
                        if (f11 >= 0.0f && this.f53678E && !this.f53676C && !this.f53677D && f11 > 200.0f) {
                            this.f53713w = true;
                        }
                    }
                } else if (action != 3) {
                    if (action == 6 || action == 261 || action == 262) {
                        this.f53677D = true;
                    }
                }
                if (this.f53713w) {
                    this.f53713w = false;
                    m59229n();
                } else if (this.f53676C) {
                    m59235t();
                } else {
                    m59231p();
                }
                this.f53675B = false;
                this.f53677D = false;
            } else {
                this.f53709s = event.getRawX();
                this.f53710t = event.getRawY();
            }
        }
        return true;
    }

    public void setEventListener(InterfaceC15338f eventListener) {
        this.f53714x = eventListener;
    }

    public void setMoveExitEnable(boolean moveExitEnable) {
        this.f53678E = moveExitEnable;
    }

    public void setZoomEnable(boolean zoomEnable) {
        this.f53679F = zoomEnable;
    }

    /* renamed from: u */
    public final void m59236u(MotionEvent ev2) {
        RunnableC15336d runnableC15336d = this.f53689P;
        if (runnableC15336d.touchCount == 0) {
            postDelayed(runnableC15336d, 300L);
        }
    }

    /* renamed from: v */
    public final void m59237v(float clickX, float clickY) {
        RunnableC15336d runnableC15336d = this.f53689P;
        if (runnableC15336d.isLongClick) {
            runnableC15336d.isLongClick = false;
            return;
        }
        int i11 = runnableC15336d.touchCount + 1;
        runnableC15336d.touchCount = i11;
        if (i11 == 1) {
            this.f53685L = clickX;
            this.f53686M = clickY;
            return;
        }
        if (i11 != 2) {
            runnableC15336d.touchCount = 0;
            return;
        }
        this.f53687N = clickX;
        this.f53688O = clickY;
        float fAbs = Math.abs(this.f53685L - clickX);
        float fAbs2 = Math.abs(this.f53686M - this.f53688O);
        if (fAbs >= 60.0f || fAbs2 >= 60.0f) {
            this.f53689P.touchCount = 1;
        }
    }

    /* renamed from: y */
    public final void m59240y() {
        InterfaceC15338f interfaceC15338f = this.f53714x;
        if (interfaceC15338f != null) {
            interfaceC15338f.m59243b();
        }
        ((Activity) getContext()).finish();
        ((Activity) getContext()).overridePendingTransition(0, 0);
    }

    /* renamed from: z */
    public final int m59241z(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: B */
    public final void m59218B(Context context, AttributeSet attrs, int defStyleAttr) {
        this.f53707q = m59241z(context);
        this.f53708r = m59217A(context);
        this.f53715y = new GestureDetector(context, this);
        this.f53706p = EndViewScaleSide.Width;
        m59228L();
    }

    /* renamed from: n */
    public final void m59229n() {
        animate().setDuration(200L).scaleX(this.f53705o).scaleY(this.f53705o).translationX(this.f53703m).translationY(this.f53704n).alpha(30.0f).setListener(new C15334b()).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        int i11;
        int action = ev2.getAction();
        if (action == 2 && this.f53680G == 1) {
            return true;
        }
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    float fAbs = Math.abs(ev2.getRawX() - this.f53709s);
                    float fAbs2 = Math.abs(ev2.getRawY() - this.f53710t);
                    int i12 = this.f53681H;
                    if (fAbs2 > i12 || fAbs > i12) {
                        this.f53680G = 1;
                    }
                }
            } else {
                this.f53680G = 0;
            }
        } else {
            m59236u(ev2);
            this.f53709s = ev2.getRawX();
            this.f53710t = ev2.getRawY();
            if (!this.f53676C && !this.f53675B) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            this.f53680G = i11;
        }
        if (this.f53680G != 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.f53695e = left;
        this.f53696f = right;
        this.f53697g = bottom;
        if (!this.f53698h) {
            this.f53701k = (this.f53708r / 2) - (this.f53699i / 2);
            this.f53702l = this.f53707q;
        }
        int i11 = this.f53701k - left;
        this.f53703m = i11;
        this.f53704n = this.f53702l - top2;
        this.f53703m = (int) (i11 - (((1.0f - this.f53705o) * getWidth()) / 2.0f));
        this.f53704n = (int) (this.f53704n - (((1.0f - this.f53705o) * getHeight()) / 2.0f));
        this.f53703m = (int) (this.f53703m - (((this.f53705o * getWidth()) - this.f53699i) / 2.0f));
        this.f53704n = (int) (this.f53704n - (((this.f53705o * getHeight()) - this.f53700j) / 2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ((ViewGroup) getParent()).setBackgroundColor(m59239x(100.0f));
        if (!this.f53698h) {
            this.f53699i = (int) (getMeasuredWidth() * 0.7d);
            this.f53700j = (int) (getMeasuredHeight() * 0.7d);
        }
        if (this.f53706p == EndViewScaleSide.Width) {
            this.f53705o = (this.f53699i * 1.0f) / getMeasuredWidth();
        } else {
            this.f53705o = (this.f53700j * 1.0f) / getMeasuredHeight();
        }
    }

    /* renamed from: p */
    public final void m59231p() {
        animate().setDuration(200L).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setUpdateListener(new C15333a()).start();
    }

    /* renamed from: q */
    public final void m59232q() {
        animate().setDuration(200L).scaleX(this.f53716z).scaleY(this.f53716z).translationX(this.f53683J).translationY(this.f53684K).start();
    }

    /* renamed from: r */
    public final void m59233r(float deltaX, float deltaY) {
        animate().setDuration(200L).translationX(deltaX).translationY(deltaY).start();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    public SmartTouchLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f53691a = "Jagger--->";
        this.f53692b = 4.0f;
        this.f53693c = 0.7f;
        this.f53694d = 300;
        this.f53698h = false;
        this.f53712v = 1.0f;
        this.f53713w = false;
        C15333a c15333a = null;
        this.f53714x = null;
        this.f53716z = 1.0f;
        this.f53675B = false;
        this.f53676C = false;
        this.f53677D = false;
        this.f53678E = true;
        this.f53679F = true;
        this.f53680G = 0;
        this.f53681H = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f53682I = 0L;
        this.f53683J = 0.0f;
        this.f53684K = 0.0f;
        this.f53689P = new RunnableC15336d(this, c15333a);
        this.f53690Q = new HandlerC15337e(this, c15333a);
        m59218B(context, attrs, 0);
    }

    public SmartTouchLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f53691a = "Jagger--->";
        this.f53692b = 4.0f;
        this.f53693c = 0.7f;
        this.f53694d = 300;
        this.f53698h = false;
        this.f53712v = 1.0f;
        this.f53713w = false;
        C15333a c15333a = null;
        this.f53714x = null;
        this.f53716z = 1.0f;
        this.f53675B = false;
        this.f53676C = false;
        this.f53677D = false;
        this.f53678E = true;
        this.f53679F = true;
        this.f53680G = 0;
        this.f53681H = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f53682I = 0L;
        this.f53683J = 0.0f;
        this.f53684K = 0.0f;
        this.f53689P = new RunnableC15336d(this, c15333a);
        this.f53690Q = new HandlerC15337e(this, c15333a);
        m59218B(context, attrs, defStyleAttr);
    }
}
