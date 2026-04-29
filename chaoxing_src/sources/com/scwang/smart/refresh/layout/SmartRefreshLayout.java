package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32697a;
import e20.InterfaceC32698b;
import e20.InterfaceC32699c;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32952a;
import f20.C32953b;
import i20.C33819l;
import i20.InterfaceC33809b;
import i20.InterfaceC33810c;
import i20.InterfaceC33811d;
import i20.InterfaceC33812e;
import i20.InterfaceC33813f;
import i20.InterfaceC33814g;
import i20.InterfaceC33815h;
import i20.InterfaceC33816i;
import i20.InterfaceC33818k;
import k20.InterpolatorC35245b;
import l20.C37309a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"RestrictedApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SmartRefreshLayout extends ViewGroup implements InterfaceC32703g, NestedScrollingParent {

    /* renamed from: E1 */
    public static InterfaceC33809b f114421E1;

    /* renamed from: F1 */
    public static InterfaceC33810c f114422F1;

    /* renamed from: G1 */
    public static InterfaceC33811d f114423G1;

    /* renamed from: H1 */
    public static ViewGroup.MarginLayoutParams f114424H1 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: A */
    public int[] f114425A;

    /* renamed from: A1 */
    public boolean f114426A1;

    /* renamed from: B */
    public boolean f114427B;

    /* renamed from: B1 */
    public MotionEvent f114428B1;

    /* renamed from: C */
    public boolean f114429C;

    /* renamed from: C0 */
    public InterfaceC33813f f114430C0;

    /* renamed from: C1 */
    public Runnable f114431C1;

    /* renamed from: D */
    public boolean f114432D;

    /* renamed from: D1 */
    public ValueAnimator f114433D1;

    /* renamed from: E */
    public boolean f114434E;

    /* renamed from: F */
    public boolean f114435F;

    /* renamed from: G */
    public boolean f114436G;

    /* renamed from: H */
    public boolean f114437H;

    /* renamed from: I */
    public boolean f114438I;

    /* renamed from: J */
    public boolean f114439J;

    /* renamed from: K */
    public boolean f114440K;

    /* renamed from: L */
    public boolean f114441L;

    /* renamed from: M */
    public boolean f114442M;

    /* renamed from: N */
    public boolean f114443N;

    /* renamed from: O */
    public boolean f114444O;

    /* renamed from: P */
    public boolean f114445P;

    /* renamed from: P0 */
    public InterfaceC33818k f114446P0;

    /* renamed from: Q */
    public boolean f114447Q;

    /* renamed from: R */
    public boolean f114448R;

    /* renamed from: S */
    public boolean f114449S;

    /* renamed from: T */
    public boolean f114450T;

    /* renamed from: U */
    public boolean f114451U;

    /* renamed from: V */
    public boolean f114452V;

    /* renamed from: V0 */
    public int f114453V0;

    /* renamed from: W */
    public boolean f114454W;

    /* renamed from: W0 */
    public boolean f114455W0;

    /* renamed from: X0 */
    public int[] f114456X0;

    /* renamed from: Y0 */
    public NestedScrollingChildHelper f114457Y0;

    /* renamed from: Z0 */
    public NestedScrollingParentHelper f114458Z0;

    /* renamed from: a */
    public int f114459a;

    /* renamed from: a0 */
    public boolean f114460a0;

    /* renamed from: a1 */
    public int f114461a1;

    /* renamed from: b */
    public int f114462b;

    /* renamed from: b0 */
    public InterfaceC33815h f114463b0;

    /* renamed from: b1 */
    public C32952a f114464b1;

    /* renamed from: c */
    public int f114465c;

    /* renamed from: c0 */
    public InterfaceC33812e f114466c0;

    /* renamed from: c1 */
    public int f114467c1;

    /* renamed from: d */
    public int f114468d;

    /* renamed from: d1 */
    public C32952a f114469d1;

    /* renamed from: e */
    public int f114470e;

    /* renamed from: e1 */
    public int f114471e1;

    /* renamed from: f */
    public int f114472f;

    /* renamed from: f1 */
    public int f114473f1;

    /* renamed from: g */
    public int f114474g;

    /* renamed from: g1 */
    public float f114475g1;

    /* renamed from: h */
    public float f114476h;

    /* renamed from: h1 */
    public float f114477h1;

    /* renamed from: i */
    public float f114478i;

    /* renamed from: i1 */
    public float f114479i1;

    /* renamed from: j */
    public float f114480j;

    /* renamed from: j1 */
    public float f114481j1;

    /* renamed from: k */
    public float f114482k;

    /* renamed from: k1 */
    public float f114483k1;

    /* renamed from: l */
    public float f114484l;

    /* renamed from: l1 */
    public InterfaceC32697a f114485l1;

    /* renamed from: m */
    public char f114486m;

    /* renamed from: m1 */
    public InterfaceC32697a f114487m1;

    /* renamed from: n */
    public boolean f114488n;

    /* renamed from: n1 */
    public InterfaceC32698b f114489n1;

    /* renamed from: o */
    public boolean f114490o;

    /* renamed from: o1 */
    public Paint f114491o1;

    /* renamed from: p */
    public boolean f114492p;

    /* renamed from: p1 */
    public Handler f114493p1;

    /* renamed from: q */
    public int f114494q;

    /* renamed from: q1 */
    public InterfaceC32702f f114495q1;

    /* renamed from: r */
    public int f114496r;

    /* renamed from: r1 */
    public RefreshState f114497r1;

    /* renamed from: s */
    public int f114498s;

    /* renamed from: s1 */
    public RefreshState f114499s1;

    /* renamed from: t */
    public int f114500t;

    /* renamed from: t1 */
    public long f114501t1;

    /* renamed from: u */
    public int f114502u;

    /* renamed from: u1 */
    public int f114503u1;

    /* renamed from: v */
    public int f114504v;

    /* renamed from: v1 */
    public int f114505v1;

    /* renamed from: w */
    public int f114506w;

    /* renamed from: w1 */
    public boolean f114507w1;

    /* renamed from: x */
    public Scroller f114508x;

    /* renamed from: x1 */
    public boolean f114509x1;

    /* renamed from: y */
    public VelocityTracker f114510y;

    /* renamed from: y1 */
    public boolean f114511y1;

    /* renamed from: z */
    public Interpolator f114512z;

    /* renamed from: z1 */
    public boolean f114513z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$b */
    public class C30121b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f114515a;

        public C30121b(boolean z11) {
            this.f114515a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f114515a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$c */
    public class C30122c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f114517a;

        public C30122c(boolean z11) {
            this.f114517a = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f114501t1 = System.currentTimeMillis();
                SmartRefreshLayout.this.m121831F0(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                InterfaceC33815h interfaceC33815h = smartRefreshLayout.f114463b0;
                if (interfaceC33815h != null) {
                    if (this.f114517a) {
                        interfaceC33815h.mo26508Q7(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f114430C0 == null) {
                    smartRefreshLayout.mo121836I(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                InterfaceC32697a interfaceC32697a = smartRefreshLayout2.f114485l1;
                if (interfaceC32697a != null) {
                    float f11 = smartRefreshLayout2.f114475g1;
                    if (f11 < 10.0f) {
                        f11 *= smartRefreshLayout2.f114461a1;
                    }
                    interfaceC32697a.mo121652k(smartRefreshLayout2, smartRefreshLayout2.f114461a1, (int) f11);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                InterfaceC33813f interfaceC33813f = smartRefreshLayout3.f114430C0;
                if (interfaceC33813f == null || !(smartRefreshLayout3.f114485l1 instanceof InterfaceC32700d)) {
                    return;
                }
                if (this.f114517a) {
                    interfaceC33813f.mo26508Q7(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f12 = smartRefreshLayout4.f114475g1;
                if (f12 < 10.0f) {
                    f12 *= smartRefreshLayout4.f114461a1;
                }
                smartRefreshLayout4.f114430C0.mo136848T0((InterfaceC32700d) smartRefreshLayout4.f114485l1, smartRefreshLayout4.f114461a1, (int) f12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$d */
    public class C30123d extends AnimatorListenerAdapter {
        public C30123d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f114433D1 = null;
                if (smartRefreshLayout.f114462b == 0 && (refreshState = smartRefreshLayout.f114497r1) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    smartRefreshLayout.m121831F0(refreshState2);
                    return;
                }
                RefreshState refreshState3 = smartRefreshLayout.f114497r1;
                if (refreshState3 != smartRefreshLayout.f114499s1) {
                    smartRefreshLayout.setViceState(refreshState3);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$e */
    public class C30124e implements ValueAnimator.AnimatorUpdateListener {
        public C30124e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f114495q1.mo121910k(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$f */
    public class RunnableC30125f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30125f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            InterfaceC33812e interfaceC33812e = smartRefreshLayout.f114466c0;
            if (interfaceC33812e != null) {
                interfaceC33812e.mo136844b(smartRefreshLayout);
            } else if (smartRefreshLayout.f114430C0 == null) {
                smartRefreshLayout.mo121893u(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            InterfaceC33813f interfaceC33813f = smartRefreshLayout2.f114430C0;
            if (interfaceC33813f != null) {
                interfaceC33813f.mo136844b(smartRefreshLayout2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$g */
    public class RunnableC30126g implements Runnable {
        final /* synthetic */ int val$more;
        final /* synthetic */ Boolean val$noMoreData;
        final /* synthetic */ boolean val$success;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int count = 0;

        public RunnableC30126g(int i11, Boolean bool, boolean z11) {
            this.val$more = i11;
            this.val$noMoreData = bool;
            this.val$success = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.count;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo133006e = null;
            if (i11 == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.f114497r1;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.f114499s1 == RefreshState.Refreshing) {
                    smartRefreshLayout.f114499s1 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f114433D1;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f114433D1.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f114433D1 = null;
                        if (smartRefreshLayout2.f114495q1.mo121900a(0) == null) {
                            SmartRefreshLayout.this.m121831F0(refreshState2);
                        } else {
                            SmartRefreshLayout.this.m121831F0(RefreshState.PullDownCanceled);
                        }
                    } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.f114485l1 != null && smartRefreshLayout.f114489n1 != null) {
                        this.count = i11 + 1;
                        smartRefreshLayout.f114493p1.postDelayed(this, this.val$more);
                        SmartRefreshLayout.this.m121831F0(RefreshState.RefreshFinish);
                        if (this.val$noMoreData == Boolean.FALSE) {
                            SmartRefreshLayout.this.mo121854a(false);
                        }
                    }
                }
                if (this.val$noMoreData == Boolean.TRUE) {
                    SmartRefreshLayout.this.mo121854a(true);
                }
            } else {
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int iMo121651i = smartRefreshLayout3.f114485l1.mo121651i(smartRefreshLayout3, this.val$success);
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                InterfaceC33813f interfaceC33813f = smartRefreshLayout4.f114430C0;
                if (interfaceC33813f != null) {
                    InterfaceC32697a interfaceC32697a = smartRefreshLayout4.f114485l1;
                    if (interfaceC32697a instanceof InterfaceC32700d) {
                        interfaceC33813f.mo136850h1((InterfaceC32700d) interfaceC32697a, this.val$success);
                    }
                }
                if (iMo121651i < Integer.MAX_VALUE) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f114488n || smartRefreshLayout5.f114455W0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        if (smartRefreshLayout6.f114488n) {
                            float f11 = smartRefreshLayout6.f114482k;
                            smartRefreshLayout6.f114478i = f11;
                            smartRefreshLayout6.f114468d = 0;
                            smartRefreshLayout6.f114488n = false;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout6.f114480j, (f11 + smartRefreshLayout6.f114462b) - (smartRefreshLayout6.f114459a * 2), 0));
                            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout7.f114480j, smartRefreshLayout7.f114482k + smartRefreshLayout7.f114462b, 0));
                        }
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        if (smartRefreshLayout8.f114455W0) {
                            smartRefreshLayout8.f114453V0 = 0;
                            SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout8.f114480j, smartRefreshLayout8.f114482k, 0));
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            smartRefreshLayout9.f114455W0 = false;
                            smartRefreshLayout9.f114468d = 0;
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i12 = smartRefreshLayout10.f114462b;
                    if (i12 > 0) {
                        ValueAnimator valueAnimatorM121899z0 = smartRefreshLayout10.m121899z0(0, iMo121651i, smartRefreshLayout10.f114512z, smartRefreshLayout10.f114472f);
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (smartRefreshLayout11.f114444O) {
                            animatorUpdateListenerMo133006e = smartRefreshLayout11.f114489n1.mo133006e(smartRefreshLayout11.f114462b);
                        }
                        if (valueAnimatorM121899z0 != null && animatorUpdateListenerMo133006e != null) {
                            valueAnimatorM121899z0.addUpdateListener(animatorUpdateListenerMo133006e);
                        }
                    } else if (i12 < 0) {
                        smartRefreshLayout10.m121899z0(0, iMo121651i, smartRefreshLayout10.f114512z, smartRefreshLayout10.f114472f);
                    } else {
                        smartRefreshLayout10.f114495q1.mo121910k(0, false);
                        SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.None);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h */
    public class RunnableC30127h implements Runnable {
        final /* synthetic */ int val$more;
        final /* synthetic */ boolean val$noMoreData;
        final /* synthetic */ boolean val$success;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int count = 0;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$offset;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            public class C42221a extends AnimatorListenerAdapter {
                public C42221a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        RunnableC30127h runnableC30127h = RunnableC30127h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f114513z1 = false;
                        if (runnableC30127h.val$noMoreData) {
                            smartRefreshLayout.mo121854a(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f114497r1 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.m121831F0(RefreshState.None);
                        }
                    }
                }
            }

            public a(int i11) {
                this.val$offset = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo133006e;
                ValueAnimator valueAnimatorMo121900a;
                NBSRunnableInstrumentation.preRunMethod(this);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f114443N && this.val$offset < 0) {
                    animatorUpdateListenerMo133006e = smartRefreshLayout.f114489n1.mo133006e(smartRefreshLayout.f114462b);
                    if (animatorUpdateListenerMo133006e != null) {
                        animatorUpdateListenerMo133006e.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                } else {
                    animatorUpdateListenerMo133006e = null;
                }
                C42221a c42221a = new C42221a();
                RunnableC30127h runnableC30127h = RunnableC30127h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout2.f114462b;
                if (i11 > 0) {
                    valueAnimatorMo121900a = smartRefreshLayout2.f114495q1.mo121900a(0);
                } else {
                    if (animatorUpdateListenerMo133006e == null && i11 != 0) {
                        if (runnableC30127h.val$noMoreData && smartRefreshLayout2.f114437H) {
                            int i12 = smartRefreshLayout2.f114467c1;
                            if (i11 >= (-i12)) {
                                smartRefreshLayout2.m121831F0(RefreshState.None);
                            } else {
                                valueAnimatorMo121900a = smartRefreshLayout2.f114495q1.mo121900a(-i12);
                            }
                        } else {
                            valueAnimatorMo121900a = smartRefreshLayout2.f114495q1.mo121900a(0);
                        }
                    } else {
                        ValueAnimator valueAnimator = smartRefreshLayout2.f114433D1;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.f114433D1.cancel();
                            SmartRefreshLayout.this.f114433D1 = null;
                        }
                        SmartRefreshLayout.this.f114495q1.mo121910k(0, false);
                        SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.None);
                    }
                    valueAnimatorMo121900a = null;
                }
                if (valueAnimatorMo121900a != null) {
                    valueAnimatorMo121900a.addListener(c42221a);
                } else {
                    c42221a.onAnimationEnd(null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC30127h(int i11, boolean z11, boolean z12) {
            this.val$more = i11;
            this.val$noMoreData = z11;
            this.val$success = z12;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.count;
            if (i11 == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.f114497r1;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.f114499s1 == RefreshState.Loading) {
                    smartRefreshLayout.f114499s1 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f114433D1;
                    if (valueAnimator != null && ((refreshState.isDragging || refreshState == RefreshState.LoadReleased) && refreshState.isFooter)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f114433D1.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f114433D1 = null;
                        if (smartRefreshLayout2.f114495q1.mo121900a(0) == null) {
                            SmartRefreshLayout.this.m121831F0(refreshState2);
                        } else {
                            SmartRefreshLayout.this.m121831F0(RefreshState.PullUpCanceled);
                        }
                    } else if (refreshState == RefreshState.Loading && smartRefreshLayout.f114487m1 != null && smartRefreshLayout.f114489n1 != null) {
                        this.count = i11 + 1;
                        smartRefreshLayout.f114493p1.postDelayed(this, this.val$more);
                        SmartRefreshLayout.this.m121831F0(RefreshState.LoadFinish);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                if (this.val$noMoreData) {
                    SmartRefreshLayout.this.mo121854a(true);
                }
            } else {
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int iMo121651i = smartRefreshLayout3.f114487m1.mo121651i(smartRefreshLayout3, this.val$success);
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                InterfaceC33813f interfaceC33813f = smartRefreshLayout4.f114430C0;
                if (interfaceC33813f != null) {
                    InterfaceC32697a interfaceC32697a = smartRefreshLayout4.f114487m1;
                    if (interfaceC32697a instanceof InterfaceC32699c) {
                        interfaceC33813f.mo136846L0((InterfaceC32699c) interfaceC32697a, this.val$success);
                    }
                }
                if (iMo121651i < Integer.MAX_VALUE) {
                    if (this.val$noMoreData) {
                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                        boolean z11 = smartRefreshLayout5.f114437H && smartRefreshLayout5.f114462b < 0 && smartRefreshLayout5.f114489n1.mo133009h();
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        int i12 = smartRefreshLayout6.f114462b;
                        int iMax = i12 - (z11 ? Math.max(i12, -smartRefreshLayout6.f114467c1) : 0);
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (smartRefreshLayout7.f114488n || smartRefreshLayout7.f114455W0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            if (smartRefreshLayout8.f114488n) {
                                float f11 = smartRefreshLayout8.f114482k;
                                smartRefreshLayout8.f114478i = f11;
                                smartRefreshLayout8.f114468d = smartRefreshLayout8.f114462b - iMax;
                                smartRefreshLayout8.f114488n = false;
                                float f12 = smartRefreshLayout8.f114436G ? iMax : 0;
                                SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout8.f114480j, f11 + f12 + (smartRefreshLayout8.f114459a * 2), 0));
                                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                                SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout9.f114480j, smartRefreshLayout9.f114482k + f12, 0));
                            }
                            SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                            if (smartRefreshLayout10.f114455W0) {
                                smartRefreshLayout10.f114453V0 = 0;
                                SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout10.f114480j, smartRefreshLayout10.f114482k, 0));
                                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                                smartRefreshLayout11.f114455W0 = false;
                                smartRefreshLayout11.f114468d = 0;
                            }
                        }
                        SmartRefreshLayout.this.f114493p1.postDelayed(new a(iMax), SmartRefreshLayout.this.f114462b < 0 ? iMo121651i : 0L);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i */
    public class RunnableC30128i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$animationOnly;
        final /* synthetic */ float val$dragRate;
        final /* synthetic */ int val$duration;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f114433D1 == null || smartRefreshLayout.f114485l1 == null) {
                    return;
                }
                smartRefreshLayout.f114495q1.mo121910k(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$i$b */
        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                RunnableC30128i runnableC30128i = RunnableC30128i.this;
                SmartRefreshLayout.this.f114495q1.mo121907h(animator, runnableC30128i.val$animationOnly);
            }
        }

        public RunnableC30128i(int i11, float f11, boolean z11) {
            this.val$duration = i11;
            this.val$dragRate = f11;
            this.val$animationOnly = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f11;
            NBSRunnableInstrumentation.preRunMethod(this);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114499s1 != RefreshState.Refreshing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f114433D1;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f114433D1.cancel();
                SmartRefreshLayout.this.f114433D1 = null;
            }
            SmartRefreshLayout.this.f114480j = r0.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.PullDownToRefresh);
            InterfaceC32697a interfaceC32697a = SmartRefreshLayout.this.f114485l1;
            if (interfaceC32697a != null && interfaceC32697a.mo121741f(this.val$duration, this.val$dragRate, this.val$animationOnly)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i11 = smartRefreshLayout2.f114461a1;
            if (i11 == 0) {
                f11 = smartRefreshLayout2.f114479i1;
            } else {
                f11 = i11;
            }
            float f12 = this.val$dragRate;
            if (f12 < 10.0f) {
                f12 *= f11;
            }
            smartRefreshLayout2.f114433D1 = ValueAnimator.ofInt(smartRefreshLayout2.f114462b, (int) f12);
            SmartRefreshLayout.this.f114433D1.setDuration(this.val$duration);
            SmartRefreshLayout.this.f114433D1.setInterpolator(new InterpolatorC35245b(InterpolatorC35245b.f133138b));
            SmartRefreshLayout.this.f114433D1.addUpdateListener(new a());
            SmartRefreshLayout.this.f114433D1.addListener(new b());
            SmartRefreshLayout.this.f114433D1.start();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j */
    public class RunnableC30129j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$animationOnly;
        final /* synthetic */ float val$dragRate;
        final /* synthetic */ int val$duration;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f114433D1 == null || smartRefreshLayout.f114487m1 == null) {
                    return;
                }
                smartRefreshLayout.f114495q1.mo121910k(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$j$b */
        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                RunnableC30129j runnableC30129j = RunnableC30129j.this;
                SmartRefreshLayout.this.f114495q1.mo121901b(animator, runnableC30129j.val$animationOnly);
            }
        }

        public RunnableC30129j(int i11, float f11, boolean z11) {
            this.val$duration = i11;
            this.val$dragRate = f11;
            this.val$animationOnly = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f11;
            NBSRunnableInstrumentation.preRunMethod(this);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114499s1 != RefreshState.Loading) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.f114433D1;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.f114433D1.cancel();
                SmartRefreshLayout.this.f114433D1 = null;
            }
            SmartRefreshLayout.this.f114480j = r0.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.PullUpToLoad);
            InterfaceC32697a interfaceC32697a = SmartRefreshLayout.this.f114487m1;
            if (interfaceC32697a != null && interfaceC32697a.mo121741f(this.val$duration, this.val$dragRate, this.val$animationOnly)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i11 = smartRefreshLayout2.f114467c1;
            if (i11 == 0) {
                f11 = smartRefreshLayout2.f114481j1;
            } else {
                f11 = i11;
            }
            float f12 = this.val$dragRate;
            if (f12 < 10.0f) {
                f12 *= f11;
            }
            smartRefreshLayout2.f114433D1 = ValueAnimator.ofInt(smartRefreshLayout2.f114462b, -((int) f12));
            SmartRefreshLayout.this.f114433D1.setDuration(this.val$duration);
            SmartRefreshLayout.this.f114433D1.setInterpolator(new InterpolatorC35245b(InterpolatorC35245b.f133138b));
            SmartRefreshLayout.this.f114433D1.addUpdateListener(new a());
            SmartRefreshLayout.this.f114433D1.addListener(new b());
            SmartRefreshLayout.this.f114433D1.start();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$k */
    public class RunnableC30130k implements Runnable {
        int mSmoothDistance;
        float mVelocity;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int mFrame = 0;
        int mFrameDelay = 10;
        float mOffset = 0.0f;
        long mLastTime = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC30130k(float f11, int i11) {
            this.mVelocity = f11;
            this.mSmoothDistance = i11;
            SmartRefreshLayout.this.f114493p1.postDelayed(this, this.mFrameDelay);
            if (f11 > 0.0f) {
                SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114431C1 == this && !smartRefreshLayout.f114497r1.isFinishing) {
                if (Math.abs(smartRefreshLayout.f114462b) >= Math.abs(this.mSmoothDistance)) {
                    if (this.mSmoothDistance != 0) {
                        double d11 = this.mVelocity;
                        this.mFrame = this.mFrame + 1;
                        this.mVelocity = (float) (d11 * Math.pow(0.44999998807907104d, r2 * 2));
                    } else {
                        double d12 = this.mVelocity;
                        this.mFrame = this.mFrame + 1;
                        this.mVelocity = (float) (d12 * Math.pow(0.8500000238418579d, r2 * 2));
                    }
                } else {
                    double d13 = this.mVelocity;
                    this.mFrame = this.mFrame + 1;
                    this.mVelocity = (float) (d13 * Math.pow(0.949999988079071d, r2 * 2));
                }
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f11 = this.mVelocity * (((jCurrentAnimationTimeMillis - this.mLastTime) * 1.0f) / 1000.0f);
                if (Math.abs(f11) >= 1.0f) {
                    this.mLastTime = jCurrentAnimationTimeMillis;
                    float f12 = this.mOffset + f11;
                    this.mOffset = f12;
                    SmartRefreshLayout.this.m121829E0(f12);
                    SmartRefreshLayout.this.f114493p1.postDelayed(this, this.mFrameDelay);
                } else {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    RefreshState refreshState = smartRefreshLayout2.f114499s1;
                    boolean z11 = refreshState.isDragging;
                    if (z11 && refreshState.isHeader) {
                        smartRefreshLayout2.f114495q1.mo121914o(RefreshState.PullDownCanceled);
                    } else if (z11 && refreshState.isFooter) {
                        smartRefreshLayout2.f114495q1.mo121914o(RefreshState.PullUpCanceled);
                    }
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    smartRefreshLayout3.f114431C1 = null;
                    if (Math.abs(smartRefreshLayout3.f114462b) >= Math.abs(this.mSmoothDistance)) {
                        int iMin = Math.min(Math.max((int) InterpolatorC35245b.m140263i(Math.abs(SmartRefreshLayout.this.f114462b - this.mSmoothDistance)), 30), 100) * 10;
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        smartRefreshLayout4.m121899z0(this.mSmoothDistance, 0, smartRefreshLayout4.f114512z, iMin);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$l */
    public class RunnableC30131l implements Runnable {
        int mOffset;
        float mVelocity;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int mFrame = 0;
        int mFrameDelay = 10;
        float mDamping = 0.98f;
        long mStartTime = 0;
        long mLastTime = AnimationUtils.currentAnimationTimeMillis();

        public RunnableC30131l(float f11) {
            this.mVelocity = f11;
            this.mOffset = SmartRefreshLayout.this.f114462b;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Runnable start() {
            RefreshState refreshState;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            RefreshState refreshState2 = smartRefreshLayout.f114497r1;
            if (refreshState2.isFinishing) {
                return null;
            }
            if (smartRefreshLayout.f114462b != 0) {
                if (refreshState2.isOpening || (smartRefreshLayout.f114450T && smartRefreshLayout.f114437H && smartRefreshLayout.f114451U && smartRefreshLayout.m121825C0(smartRefreshLayout.f114429C))) {
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f114497r1 == RefreshState.Loading || (smartRefreshLayout2.f114450T && smartRefreshLayout2.f114437H && smartRefreshLayout2.f114451U && smartRefreshLayout2.m121825C0(smartRefreshLayout2.f114429C))) {
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.f114462b >= (-smartRefreshLayout3.f114467c1)) {
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (smartRefreshLayout4.f114497r1 == RefreshState.Refreshing && smartRefreshLayout4.f114462b > smartRefreshLayout4.f114461a1) {
                                int i11 = SmartRefreshLayout.this.f114462b;
                                float fPow = this.mVelocity;
                                int i12 = 0;
                                int i13 = i11;
                                while (true) {
                                    if (i11 * i13 <= 0) {
                                        break;
                                    }
                                    i12++;
                                    fPow = (float) (fPow * Math.pow(this.mDamping, (this.mFrameDelay * i12) / 10.0f));
                                    float f11 = ((this.mFrameDelay * 1.0f) / 1000.0f) * fPow;
                                    if (Math.abs(f11) < 1.0f) {
                                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                                        RefreshState refreshState3 = smartRefreshLayout5.f114497r1;
                                        if (!refreshState3.isOpening || ((refreshState3 == (refreshState = RefreshState.Refreshing) && i13 > smartRefreshLayout5.f114461a1) || (refreshState3 != refreshState && i13 < (-smartRefreshLayout5.f114467c1)))) {
                                            return null;
                                        }
                                    } else {
                                        i13 = (int) (i13 + f11);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f114493p1.postDelayed(this, this.mFrameDelay);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114431C1 == this && !smartRefreshLayout.f114497r1.isFinishing) {
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                long j11 = jCurrentAnimationTimeMillis - this.mLastTime;
                float fPow = (float) (this.mVelocity * Math.pow(this.mDamping, (jCurrentAnimationTimeMillis - this.mStartTime) / (1000.0f / this.mFrameDelay)));
                this.mVelocity = fPow;
                float f11 = fPow * ((j11 * 1.0f) / 1000.0f);
                if (Math.abs(f11) > 1.0f) {
                    this.mLastTime = jCurrentAnimationTimeMillis;
                    int i11 = (int) (this.mOffset + f11);
                    this.mOffset = i11;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f114462b * i11 > 0) {
                        smartRefreshLayout2.f114495q1.mo121910k(i11, true);
                        SmartRefreshLayout.this.f114493p1.postDelayed(this, this.mFrameDelay);
                    } else {
                        smartRefreshLayout2.f114431C1 = null;
                        smartRefreshLayout2.f114495q1.mo121910k(0, true);
                        InterpolatorC35245b.m140258d(SmartRefreshLayout.this.f114489n1.mo133010i(), (int) (-this.mVelocity));
                        SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                        if (smartRefreshLayout3.f114513z1 && f11 > 0.0f) {
                            smartRefreshLayout3.f114513z1 = false;
                        }
                    }
                } else {
                    SmartRefreshLayout.this.f114431C1 = null;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$n */
    public class C30133n implements InterfaceC32702f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$n$a */
        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f114495q1.mo121914o(RefreshState.TwoLevel);
                }
            }
        }

        public C30133n() {
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: a */
        public ValueAnimator mo121900a(int i11) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m121899z0(i11, 0, smartRefreshLayout.f114512z, smartRefreshLayout.f114472f);
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: b */
        public InterfaceC32702f mo121901b(Animator animator, boolean z11) {
            if (animator != null && animator.getDuration() == 0) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.f114433D1 = null;
            if (smartRefreshLayout.f114487m1 == null) {
                mo121914o(RefreshState.None);
                return this;
            }
            RefreshState refreshState = smartRefreshLayout.f114497r1;
            RefreshState refreshState2 = RefreshState.ReleaseToLoad;
            if (refreshState != refreshState2) {
                mo121914o(refreshState2);
            }
            SmartRefreshLayout.this.setStateLoading(!z11);
            return this;
        }

        @Override // e20.InterfaceC32702f
        @NonNull
        /* renamed from: c */
        public InterfaceC32703g mo121902c() {
            return SmartRefreshLayout.this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: d */
        public InterfaceC32702f mo121903d(@NonNull InterfaceC32697a interfaceC32697a, boolean z11) {
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114485l1)) {
                SmartRefreshLayout.this.f114507w1 = z11;
                return this;
            }
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114487m1)) {
                SmartRefreshLayout.this.f114509x1 = z11;
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: e */
        public InterfaceC32702f mo121904e(@NonNull InterfaceC32697a interfaceC32697a) {
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114485l1)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                C32952a c32952a = smartRefreshLayout.f114464b1;
                if (c32952a.f126971b) {
                    smartRefreshLayout.f114464b1 = c32952a.m133997c();
                    return this;
                }
            } else if (interfaceC32697a.equals(SmartRefreshLayout.this.f114487m1)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                C32952a c32952a2 = smartRefreshLayout2.f114469d1;
                if (c32952a2.f126971b) {
                    smartRefreshLayout2.f114469d1 = c32952a2.m133997c();
                }
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: f */
        public InterfaceC32702f mo121905f(float f11) {
            SmartRefreshLayout.this.f114483k1 = f11;
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: g */
        public InterfaceC32702f mo121906g() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114497r1 == RefreshState.TwoLevel) {
                smartRefreshLayout.f114495q1.mo121914o(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f114462b == 0) {
                    mo121910k(0, false);
                    SmartRefreshLayout.this.m121831F0(RefreshState.None);
                    return this;
                }
                mo121900a(0).setDuration(SmartRefreshLayout.this.f114470e);
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: h */
        public InterfaceC32702f mo121907h(Animator animator, boolean z11) {
            if (animator != null && animator.getDuration() == 0) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.f114433D1 = null;
            if (smartRefreshLayout.f114485l1 == null) {
                mo121914o(RefreshState.None);
                return this;
            }
            RefreshState refreshState = smartRefreshLayout.f114497r1;
            RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
            if (refreshState != refreshState2) {
                mo121914o(refreshState2);
            }
            SmartRefreshLayout.this.setStateRefreshing(!z11);
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: i */
        public InterfaceC32702f mo121908i(int i11) {
            SmartRefreshLayout.this.f114470e = i11;
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: j */
        public InterfaceC32702f mo121909j(boolean z11) {
            if (!z11) {
                if (mo121900a(0) == null) {
                    SmartRefreshLayout.this.m121831F0(RefreshState.None);
                }
                return this;
            }
            a aVar = new a();
            ValueAnimator valueAnimatorMo121900a = mo121900a(SmartRefreshLayout.this.getMeasuredHeight());
            if (valueAnimatorMo121900a != null) {
                if (valueAnimatorMo121900a == SmartRefreshLayout.this.f114433D1) {
                    valueAnimatorMo121900a.setDuration(r1.f114470e);
                    valueAnimatorMo121900a.addListener(aVar);
                    return this;
                }
            }
            aVar.onAnimationEnd(null);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
        @Override // e20.InterfaceC32702f
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public InterfaceC32702f mo121910k(int i11, boolean z11) {
            float f11;
            float f12;
            InterfaceC33813f interfaceC33813f;
            int i12;
            int i13;
            int i14;
            InterfaceC33813f interfaceC33813f2;
            int i15;
            boolean z12;
            InterfaceC32697a interfaceC32697a;
            InterfaceC32697a interfaceC32697a2;
            InterfaceC32697a interfaceC32697a3;
            InterfaceC32697a interfaceC32697a4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114462b != i11 || (((interfaceC32697a3 = smartRefreshLayout.f114485l1) != null && interfaceC32697a3.mo121682g()) || ((interfaceC32697a4 = SmartRefreshLayout.this.f114487m1) != null && interfaceC32697a4.mo121682g()))) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i16 = smartRefreshLayout2.f114462b;
                smartRefreshLayout2.f114462b = i11;
                if (z11) {
                    RefreshState refreshState = smartRefreshLayout2.f114499s1;
                    if (refreshState.isDragging || refreshState.isOpening) {
                        float f13 = i11;
                        float f14 = smartRefreshLayout2.f114479i1;
                        if (f14 < 10.0f) {
                            f14 *= smartRefreshLayout2.f114461a1;
                        }
                        if (f13 <= f14) {
                            float f15 = -i11;
                            float f16 = smartRefreshLayout2.f114481j1;
                            if (f16 < 10.0f) {
                                f16 *= smartRefreshLayout2.f114467c1;
                            }
                            if (f15 > f16 && !smartRefreshLayout2.f114450T) {
                                smartRefreshLayout2.f114495q1.mo121914o(RefreshState.ReleaseToLoad);
                            } else if (i11 < 0 && !smartRefreshLayout2.f114450T) {
                                smartRefreshLayout2.f114495q1.mo121914o(RefreshState.PullUpToLoad);
                            } else if (i11 > 0) {
                                smartRefreshLayout2.f114495q1.mo121914o(RefreshState.PullDownToRefresh);
                            }
                        } else if (smartRefreshLayout2.f114497r1 != RefreshState.ReleaseToTwoLevel) {
                            smartRefreshLayout2.f114495q1.mo121914o(RefreshState.ReleaseToRefresh);
                        }
                    }
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (smartRefreshLayout3.f114489n1 != null) {
                    if (i11 < 0) {
                        i15 = 0;
                        z12 = false;
                        if (i11 <= 0) {
                            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                            if (smartRefreshLayout4.m121827D0(smartRefreshLayout4.f114436G, smartRefreshLayout4.f114487m1)) {
                                i15 = i11;
                            } else if (i16 > 0) {
                                i15 = 0;
                            }
                            z12 = true;
                        }
                        if (z12) {
                            SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                            smartRefreshLayout5.f114489n1.mo133007f(i15, smartRefreshLayout5.f114498s, smartRefreshLayout5.f114500t);
                            SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                            if (smartRefreshLayout6.f114450T && smartRefreshLayout6.f114451U && smartRefreshLayout6.f114437H) {
                                InterfaceC32697a interfaceC32697a5 = smartRefreshLayout6.f114487m1;
                                if ((interfaceC32697a5 instanceof InterfaceC32699c) && interfaceC32697a5.getSpinnerStyle() == C32953b.f126972d) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    if (smartRefreshLayout7.m121825C0(smartRefreshLayout7.f114429C)) {
                                        SmartRefreshLayout.this.f114487m1.getView().setTranslationY(Math.max(0, i15));
                                    }
                                }
                            }
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            boolean z13 = (smartRefreshLayout8.f114432D && (interfaceC32697a2 = smartRefreshLayout8.f114485l1) != null && interfaceC32697a2.getSpinnerStyle() == C32953b.f126974f) || SmartRefreshLayout.this.f114503u1 != 0;
                            SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                            boolean z14 = (smartRefreshLayout9.f114434E && (interfaceC32697a = smartRefreshLayout9.f114487m1) != null && interfaceC32697a.getSpinnerStyle() == C32953b.f126974f) || SmartRefreshLayout.this.f114505v1 != 0;
                            if ((z13 && (i15 >= 0 || i16 > 0)) || (z14 && (i15 <= 0 || i16 < 0))) {
                                smartRefreshLayout2.invalidate();
                            }
                        }
                    } else {
                        if (smartRefreshLayout3.m121827D0(smartRefreshLayout3.f114435F, smartRefreshLayout3.f114485l1)) {
                            i15 = i11;
                        } else {
                            if (i16 < 0) {
                                i15 = 0;
                            }
                            i15 = 0;
                            z12 = false;
                            if (i11 <= 0) {
                            }
                            if (z12) {
                            }
                        }
                        z12 = true;
                        if (i11 <= 0) {
                        }
                        if (z12) {
                        }
                    }
                }
                if ((i11 >= 0 || i16 > 0) && SmartRefreshLayout.this.f114485l1 != null) {
                    int iMax = Math.max(i11, 0);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    int i17 = smartRefreshLayout10.f114461a1;
                    float f17 = smartRefreshLayout10.f114475g1;
                    if (f17 < 10.0f) {
                        f17 *= i17;
                    }
                    int i18 = (int) f17;
                    float f18 = iMax * 1.0f;
                    float f19 = smartRefreshLayout10.f114479i1;
                    if (f19 < 10.0f) {
                        f19 *= i17;
                    }
                    float f21 = f18 / f19;
                    if (smartRefreshLayout10.m121825C0(smartRefreshLayout10.f114427B) || (SmartRefreshLayout.this.f114497r1 == RefreshState.RefreshFinish && !z11)) {
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        if (i16 != smartRefreshLayout11.f114462b) {
                            if (smartRefreshLayout11.f114485l1.getSpinnerStyle() == C32953b.f126972d) {
                                SmartRefreshLayout.this.f114485l1.getView().setTranslationY(SmartRefreshLayout.this.f114462b);
                                SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                                if (smartRefreshLayout12.f114503u1 != 0 && smartRefreshLayout12.f114491o1 != null && !smartRefreshLayout12.m121827D0(smartRefreshLayout12.f114435F, smartRefreshLayout12.f114485l1)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else {
                                if (SmartRefreshLayout.this.f114485l1.getSpinnerStyle().f126980c) {
                                    View view = SmartRefreshLayout.this.f114485l1.getView();
                                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.f114424H1;
                                    f11 = 10.0f;
                                    f12 = 1.0f;
                                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.f114462b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                                    int i19 = marginLayoutParams.leftMargin;
                                    int i21 = marginLayoutParams.topMargin + SmartRefreshLayout.this.f114471e1;
                                    view.layout(i19, i21, view.getMeasuredWidth() + i19, view.getMeasuredHeight() + i21);
                                }
                                SmartRefreshLayout.this.f114485l1.mo121674j(z11, f21, iMax, i17, i18);
                            }
                            f11 = 10.0f;
                            f12 = 1.0f;
                            SmartRefreshLayout.this.f114485l1.mo121674j(z11, f21, iMax, i17, i18);
                        } else {
                            f11 = 10.0f;
                            f12 = 1.0f;
                        }
                        if (z11 && SmartRefreshLayout.this.f114485l1.mo121682g()) {
                            int i22 = (int) SmartRefreshLayout.this.f114480j;
                            int width = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                            smartRefreshLayout13.f114485l1.mo121681e(smartRefreshLayout13.f114480j / (width == 0 ? 1 : width), i22, width);
                        }
                    } else {
                        f11 = 10.0f;
                        f12 = 1.0f;
                    }
                    SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                    if (i16 != smartRefreshLayout14.f114462b && (interfaceC33813f = smartRefreshLayout14.f114430C0) != null) {
                        InterfaceC32697a interfaceC32697a6 = smartRefreshLayout14.f114485l1;
                        if (interfaceC32697a6 instanceof InterfaceC32700d) {
                            interfaceC33813f.mo136845E1((InterfaceC32700d) interfaceC32697a6, z11, f21, iMax, i17, i18);
                        }
                    }
                } else {
                    f11 = 10.0f;
                    f12 = 1.0f;
                }
                if ((i11 <= 0 || i16 < 0) && SmartRefreshLayout.this.f114487m1 != null) {
                    int i23 = -Math.min(i11, 0);
                    SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                    int i24 = smartRefreshLayout15.f114467c1;
                    float f22 = smartRefreshLayout15.f114477h1;
                    if (f22 < f11) {
                        f22 *= i24;
                    }
                    int i25 = (int) f22;
                    float f23 = i23 * f12;
                    float f24 = smartRefreshLayout15.f114481j1;
                    if (f24 < f11) {
                        f24 *= i24;
                    }
                    float f25 = f23 / f24;
                    if (smartRefreshLayout15.m121825C0(smartRefreshLayout15.f114429C) || (SmartRefreshLayout.this.f114497r1 == RefreshState.LoadFinish && !z11)) {
                        SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                        if (i16 != smartRefreshLayout16.f114462b) {
                            if (smartRefreshLayout16.f114487m1.getSpinnerStyle() == C32953b.f126972d) {
                                SmartRefreshLayout.this.f114487m1.getView().setTranslationY(SmartRefreshLayout.this.f114462b);
                                SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                                if (smartRefreshLayout17.f114505v1 != 0 && smartRefreshLayout17.f114491o1 != null && !smartRefreshLayout17.m121827D0(smartRefreshLayout17.f114436G, smartRefreshLayout17.f114487m1)) {
                                    smartRefreshLayout2.invalidate();
                                }
                            } else if (SmartRefreshLayout.this.f114487m1.getSpinnerStyle().f126980c) {
                                View view2 = SmartRefreshLayout.this.f114487m1.getView();
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.f114424H1;
                                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.f114462b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                                int i26 = marginLayoutParams2.leftMargin;
                                int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.f114473f1;
                                view2.layout(i26, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i26, measuredHeight);
                            }
                            i12 = i23;
                            i13 = i24;
                            i14 = i25;
                            SmartRefreshLayout.this.f114487m1.mo121674j(z11, f25, i12, i13, i14);
                        } else {
                            i12 = i23;
                            i13 = i24;
                            i14 = i25;
                        }
                        if (z11 && SmartRefreshLayout.this.f114487m1.mo121682g()) {
                            int i27 = (int) SmartRefreshLayout.this.f114480j;
                            int width2 = smartRefreshLayout2.getWidth();
                            SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                            smartRefreshLayout18.f114487m1.mo121681e(smartRefreshLayout18.f114480j / (width2 != 0 ? width2 : 1), i27, width2);
                        }
                    } else {
                        i12 = i23;
                        i13 = i24;
                        i14 = i25;
                    }
                    SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                    if (i16 != smartRefreshLayout19.f114462b && (interfaceC33813f2 = smartRefreshLayout19.f114430C0) != null) {
                        InterfaceC32697a interfaceC32697a7 = smartRefreshLayout19.f114487m1;
                        if (interfaceC32697a7 instanceof InterfaceC32699c) {
                            interfaceC33813f2.mo136851w1((InterfaceC32699c) interfaceC32697a7, z11, f25, i12, i13, i14);
                        }
                    }
                }
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        @NonNull
        /* renamed from: l */
        public InterfaceC32698b mo121911l() {
            return SmartRefreshLayout.this.f114489n1;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: m */
        public InterfaceC32702f mo121912m(@NonNull InterfaceC32697a interfaceC32697a, boolean z11) {
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114485l1)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f114454W) {
                    smartRefreshLayout.f114454W = true;
                    smartRefreshLayout.f114435F = z11;
                    return this;
                }
            } else if (interfaceC32697a.equals(SmartRefreshLayout.this.f114487m1)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.f114460a0) {
                    smartRefreshLayout2.f114460a0 = true;
                    smartRefreshLayout2.f114436G = z11;
                }
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: n */
        public InterfaceC32702f mo121913n(@NonNull InterfaceC32697a interfaceC32697a, int i11) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f114491o1 == null && i11 != 0) {
                smartRefreshLayout.f114491o1 = new Paint();
            }
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114485l1)) {
                SmartRefreshLayout.this.f114503u1 = i11;
                return this;
            }
            if (interfaceC32697a.equals(SmartRefreshLayout.this.f114487m1)) {
                SmartRefreshLayout.this.f114505v1 = i11;
            }
            return this;
        }

        @Override // e20.InterfaceC32702f
        /* renamed from: o */
        public InterfaceC32702f mo121914o(@NonNull RefreshState refreshState) {
            switch (C30120a.f114514a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.f114497r1;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.f114462b == 0) {
                        smartRefreshLayout.m121831F0(refreshState3);
                        break;
                    } else if (smartRefreshLayout.f114462b != 0) {
                        mo121900a(0);
                        break;
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.f114497r1.isOpening && smartRefreshLayout2.m121825C0(smartRefreshLayout2.f114427B)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.PullDownToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                        break;
                    }
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m121825C0(smartRefreshLayout3.f114429C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.f114497r1;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.f114450T || !smartRefreshLayout4.f114437H || !smartRefreshLayout4.f114451U)) {
                            smartRefreshLayout4.m121831F0(RefreshState.PullUpToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.f114497r1.isOpening && smartRefreshLayout5.m121825C0(smartRefreshLayout5.f114427B)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.PullDownCanceled);
                        mo121914o(RefreshState.None);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                        break;
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m121825C0(smartRefreshLayout6.f114429C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f114497r1.isOpening && (!smartRefreshLayout7.f114450T || !smartRefreshLayout7.f114437H || !smartRefreshLayout7.f114451U)) {
                            smartRefreshLayout7.m121831F0(RefreshState.PullUpCanceled);
                            mo121914o(RefreshState.None);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.f114497r1.isOpening && smartRefreshLayout8.m121825C0(smartRefreshLayout8.f114427B)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.ReleaseToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                        break;
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m121825C0(smartRefreshLayout9.f114429C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.f114497r1;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.f114450T || !smartRefreshLayout10.f114437H || !smartRefreshLayout10.f114451U)) {
                            smartRefreshLayout10.m121831F0(RefreshState.ReleaseToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.f114497r1.isOpening && smartRefreshLayout11.m121825C0(smartRefreshLayout11.f114427B)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.ReleaseToTwoLevel);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                        break;
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.f114497r1.isOpening && smartRefreshLayout12.m121825C0(smartRefreshLayout12.f114427B)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.RefreshReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                        break;
                    }
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.f114497r1.isOpening && smartRefreshLayout13.m121825C0(smartRefreshLayout13.f114429C)) {
                        SmartRefreshLayout.this.m121831F0(RefreshState.LoadReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                        break;
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.m121831F0(refreshState);
                    break;
            }
            return null;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    /* renamed from: B0 */
    public boolean m121823B0(int i11) {
        if (i11 == 0) {
            if (this.f114433D1 != null) {
                RefreshState refreshState = this.f114497r1;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.f114495q1.mo121914o(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.f114495q1.mo121914o(RefreshState.PullUpToLoad);
                }
                this.f114433D1.setDuration(0L);
                this.f114433D1.cancel();
                this.f114433D1 = null;
            }
            this.f114431C1 = null;
        }
        return this.f114433D1 != null;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: C */
    public InterfaceC32703g mo121824C() {
        return mo121884p(true);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: F */
    public InterfaceC32703g mo121830F(boolean z11) {
        return z11 ? mo121869h0(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f114501t1))), 300) << 16, true, Boolean.FALSE) : mo121869h0(0, false, null);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: G */
    public InterfaceC32703g mo121832G(@NonNull InterfaceC32700d interfaceC32700d) {
        return mo121845R(interfaceC32700d, 0, 0);
    }

    /* renamed from: H0 */
    public boolean m121835H0(float f11) {
        if (f11 == 0.0f) {
            f11 = this.f114506w;
        }
        if (Math.abs(f11) > this.f114502u) {
            int i11 = this.f114462b;
            if (i11 * f11 < 0.0f) {
                RefreshState refreshState = this.f114497r1;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i11 < 0 && this.f114450T)) {
                    this.f114431C1 = new RunnableC30131l(f11).start();
                    return true;
                }
                if (refreshState.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f11 < 0.0f && ((this.f114439J && (this.f114429C || this.f114440K)) || ((this.f114497r1 == RefreshState.Loading && i11 >= 0) || (this.f114441L && m121825C0(this.f114429C))))) || (f11 > 0.0f && ((this.f114439J && this.f114427B) || this.f114440K || (this.f114497r1 == RefreshState.Refreshing && this.f114462b <= 0)))) {
                this.f114426A1 = false;
                this.f114508x.fling(0, 0, 0, (int) (-f11), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f114508x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: I */
    public InterfaceC32703g mo121836I(int i11) {
        return mo121869h0(i11, true, Boolean.FALSE);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: T */
    public InterfaceC32703g mo121847T(@NonNull View view) {
        return mo121837J(view, 0, 0);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: V */
    public InterfaceC32703g mo121849V() {
        return mo121830F(true);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: i0 */
    public InterfaceC32703g mo121871i0(boolean z11) {
        this.f114452V = true;
        this.f114429C = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: o */
    public InterfaceC32703g mo121882o() {
        return mo121854a(false);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: p0 */
    public InterfaceC32703g mo121885p0(@NonNull InterfaceC32699c interfaceC32699c) {
        return mo121898z(interfaceC32699c, 0, 0);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: t */
    public InterfaceC32703g mo121892t(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr2[i11] = ContextCompat.getColor(getContext(), iArr[i11]);
        }
        setPrimaryColors(iArr2);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: u */
    public InterfaceC32703g mo121893u(int i11) {
        return mo121883o0(i11, true, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$a */
    public static /* synthetic */ class C30120a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114514a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114514a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114514a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114514a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114514a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114514a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114514a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f114514a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f114514a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f114514a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f114514a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f114514a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f114514a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f114470e = 300;
        this.f114472f = 300;
        this.f114484l = 0.5f;
        this.f114486m = 'n';
        this.f114494q = -1;
        this.f114496r = -1;
        this.f114498s = -1;
        this.f114500t = -1;
        this.f114427B = true;
        this.f114429C = false;
        this.f114432D = true;
        this.f114434E = true;
        this.f114435F = true;
        this.f114436G = true;
        this.f114437H = false;
        this.f114438I = true;
        this.f114439J = true;
        this.f114440K = false;
        this.f114441L = true;
        this.f114442M = false;
        this.f114443N = true;
        this.f114444O = true;
        this.f114445P = true;
        this.f114447Q = true;
        this.f114448R = false;
        this.f114449S = false;
        this.f114450T = false;
        this.f114451U = false;
        this.f114452V = false;
        this.f114454W = false;
        this.f114460a0 = false;
        this.f114456X0 = new int[2];
        this.f114457Y0 = new NestedScrollingChildHelper(this);
        this.f114458Z0 = new NestedScrollingParentHelper(this);
        C32952a c32952a = C32952a.f126957c;
        this.f114464b1 = c32952a;
        this.f114469d1 = c32952a;
        this.f114475g1 = 2.5f;
        this.f114477h1 = 2.5f;
        this.f114479i1 = 1.0f;
        this.f114481j1 = 1.0f;
        this.f114483k1 = 0.16666667f;
        this.f114495q1 = new C30133n();
        RefreshState refreshState = RefreshState.None;
        this.f114497r1 = refreshState;
        this.f114499s1 = refreshState;
        this.f114501t1 = 0L;
        this.f114503u1 = 0;
        this.f114505v1 = 0;
        this.f114513z1 = false;
        this.f114426A1 = false;
        this.f114428B1 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f114493p1 = new Handler(Looper.getMainLooper());
        this.f114508x = new Scroller(context);
        this.f114510y = VelocityTracker.obtain();
        this.f114474g = context.getResources().getDisplayMetrics().heightPixels;
        this.f114512z = new InterpolatorC35245b(InterpolatorC35245b.f133138b);
        this.f114459a = viewConfiguration.getScaledTouchSlop();
        this.f114502u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f114504v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f114467c1 = InterpolatorC35245b.m140257c(60.0f);
        this.f114461a1 = InterpolatorC35245b.m140257c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlClipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlClipChildren)) {
            super.setClipChildren(false);
        }
        InterfaceC33811d interfaceC33811d = f114423G1;
        if (interfaceC33811d != null) {
            interfaceC33811d.m136843a(context, this);
        }
        this.f114484l = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.SmartRefreshLayout_srlDragRate, this.f114484l);
        this.f114475g1 = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f114475g1);
        this.f114477h1 = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f114477h1);
        this.f114479i1 = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f114479i1);
        this.f114481j1 = typedArrayObtainStyledAttributes.getFloat(C30134R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f114481j1);
        this.f114427B = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableRefresh, this.f114427B);
        this.f114472f = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.SmartRefreshLayout_srlReboundDuration, this.f114472f);
        this.f114429C = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.f114429C);
        this.f114461a1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.SmartRefreshLayout_srlHeaderHeight, this.f114461a1);
        this.f114467c1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.SmartRefreshLayout_srlFooterHeight, this.f114467c1);
        this.f114471e1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f114471e1);
        this.f114473f1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.f114473f1);
        this.f114448R = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f114448R);
        this.f114449S = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f114449S);
        this.f114435F = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f114435F);
        this.f114436G = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f114436G);
        this.f114438I = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f114438I);
        this.f114441L = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f114441L);
        this.f114439J = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f114439J);
        this.f114442M = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f114442M);
        this.f114443N = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f114443N);
        this.f114444O = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f114444O);
        this.f114445P = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f114445P);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f114437H);
        this.f114437H = z11;
        this.f114437H = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z11);
        this.f114432D = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f114432D);
        this.f114434E = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f114434E);
        this.f114440K = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f114440K);
        this.f114494q = typedArrayObtainStyledAttributes.getResourceId(C30134R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f114494q);
        this.f114496r = typedArrayObtainStyledAttributes.getResourceId(C30134R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f114496r);
        this.f114498s = typedArrayObtainStyledAttributes.getResourceId(C30134R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f114498s);
        this.f114500t = typedArrayObtainStyledAttributes.getResourceId(C30134R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f114500t);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f114447Q);
        this.f114447Q = z12;
        this.f114457Y0.setNestedScrollingEnabled(z12);
        this.f114452V = this.f114452V || typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f114454W = this.f114454W || typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f114460a0 = this.f114460a0 || typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f114464b1 = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlHeaderHeight) ? C32952a.f126963i : this.f114464b1;
        this.f114469d1 = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_srlFooterHeight) ? C32952a.f126963i : this.f114469d1;
        int color = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f114425A = new int[]{color2, color};
            } else {
                this.f114425A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f114425A = new int[]{0, color};
        }
        if (this.f114442M && !this.f114452V && !this.f114429C) {
            this.f114429C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(@NonNull InterfaceC33809b interfaceC33809b) {
        f114421E1 = interfaceC33809b;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull InterfaceC33810c interfaceC33810c) {
        f114422F1 = interfaceC33810c;
    }

    public static void setDefaultRefreshInitializer(@NonNull InterfaceC33811d interfaceC33811d) {
        f114423G1 = interfaceC33811d;
    }

    /* renamed from: A0 */
    public void m121821A0(float f11) {
        RefreshState refreshState;
        if (this.f114433D1 == null) {
            if (f11 > 0.0f && ((refreshState = this.f114497r1) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                this.f114431C1 = new RunnableC30130k(f11, this.f114461a1);
                return;
            }
            if (f11 < 0.0f && (this.f114497r1 == RefreshState.Loading || ((this.f114437H && this.f114450T && this.f114451U && m121825C0(this.f114429C)) || (this.f114441L && !this.f114450T && m121825C0(this.f114429C) && this.f114497r1 != RefreshState.Refreshing)))) {
                this.f114431C1 = new RunnableC30130k(f11, -this.f114467c1);
            } else if (this.f114462b == 0 && this.f114439J) {
                this.f114431C1 = new RunnableC30130k(f11, 0);
            }
        }
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: B */
    public boolean mo121822B(int i11) {
        return mo121886q(i11, this.f114472f, (this.f114475g1 + this.f114479i1) / 2.0f, false);
    }

    /* renamed from: C0 */
    public boolean m121825C0(boolean z11) {
        return z11 && !this.f114442M;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: D */
    public InterfaceC32703g mo121826D(int i11) {
        this.f114500t = i11;
        return this;
    }

    /* renamed from: D0 */
    public boolean m121827D0(boolean z11, @Nullable InterfaceC32697a interfaceC32697a) {
        return z11 || this.f114442M || interfaceC32697a == null || interfaceC32697a.getSpinnerStyle() == C32953b.f126974f;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: E */
    public InterfaceC32703g mo121828E() {
        RefreshState refreshState;
        RefreshState refreshState2 = this.f114497r1;
        RefreshState refreshState3 = RefreshState.None;
        if (refreshState2 == refreshState3 && ((refreshState = this.f114499s1) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.f114499s1 = refreshState3;
        }
        if (refreshState2 == RefreshState.Refreshing) {
            mo121849V();
            return this;
        }
        if (refreshState2 == RefreshState.Loading) {
            mo121824C();
            return this;
        }
        if (this.f114495q1.mo121900a(0) == null) {
            m121831F0(refreshState3);
            return this;
        }
        if (this.f114497r1.isHeader) {
            m121831F0(RefreshState.PullDownCanceled);
            return this;
        }
        m121831F0(RefreshState.PullUpCanceled);
        return this;
    }

    /* renamed from: E0 */
    public void m121829E0(float f11) {
        RefreshState refreshState;
        float f12 = (!this.f114455W0 || this.f114445P || f11 >= 0.0f || this.f114489n1.mo133009h()) ? f11 : 0.0f;
        if (f12 > this.f114474g * 5 && getTag() == null && getTag(C30134R.id.srl_tag) == null) {
            float f13 = this.f114482k;
            int i11 = this.f114474g;
            if (f13 < i11 / 6.0f && this.f114480j < i11 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(C30134R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        RefreshState refreshState2 = this.f114497r1;
        if (refreshState2 == RefreshState.TwoLevel && f12 > 0.0f) {
            this.f114495q1.mo121910k(Math.min((int) f12, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f12 >= 0.0f) {
            int i12 = this.f114461a1;
            if (f12 < i12) {
                this.f114495q1.mo121910k((int) f12, true);
            } else {
                float f14 = this.f114475g1;
                if (f14 < 10.0f) {
                    f14 *= i12;
                }
                double d11 = f14 - i12;
                int iMax = Math.max((this.f114474g * 4) / 3, getHeight());
                int i13 = this.f114461a1;
                double d12 = iMax - i13;
                double dMax = Math.max(0.0f, (f12 - i13) * this.f114484l);
                double d13 = -dMax;
                if (d12 == 0.0d) {
                    d12 = 1.0d;
                }
                this.f114495q1.mo121910k(((int) Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / d12)), dMax)) + this.f114461a1, true);
            }
        } else if (f12 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.f114437H && this.f114450T && this.f114451U && m121825C0(this.f114429C)) || (this.f114441L && !this.f114450T && m121825C0(this.f114429C))))) {
            int i14 = this.f114467c1;
            if (f12 > (-i14)) {
                this.f114495q1.mo121910k((int) f12, true);
            } else {
                float f15 = this.f114477h1;
                if (f15 < 10.0f) {
                    f15 *= i14;
                }
                double d14 = f15 - i14;
                int iMax2 = Math.max((this.f114474g * 4) / 3, getHeight());
                int i15 = this.f114467c1;
                double d15 = iMax2 - i15;
                double d16 = -Math.min(0.0f, (i15 + f12) * this.f114484l);
                double d17 = -d16;
                if (d15 == 0.0d) {
                    d15 = 1.0d;
                }
                this.f114495q1.mo121910k(((int) (-Math.min(d14 * (1.0d - Math.pow(100.0d, d17 / d15)), d16))) - this.f114467c1, true);
            }
        } else if (f12 >= 0.0f) {
            float f16 = this.f114475g1;
            double d18 = f16 < 10.0f ? this.f114461a1 * f16 : f16;
            double dMax2 = Math.max(this.f114474g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.f114484l * f12);
            double d19 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.f114495q1.mo121910k((int) Math.min(d18 * (1.0d - Math.pow(100.0d, d19 / dMax2)), dMax3), true);
        } else {
            float f17 = this.f114477h1;
            double d21 = f17 < 10.0f ? this.f114467c1 * f17 : f17;
            double dMax4 = Math.max(this.f114474g / 2, getHeight());
            double d22 = -Math.min(0.0f, this.f114484l * f12);
            double d23 = -d22;
            if (dMax4 == 0.0d) {
                dMax4 = 1.0d;
            }
            this.f114495q1.mo121910k((int) (-Math.min(d21 * (1.0d - Math.pow(100.0d, d23 / dMax4)), d22)), true);
        }
        if (!this.f114441L || this.f114450T || !m121825C0(this.f114429C) || f12 >= 0.0f || (refreshState = this.f114497r1) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
            return;
        }
        if (this.f114449S) {
            this.f114431C1 = null;
            this.f114495q1.mo121900a(-this.f114467c1);
        }
        setStateDirectLoading(false);
        this.f114493p1.postDelayed(new RunnableC30125f(), this.f114472f);
    }

    /* renamed from: F0 */
    public void m121831F0(RefreshState refreshState) {
        RefreshState refreshState2 = this.f114497r1;
        if (refreshState2 == refreshState) {
            if (this.f114499s1 != refreshState2) {
                this.f114499s1 = refreshState2;
                return;
            }
            return;
        }
        this.f114497r1 = refreshState;
        this.f114499s1 = refreshState;
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        InterfaceC33813f interfaceC33813f = this.f114430C0;
        if (interfaceC32697a != null) {
            interfaceC32697a.mo121672h(this, refreshState2, refreshState);
        }
        if (interfaceC32697a2 != null) {
            interfaceC32697a2.mo121672h(this, refreshState2, refreshState);
        }
        if (interfaceC33813f != null) {
            interfaceC33813f.mo121672h(this, refreshState2, refreshState);
        }
        if (refreshState == RefreshState.LoadFinish) {
            this.f114513z1 = false;
        }
    }

    /* renamed from: G0 */
    public void m121833G0() {
        RefreshState refreshState = this.f114497r1;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.f114506w <= -1000 || this.f114462b <= getHeight() / 2) {
                if (this.f114488n) {
                    this.f114495q1.mo121906g();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorMo121900a = this.f114495q1.mo121900a(getHeight());
                if (valueAnimatorMo121900a != null) {
                    valueAnimatorMo121900a.setDuration(this.f114470e);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState == refreshState2 || (this.f114437H && this.f114450T && this.f114451U && this.f114462b < 0 && m121825C0(this.f114429C))) {
            int i11 = this.f114462b;
            int i12 = this.f114467c1;
            if (i11 < (-i12)) {
                this.f114495q1.mo121900a(-i12);
                return;
            } else {
                if (i11 > 0) {
                    this.f114495q1.mo121900a(0);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState3 = this.f114497r1;
        RefreshState refreshState4 = RefreshState.Refreshing;
        if (refreshState3 == refreshState4) {
            int i13 = this.f114462b;
            int i14 = this.f114461a1;
            if (i13 > i14) {
                this.f114495q1.mo121900a(i14);
                return;
            } else {
                if (i13 < 0) {
                    this.f114495q1.mo121900a(0);
                    return;
                }
                return;
            }
        }
        if (refreshState3 == RefreshState.PullDownToRefresh) {
            this.f114495q1.mo121914o(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState3 == RefreshState.PullUpToLoad) {
            this.f114495q1.mo121914o(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToRefresh) {
            this.f114495q1.mo121914o(refreshState4);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToLoad) {
            this.f114495q1.mo121914o(refreshState2);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
            this.f114495q1.mo121914o(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState3 == RefreshState.RefreshReleased) {
            if (this.f114433D1 == null) {
                this.f114495q1.mo121900a(this.f114461a1);
            }
        } else if (refreshState3 == RefreshState.LoadReleased) {
            if (this.f114433D1 == null) {
                this.f114495q1.mo121900a(-this.f114467c1);
            }
        } else {
            if (refreshState3 == RefreshState.LoadFinish || this.f114462b == 0) {
                return;
            }
            this.f114495q1.mo121900a(0);
        }
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: H */
    public InterfaceC32703g mo121834H(int i11) {
        this.f114472f = i11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: J */
    public InterfaceC32703g mo121837J(@NonNull View view, int i11, int i12) {
        InterfaceC32698b interfaceC32698b = this.f114489n1;
        if (interfaceC32698b != null) {
            super.removeView(interfaceC32698b.getView());
        }
        if (i11 == 0) {
            i11 = -1;
        }
        if (i12 == 0) {
            i12 = -1;
        }
        C30132m c30132m = new C30132m(i11, i12);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof C30132m) {
            c30132m = (C30132m) layoutParams;
        }
        super.addView(view, getChildCount(), c30132m);
        this.f114489n1 = new C37309a(view);
        if (this.f114511y1) {
            View viewFindViewById = findViewById(this.f114494q);
            View viewFindViewById2 = findViewById(this.f114496r);
            this.f114489n1.mo133004c(this.f114446P0);
            this.f114489n1.mo133003b(this.f114445P);
            this.f114489n1.mo133008g(this.f114495q1, viewFindViewById, viewFindViewById2);
        }
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a != null && interfaceC32697a.getSpinnerStyle().f126979b) {
            super.bringChildToFront(this.f114485l1.getView());
        }
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        if (interfaceC32697a2 != null && interfaceC32697a2.getSpinnerStyle().f126979b) {
            super.bringChildToFront(this.f114487m1.getView());
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: L */
    public InterfaceC32703g mo121839L(float f11) {
        this.f114475g1 = f11;
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a == null || !this.f114511y1) {
            this.f114464b1 = this.f114464b1.m133997c();
            return this;
        }
        if (f11 < 10.0f) {
            f11 *= this.f114461a1;
        }
        interfaceC32697a.mo121650d(this.f114495q1, this.f114461a1, (int) f11);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: M */
    public boolean mo121840M() {
        return mo121886q(this.f114511y1 ? 0 : 400, this.f114472f, (this.f114475g1 + this.f114479i1) / 2.0f, false);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: N */
    public InterfaceC32703g mo121841N(InterfaceC33812e interfaceC33812e) {
        this.f114466c0 = interfaceC33812e;
        this.f114429C = this.f114429C || !(this.f114452V || interfaceC33812e == null);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: P */
    public InterfaceC32703g mo121843P(@NonNull Interpolator interpolator) {
        this.f114512z = interpolator;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: Q */
    public InterfaceC32703g mo121844Q(boolean z11) {
        this.f114449S = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: R */
    public InterfaceC32703g mo121845R(@NonNull InterfaceC32700d interfaceC32700d, int i11, int i12) {
        InterfaceC32697a interfaceC32697a;
        InterfaceC32697a interfaceC32697a2 = this.f114485l1;
        if (interfaceC32697a2 != null) {
            super.removeView(interfaceC32697a2.getView());
        }
        this.f114485l1 = interfaceC32700d;
        this.f114503u1 = 0;
        this.f114507w1 = false;
        this.f114464b1 = C32952a.f126957c;
        if (i11 == 0) {
            i11 = -1;
        }
        if (i12 == 0) {
            i12 = -2;
        }
        C30132m c30132m = new C30132m(i11, i12);
        ViewGroup.LayoutParams layoutParams = interfaceC32700d.getView().getLayoutParams();
        if (layoutParams instanceof C30132m) {
            c30132m = (C30132m) layoutParams;
        }
        if (this.f114485l1.getSpinnerStyle().f126979b) {
            super.addView(this.f114485l1.getView(), getChildCount(), c30132m);
        } else {
            super.addView(this.f114485l1.getView(), 0, c30132m);
        }
        int[] iArr = this.f114425A;
        if (iArr != null && (interfaceC32697a = this.f114485l1) != null) {
            interfaceC32697a.setPrimaryColors(iArr);
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: S */
    public boolean mo121846S() {
        return mo121879m0(0, this.f114472f, (this.f114477h1 + this.f114481j1) / 2.0f, true);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: U */
    public InterfaceC32703g mo121848U(InterfaceC33815h interfaceC33815h) {
        this.f114463b0 = interfaceC33815h;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: Y */
    public InterfaceC32703g mo121852Y(int i11) {
        this.f114496r = i11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: Z */
    public InterfaceC32703g mo121853Z(int i11) {
        if (i11 != this.f114461a1) {
            C32952a c32952a = this.f114464b1;
            C32952a c32952a2 = C32952a.f126966l;
            if (c32952a.m133995a(c32952a2)) {
                this.f114461a1 = i11;
                InterfaceC32697a interfaceC32697a = this.f114485l1;
                if (interfaceC32697a != null && this.f114511y1 && this.f114464b1.f126971b) {
                    C32953b spinnerStyle = interfaceC32697a.getSpinnerStyle();
                    if (spinnerStyle != C32953b.f126976h && !spinnerStyle.f126980c) {
                        View view = this.f114485l1.getView();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f114424H1;
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.f114461a1 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                        int i12 = marginLayoutParams.leftMargin;
                        int i13 = (marginLayoutParams.topMargin + this.f114471e1) - (spinnerStyle == C32953b.f126972d ? this.f114461a1 : 0);
                        view.layout(i12, i13, view.getMeasuredWidth() + i12, view.getMeasuredHeight() + i13);
                    }
                    float f11 = this.f114475g1;
                    if (f11 < 10.0f) {
                        f11 *= this.f114461a1;
                    }
                    this.f114464b1 = c32952a2;
                    this.f114485l1.mo121650d(this.f114495q1, this.f114461a1, (int) f11);
                    return this;
                }
                this.f114464b1 = C32952a.f126965k;
            }
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: a */
    public InterfaceC32703g mo121854a(boolean z11) {
        RefreshState refreshState = this.f114497r1;
        if (refreshState == RefreshState.Refreshing && z11) {
            mo121842O();
            return this;
        }
        if (refreshState == RefreshState.Loading && z11) {
            mo121838K();
            return this;
        }
        if (this.f114450T != z11) {
            this.f114450T = z11;
            InterfaceC32697a interfaceC32697a = this.f114487m1;
            if (interfaceC32697a instanceof InterfaceC32699c) {
                if (((InterfaceC32699c) interfaceC32697a).mo121671a(z11)) {
                    this.f114451U = true;
                    if (this.f114450T && this.f114437H && this.f114462b > 0 && this.f114487m1.getSpinnerStyle() == C32953b.f126972d && m121825C0(this.f114429C) && m121827D0(this.f114427B, this.f114485l1)) {
                        this.f114487m1.getView().setTranslationY(this.f114462b);
                        return this;
                    }
                } else {
                    this.f114451U = false;
                    new RuntimeException("Footer:" + this.f114487m1 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: a0 */
    public boolean mo121855a0() {
        return mo121886q(this.f114511y1 ? 0 : 400, this.f114472f, (this.f114475g1 + this.f114479i1) / 2.0f, true);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: b */
    public InterfaceC32703g mo121856b(boolean z11) {
        this.f114445P = z11;
        InterfaceC32698b interfaceC32698b = this.f114489n1;
        if (interfaceC32698b != null) {
            interfaceC32698b.mo133003b(z11);
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: b0 */
    public InterfaceC32703g mo121857b0(boolean z11) {
        this.f114435F = z11;
        this.f114454W = true;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: c */
    public InterfaceC32703g mo121858c(InterfaceC33818k interfaceC33818k) {
        this.f114446P0 = interfaceC33818k;
        InterfaceC32698b interfaceC32698b = this.f114489n1;
        if (interfaceC32698b != null) {
            interfaceC32698b.mo133004c(interfaceC33818k);
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: c0 */
    public InterfaceC32703g mo121859c0(boolean z11) {
        this.f114441L = z11;
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f114508x.getCurrY();
        if (this.f114508x.computeScrollOffset()) {
            int finalY = this.f114508x.getFinalY();
            if ((finalY >= 0 || !((this.f114427B || this.f114440K) && this.f114489n1.mo133011j())) && (finalY <= 0 || !((this.f114429C || this.f114440K) && this.f114489n1.mo133009h()))) {
                this.f114426A1 = true;
                invalidate();
            } else {
                if (this.f114426A1) {
                    m121821A0(finalY > 0 ? -this.f114508x.getCurrVelocity() : this.f114508x.getCurrVelocity());
                }
                this.f114508x.forceFinished(true);
            }
        }
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: d */
    public boolean mo121860d() {
        return this.f114497r1 == RefreshState.Refreshing;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: d0 */
    public InterfaceC32703g mo121861d0(boolean z11) {
        this.f114434E = z11;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00dc, code lost:
    
        if (r2.isFooter == false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        RefreshState refreshState;
        char c11;
        InterfaceC32697a interfaceC32697a;
        InterfaceC32697a interfaceC32697a2;
        int actionMasked = motionEvent.getActionMasked();
        int i11 = 0;
        boolean z11 = actionMasked == 6;
        int actionIndex = z11 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x11 = 0.0f;
        float y11 = 0.0f;
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (actionIndex != i12) {
                x11 += motionEvent.getX(i12);
                y11 += motionEvent.getY(i12);
            }
        }
        if (z11) {
            pointerCount--;
        }
        float f11 = pointerCount;
        float f12 = x11 / f11;
        float f13 = y11 / f11;
        if ((actionMasked == 6 || actionMasked == 5) && this.f114488n) {
            this.f114478i += f13 - this.f114482k;
        }
        this.f114480j = f12;
        this.f114482k = f13;
        if (this.f114455W0) {
            int i13 = this.f114453V0;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i13 == this.f114453V0) {
                int i14 = (int) this.f114480j;
                int width = getWidth();
                float f14 = this.f114480j / (width != 0 ? width : 1);
                if (m121825C0(this.f114427B) && this.f114462b > 0 && (interfaceC32697a2 = this.f114485l1) != null && interfaceC32697a2.mo121682g()) {
                    this.f114485l1.mo121681e(f14, i14, width);
                    return zDispatchTouchEvent;
                }
                if (m121825C0(this.f114429C) && this.f114462b < 0 && (interfaceC32697a = this.f114487m1) != null && interfaceC32697a.mo121682g()) {
                    this.f114487m1.mo121681e(f14, i14, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (isEnabled() && (this.f114427B || this.f114429C || this.f114440K)) {
            if (this.f114507w1) {
                RefreshState refreshState2 = this.f114497r1;
                if ((!refreshState2.isOpening && !refreshState2.isFinishing) || !refreshState2.isHeader) {
                    if (this.f114509x1) {
                        RefreshState refreshState3 = this.f114497r1;
                        if (!refreshState3.isOpening) {
                            if (refreshState3.isFinishing) {
                            }
                        }
                    }
                    if (!m121823B0(actionMasked)) {
                        RefreshState refreshState4 = this.f114497r1;
                        if (!refreshState4.isFinishing && ((refreshState4 != (refreshState = RefreshState.Loading) || !this.f114449S) && (refreshState4 != RefreshState.Refreshing || !this.f114448R))) {
                            if (actionMasked == 0) {
                                this.f114506w = 0;
                                this.f114510y.addMovement(motionEvent);
                                this.f114508x.forceFinished(true);
                                this.f114476h = f12;
                                this.f114478i = f13;
                                this.f114465c = 0;
                                this.f114468d = this.f114462b;
                                this.f114488n = false;
                                this.f114492p = false;
                                this.f114490o = super.dispatchTouchEvent(motionEvent);
                                if (this.f114497r1 == RefreshState.TwoLevel && this.f114478i < getMeasuredHeight() * (1.0f - this.f114483k1)) {
                                    this.f114486m = 'h';
                                    return this.f114490o;
                                }
                                InterfaceC32698b interfaceC32698b = this.f114489n1;
                                if (interfaceC32698b != null) {
                                    interfaceC32698b.mo133005d(motionEvent);
                                }
                                return true;
                            }
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    float f15 = f12 - this.f114476h;
                                    float f16 = f13 - this.f114478i;
                                    this.f114510y.addMovement(motionEvent);
                                    if (!this.f114488n && !this.f114492p && (c11 = this.f114486m) != 'h' && this.f114489n1 != null) {
                                        if (c11 == 'v' || (Math.abs(f16) >= this.f114459a && Math.abs(f15) < Math.abs(f16))) {
                                            this.f114486m = 'v';
                                            if (f16 > 0.0f && (this.f114462b < 0 || ((this.f114440K || this.f114427B) && this.f114489n1.mo133011j()))) {
                                                this.f114488n = true;
                                                this.f114478i = f13 - this.f114459a;
                                            } else if (f16 < 0.0f && (this.f114462b > 0 || ((this.f114440K || this.f114429C) && ((this.f114497r1 == refreshState && this.f114513z1) || this.f114489n1.mo133009h())))) {
                                                this.f114488n = true;
                                                this.f114478i = this.f114459a + f13;
                                            }
                                            if (this.f114488n) {
                                                f16 = f13 - this.f114478i;
                                                if (this.f114490o) {
                                                    motionEvent.setAction(3);
                                                    super.dispatchTouchEvent(motionEvent);
                                                }
                                                InterfaceC32702f interfaceC32702f = this.f114495q1;
                                                int i15 = this.f114462b;
                                                interfaceC32702f.mo121914o((i15 > 0 || (i15 == 0 && f16 > 0.0f)) ? RefreshState.PullDownToRefresh : RefreshState.PullUpToLoad);
                                                ViewParent parent = getParent();
                                                if (parent instanceof ViewGroup) {
                                                    ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                                }
                                            }
                                        } else if (Math.abs(f15) >= this.f114459a && Math.abs(f15) > Math.abs(f16) && this.f114486m != 'v') {
                                            this.f114486m = 'h';
                                        }
                                    }
                                    if (this.f114488n) {
                                        int i16 = ((int) f16) + this.f114468d;
                                        RefreshState refreshState5 = this.f114499s1;
                                        if ((refreshState5.isHeader && (i16 < 0 || this.f114465c < 0)) || (refreshState5.isFooter && (i16 > 0 || this.f114465c > 0))) {
                                            this.f114465c = i16;
                                            long eventTime = motionEvent.getEventTime();
                                            if (this.f114428B1 == null) {
                                                MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f114476h + f15, this.f114478i, 0);
                                                this.f114428B1 = motionEventObtain;
                                                super.dispatchTouchEvent(motionEventObtain);
                                            }
                                            MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f114476h + f15, this.f114478i + i16, 0);
                                            super.dispatchTouchEvent(motionEventObtain2);
                                            if (this.f114513z1 && f16 > this.f114459a && this.f114462b < 0) {
                                                this.f114513z1 = false;
                                            }
                                            if (i16 > 0 && ((this.f114440K || this.f114427B) && this.f114489n1.mo133011j())) {
                                                this.f114482k = f13;
                                                this.f114478i = f13;
                                                this.f114468d = 0;
                                                this.f114495q1.mo121914o(RefreshState.PullDownToRefresh);
                                            } else if (i16 >= 0 || !((this.f114440K || this.f114429C) && this.f114489n1.mo133009h())) {
                                                i11 = i16;
                                            } else {
                                                this.f114482k = f13;
                                                this.f114478i = f13;
                                                this.f114468d = 0;
                                                this.f114495q1.mo121914o(RefreshState.PullUpToLoad);
                                            }
                                            RefreshState refreshState6 = this.f114499s1;
                                            if ((refreshState6.isHeader && i11 < 0) || (refreshState6.isFooter && i11 > 0)) {
                                                if (this.f114462b != 0) {
                                                    m121829E0(0.0f);
                                                }
                                                return true;
                                            }
                                            if (this.f114428B1 != null) {
                                                this.f114428B1 = null;
                                                motionEventObtain2.setAction(3);
                                                super.dispatchTouchEvent(motionEventObtain2);
                                            }
                                            motionEventObtain2.recycle();
                                            i16 = i11;
                                        }
                                        m121829E0(i16);
                                        return true;
                                    }
                                    if (this.f114513z1 && f16 > this.f114459a && this.f114462b < 0) {
                                        this.f114513z1 = false;
                                    }
                                } else if (actionMasked == 3) {
                                }
                                return super.dispatchTouchEvent(motionEvent);
                            }
                            this.f114510y.addMovement(motionEvent);
                            this.f114510y.computeCurrentVelocity(1000, this.f114504v);
                            this.f114506w = (int) this.f114510y.getYVelocity();
                            m121835H0(0.0f);
                            this.f114510y.clear();
                            this.f114486m = 'n';
                            MotionEvent motionEvent2 = this.f114428B1;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                                this.f114428B1 = null;
                                long eventTime2 = motionEvent.getEventTime();
                                MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f114476h, f13, 0);
                                super.dispatchTouchEvent(motionEventObtain3);
                                motionEventObtain3.recycle();
                            }
                            m121833G0();
                            if (this.f114488n) {
                                this.f114488n = false;
                                return true;
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    }
                    return false;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j11) {
        Paint paint;
        Paint paint2;
        InterfaceC32698b interfaceC32698b = this.f114489n1;
        View view2 = interfaceC32698b != null ? interfaceC32698b.getView() : null;
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a != null && interfaceC32697a.getView() == view) {
            if (!m121825C0(this.f114427B) || (!this.f114438I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.f114462b, view.getTop());
                int i11 = this.f114503u1;
                if (i11 != 0 && (paint2 = this.f114491o1) != null) {
                    paint2.setColor(i11);
                    if (this.f114485l1.getSpinnerStyle().f126980c) {
                        iMax = view.getBottom();
                    } else if (this.f114485l1.getSpinnerStyle() == C32953b.f126972d) {
                        iMax = view.getBottom() + this.f114462b;
                    }
                    int i12 = iMax;
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), i12, this.f114491o1);
                    iMax = i12;
                }
                if ((this.f114432D && this.f114485l1.getSpinnerStyle() == C32953b.f126974f) || this.f114485l1.getSpinnerStyle().f126980c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j11);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        if (interfaceC32697a2 != null && interfaceC32697a2.getView() == view) {
            if (!m121825C0(this.f114429C) || (!this.f114438I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f114462b, view.getBottom());
                int i13 = this.f114505v1;
                if (i13 != 0 && (paint = this.f114491o1) != null) {
                    paint.setColor(i13);
                    if (this.f114487m1.getSpinnerStyle().f126980c) {
                        iMin = view.getTop();
                    } else if (this.f114487m1.getSpinnerStyle() == C32953b.f126972d) {
                        iMin = view.getTop() + this.f114462b;
                    }
                    int i14 = iMin;
                    canvas.drawRect(0.0f, i14, getWidth(), view.getBottom(), this.f114491o1);
                    iMin = i14;
                }
                if ((this.f114434E && this.f114487m1.getSpinnerStyle() == C32953b.f126974f) || this.f114487m1.getSpinnerStyle().f126980c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j11);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j11);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: e */
    public InterfaceC32703g mo121862e(boolean z11) {
        this.f114448R = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: e0 */
    public InterfaceC32703g mo121863e0(InterfaceC33813f interfaceC33813f) {
        this.f114430C0 = interfaceC33813f;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: f */
    public InterfaceC32703g mo121864f(InterfaceC33816i interfaceC33816i) {
        this.f114463b0 = interfaceC33816i;
        this.f114466c0 = interfaceC33816i;
        this.f114429C = this.f114429C || !(this.f114452V || interfaceC33816i == null);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: f0 */
    public InterfaceC32703g mo121865f0(boolean z11) {
        this.f114437H = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: g */
    public InterfaceC32703g mo121866g(InterfaceC33814g interfaceC33814g) {
        mo121863e0(new C33819l(interfaceC33814g, this));
        return this;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C30132m(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f114458Z0.getNestedScrollAxes();
    }

    @Override // e20.InterfaceC32703g
    @Nullable
    public InterfaceC32699c getRefreshFooter() {
        InterfaceC32697a interfaceC32697a = this.f114487m1;
        if (interfaceC32697a instanceof InterfaceC32699c) {
            return (InterfaceC32699c) interfaceC32697a;
        }
        return null;
    }

    @Override // e20.InterfaceC32703g
    @Nullable
    public InterfaceC32700d getRefreshHeader() {
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a instanceof InterfaceC32700d) {
            return (InterfaceC32700d) interfaceC32697a;
        }
        return null;
    }

    @Override // e20.InterfaceC32703g
    @NonNull
    public RefreshState getState() {
        return this.f114497r1;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: h */
    public InterfaceC32703g mo121868h(float f11) {
        this.f114481j1 = f11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: h0 */
    public InterfaceC32703g mo121869h0(int i11, boolean z11, Boolean bool) {
        int i12 = i11 >> 16;
        int i13 = (i11 << 16) >> 16;
        RunnableC30126g runnableC30126g = new RunnableC30126g(i12, bool, z11);
        if (i13 > 0) {
            this.f114493p1.postDelayed(runnableC30126g, i13);
            return this;
        }
        runnableC30126g.run();
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: i */
    public boolean mo121870i(int i11) {
        return mo121879m0(i11, this.f114472f, (this.f114477h1 + this.f114481j1) / 2.0f, false);
    }

    @Override // e20.InterfaceC32703g
    public boolean isLoading() {
        return this.f114497r1 == RefreshState.Loading;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        if (this.f114447Q) {
            return this.f114440K || this.f114427B || this.f114429C;
        }
        return false;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: j */
    public InterfaceC32703g mo121872j(boolean z11) {
        this.f114436G = z11;
        this.f114460a0 = true;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: j0 */
    public InterfaceC32703g mo121873j0(boolean z11) {
        this.f114439J = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: k0 */
    public InterfaceC32703g mo121875k0(int i11) {
        this.f114473f1 = i11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: l */
    public InterfaceC32703g mo121876l(int i11) {
        this.f114494q = i11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: l0 */
    public InterfaceC32703g mo121877l0(float f11) {
        this.f114477h1 = f11;
        InterfaceC32697a interfaceC32697a = this.f114487m1;
        if (interfaceC32697a == null || !this.f114511y1) {
            this.f114469d1 = this.f114469d1.m133997c();
            return this;
        }
        if (f11 < 10.0f) {
            f11 *= this.f114467c1;
        }
        interfaceC32697a.mo121650d(this.f114495q1, this.f114467c1, (int) f11);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: m */
    public InterfaceC32703g mo121878m(boolean z11) {
        this.f114440K = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: m0 */
    public boolean mo121879m0(int i11, int i12, float f11, boolean z11) {
        if (this.f114497r1 != RefreshState.None || !m121825C0(this.f114429C) || this.f114450T) {
            return false;
        }
        RunnableC30129j runnableC30129j = new RunnableC30129j(i12, f11, z11);
        setViceState(RefreshState.Loading);
        if (i11 > 0) {
            this.f114493p1.postDelayed(runnableC30129j, i11);
            return true;
        }
        runnableC30129j.run();
        return true;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: n */
    public InterfaceC32703g mo121880n(int i11) {
        if (i11 != this.f114467c1) {
            C32952a c32952a = this.f114469d1;
            C32952a c32952a2 = C32952a.f126966l;
            if (c32952a.m133995a(c32952a2)) {
                this.f114467c1 = i11;
                InterfaceC32697a interfaceC32697a = this.f114487m1;
                if (interfaceC32697a != null && this.f114511y1 && this.f114469d1.f126971b) {
                    C32953b spinnerStyle = interfaceC32697a.getSpinnerStyle();
                    if (spinnerStyle != C32953b.f126976h && !spinnerStyle.f126980c) {
                        View view = this.f114487m1.getView();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f114424H1;
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.f114467c1 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                        int i12 = marginLayoutParams.leftMargin;
                        int measuredHeight = ((marginLayoutParams.topMargin + getMeasuredHeight()) - this.f114473f1) - (spinnerStyle != C32953b.f126972d ? this.f114467c1 : 0);
                        view.layout(i12, measuredHeight, view.getMeasuredWidth() + i12, view.getMeasuredHeight() + measuredHeight);
                    }
                    float f11 = this.f114477h1;
                    if (f11 < 10.0f) {
                        f11 *= this.f114467c1;
                    }
                    this.f114469d1 = c32952a2;
                    this.f114487m1.mo121650d(this.f114495q1, this.f114467c1, (int) f11);
                    return this;
                }
                this.f114469d1 = C32952a.f126965k;
            }
        }
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: n0 */
    public InterfaceC32703g mo121881n0(boolean z11) {
        this.f114427B = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: o0 */
    public InterfaceC32703g mo121883o0(int i11, boolean z11, boolean z12) {
        int i12 = i11 >> 16;
        int i13 = (i11 << 16) >> 16;
        RunnableC30127h runnableC30127h = new RunnableC30127h(i12, z12, z11);
        if (i13 > 0) {
            this.f114493p1.postDelayed(runnableC30127h, i13);
            return this;
        }
        runnableC30127h.run();
        return this;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        boolean z11;
        float f11;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z12 = isInEditMode() && this.f114438I;
        int childCount = super.getChildCount();
        int i17 = 0;
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (i17 < childCount) {
            View childAt = super.getChildAt(i17);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(C30134R.id.srl_tag))) {
                z11 = z12;
            } else {
                InterfaceC32697a interfaceC32697a = this.f114485l1;
                if (interfaceC32697a == null || interfaceC32697a.getView() != childAt) {
                    z11 = z12;
                    f11 = 10.0f;
                } else {
                    View view = this.f114485l1.getView();
                    f11 = 10.0f;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f114424H1;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax = this.f114461a1;
                    C32952a c32952a = this.f114464b1;
                    z11 = z12;
                    if (c32952a.f126970a < C32952a.f126963i.f126970a) {
                        int i18 = layoutParams.height;
                        if (i18 > 0) {
                            int i19 = i18 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            C32952a c32952a2 = C32952a.f126961g;
                            if (c32952a.m133995a(c32952a2)) {
                                this.f114461a1 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f114464b1 = c32952a2;
                            }
                            iMax = i19;
                        } else if (i18 == -2 && (this.f114485l1.getSpinnerStyle() != C32953b.f126976h || !this.f114464b1.f126971b)) {
                            int iMax2 = Math.max((View.MeasureSpec.getSize(i12) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax2, Integer.MIN_VALUE));
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax2) {
                                    C32952a c32952a3 = this.f114464b1;
                                    C32952a c32952a4 = C32952a.f126959e;
                                    if (c32952a3.m133995a(c32952a4)) {
                                        this.f114461a1 = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f114464b1 = c32952a4;
                                    }
                                }
                                iMax = -1;
                            }
                        }
                    }
                    if (this.f114485l1.getSpinnerStyle() == C32953b.f126976h) {
                        iMax = View.MeasureSpec.getSize(i12);
                        i16 = -1;
                        i15 = 0;
                    } else {
                        if (!this.f114485l1.getSpinnerStyle().f126980c || z11) {
                            i15 = 0;
                        } else {
                            i15 = 0;
                            iMax = Math.max(0, m121825C0(this.f114427B) ? this.f114462b : 0);
                        }
                        i16 = -1;
                    }
                    if (iMax != i16) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i15), 1073741824));
                    }
                    C32952a c32952a5 = this.f114464b1;
                    if (!c32952a5.f126971b) {
                        float f12 = this.f114475g1;
                        if (f12 < 10.0f) {
                            f12 *= this.f114461a1;
                        }
                        this.f114464b1 = c32952a5.m133996b();
                        this.f114485l1.mo121650d(this.f114495q1, this.f114461a1, (int) f12);
                    }
                    if (z11 && m121825C0(this.f114427B)) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                InterfaceC32697a interfaceC32697a2 = this.f114487m1;
                if (interfaceC32697a2 != null && interfaceC32697a2.getView() == childAt) {
                    View view2 = this.f114487m1.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f114424H1;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int iMax3 = this.f114467c1;
                    C32952a c32952a6 = this.f114469d1;
                    if (c32952a6.f126970a < C32952a.f126963i.f126970a) {
                        int i21 = layoutParams2.height;
                        if (i21 > 0) {
                            iMax3 = marginLayoutParams2.bottomMargin + i21 + marginLayoutParams2.topMargin;
                            C32952a c32952a7 = C32952a.f126961g;
                            if (c32952a6.m133995a(c32952a7)) {
                                this.f114467c1 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f114469d1 = c32952a7;
                            }
                        } else if (i21 == -2 && (this.f114487m1.getSpinnerStyle() != C32953b.f126976h || !this.f114469d1.f126971b)) {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i12) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4) {
                                    C32952a c32952a8 = this.f114469d1;
                                    C32952a c32952a9 = C32952a.f126959e;
                                    if (c32952a8.m133995a(c32952a9)) {
                                        this.f114467c1 = measuredHeight3 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f114469d1 = c32952a9;
                                    }
                                }
                                iMax3 = -1;
                            }
                        }
                    }
                    if (this.f114487m1.getSpinnerStyle() == C32953b.f126976h) {
                        iMax3 = View.MeasureSpec.getSize(i12);
                        i14 = -1;
                        i13 = 0;
                    } else {
                        if (!this.f114487m1.getSpinnerStyle().f126980c || z11) {
                            i13 = 0;
                        } else {
                            i13 = 0;
                            iMax3 = Math.max(0, m121825C0(this.f114429C) ? -this.f114462b : 0);
                        }
                        i14 = -1;
                    }
                    if (iMax3 != i14) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax3 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i13), 1073741824));
                    }
                    C32952a c32952a10 = this.f114469d1;
                    if (!c32952a10.f126971b) {
                        float f13 = this.f114477h1;
                        if (f13 < f11) {
                            f13 *= this.f114467c1;
                        }
                        this.f114469d1 = c32952a10.m133996b();
                        this.f114487m1.mo121650d(this.f114495q1, this.f114467c1, (int) f13);
                    }
                    if (z11 && m121825C0(this.f114429C)) {
                        measuredWidth += view2.getMeasuredWidth();
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                InterfaceC32698b interfaceC32698b = this.f114489n1;
                if (interfaceC32698b != null && interfaceC32698b.getView() == childAt) {
                    View view3 = this.f114489n1.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f114424H1;
                    view3.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((z11 && (this.f114485l1 != null && m121825C0(this.f114427B) && m121827D0(this.f114435F, this.f114485l1))) ? this.f114461a1 : 0) + ((z11 && (this.f114487m1 != null && m121825C0(this.f114429C) && m121827D0(this.f114436G, this.f114487m1))) ? this.f114467c1 : 0), layoutParams3.height));
                    measuredWidth += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    measuredHeight += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i17++;
            z12 = z11;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i11), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i12));
        this.f114480j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f11, float f12, boolean z11) {
        return this.f114457Y0.dispatchNestedFling(f11, f12, z11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f11, float f12) {
        return (this.f114513z1 && f12 > 0.0f) || m121835H0(-f12) || this.f114457Y0.dispatchNestedPreFling(f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr) {
        int i13 = this.f114453V0;
        int i14 = 0;
        if (i12 * i13 > 0) {
            if (Math.abs(i12) > Math.abs(this.f114453V0)) {
                int i15 = this.f114453V0;
                this.f114453V0 = 0;
                i14 = i15;
            } else {
                this.f114453V0 -= i12;
                i14 = i12;
            }
            m121829E0(this.f114453V0);
        } else if (i12 > 0 && this.f114513z1) {
            int i16 = i13 - i12;
            this.f114453V0 = i16;
            m121829E0(i16);
            i14 = i12;
        }
        this.f114457Y0.dispatchNestedPreScroll(i11, i12 - i14, iArr, null);
        iArr[1] = iArr[1] + i14;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14) {
        InterfaceC33818k interfaceC33818k;
        ViewParent parent;
        InterfaceC33818k interfaceC33818k2;
        boolean zDispatchNestedScroll = this.f114457Y0.dispatchNestedScroll(i11, i12, i13, i14, this.f114456X0);
        int i15 = i14 + this.f114456X0[1];
        if ((i15 < 0 && ((this.f114427B || this.f114440K) && (this.f114453V0 != 0 || (interfaceC33818k2 = this.f114446P0) == null || interfaceC33818k2.mo136854b(this.f114489n1.getView())))) || (i15 > 0 && ((this.f114429C || this.f114440K) && (this.f114453V0 != 0 || (interfaceC33818k = this.f114446P0) == null || interfaceC33818k.mo136853a(this.f114489n1.getView()))))) {
            RefreshState refreshState = this.f114499s1;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.f114495q1.mo121914o(i15 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!zDispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i16 = this.f114453V0 - i15;
            this.f114453V0 = i16;
            m121829E0(i16);
        }
        if (!this.f114513z1 || i12 >= 0) {
            return;
        }
        this.f114513z1 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i11) {
        this.f114458Z0.onNestedScrollAccepted(view, view2, i11);
        this.f114457Y0.startNestedScroll(i11 & 2);
        this.f114453V0 = this.f114462b;
        this.f114455W0 = true;
        m121823B0(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        this.f114458Z0.onStopNestedScroll(view);
        this.f114455W0 = false;
        this.f114453V0 = 0;
        m121833G0();
        this.f114457Y0.stopNestedScroll();
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: q */
    public boolean mo121886q(int i11, int i12, float f11, boolean z11) {
        if (this.f114497r1 != RefreshState.None || !m121825C0(this.f114427B)) {
            return false;
        }
        RunnableC30128i runnableC30128i = new RunnableC30128i(i12, f11, z11);
        setViceState(RefreshState.Refreshing);
        if (i11 > 0) {
            this.f114493p1.postDelayed(runnableC30128i, i11);
            return true;
        }
        runnableC30128i.run();
        return true;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: q0 */
    public InterfaceC32703g mo121887q0(float f11) {
        this.f114484l = f11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: r */
    public InterfaceC32703g mo121888r(float f11) {
        this.f114479i1 = f11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: r0 */
    public InterfaceC32703g mo121889r0(int i11) {
        this.f114471e1 = i11;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z11) {
        if (ViewCompat.isNestedScrollingEnabled(this.f114489n1.mo133010i())) {
            this.f114492p = z11;
            super.requestDisallowInterceptTouchEvent(z11);
        }
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: s */
    public InterfaceC32703g mo121890s(boolean z11) {
        this.f114442M = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: s0 */
    public InterfaceC32703g mo121891s0(int i11) {
        this.f114498s = i11;
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z11) {
        this.f114447Q = z11;
        this.f114457Y0.setNestedScrollingEnabled(z11);
    }

    @Override // e20.InterfaceC32703g
    public InterfaceC32703g setPrimaryColors(@ColorInt int... iArr) {
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a != null) {
            interfaceC32697a.setPrimaryColors(iArr);
        }
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        if (interfaceC32697a2 != null) {
            interfaceC32697a2.setPrimaryColors(iArr);
        }
        this.f114425A = iArr;
        return this;
    }

    public void setStateDirectLoading(boolean z11) {
        RefreshState refreshState = this.f114497r1;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.f114501t1 = System.currentTimeMillis();
            this.f114513z1 = true;
            m121831F0(refreshState2);
            InterfaceC33812e interfaceC33812e = this.f114466c0;
            if (interfaceC33812e != null) {
                if (z11) {
                    interfaceC33812e.mo136844b(this);
                }
            } else if (this.f114430C0 == null) {
                mo121893u(2000);
            }
            InterfaceC32697a interfaceC32697a = this.f114487m1;
            if (interfaceC32697a != null) {
                float f11 = this.f114477h1;
                if (f11 < 10.0f) {
                    f11 *= this.f114467c1;
                }
                interfaceC32697a.mo121652k(this, this.f114467c1, (int) f11);
            }
            InterfaceC33813f interfaceC33813f = this.f114430C0;
            if (interfaceC33813f == null || !(this.f114487m1 instanceof InterfaceC32699c)) {
                return;
            }
            if (z11) {
                interfaceC33813f.mo136844b(this);
            }
            float f12 = this.f114477h1;
            if (f12 < 10.0f) {
                f12 *= this.f114467c1;
            }
            this.f114430C0.mo136852x0((InterfaceC32699c) this.f114487m1, this.f114467c1, (int) f12);
        }
    }

    public void setStateLoading(boolean z11) {
        C30121b c30121b = new C30121b(z11);
        m121831F0(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorMo121900a = this.f114495q1.mo121900a(-this.f114467c1);
        if (valueAnimatorMo121900a != null) {
            valueAnimatorMo121900a.addListener(c30121b);
        }
        InterfaceC32697a interfaceC32697a = this.f114487m1;
        if (interfaceC32697a != null) {
            float f11 = this.f114477h1;
            if (f11 < 10.0f) {
                f11 *= this.f114467c1;
            }
            interfaceC32697a.mo121649c(this, this.f114467c1, (int) f11);
        }
        InterfaceC33813f interfaceC33813f = this.f114430C0;
        if (interfaceC33813f != null) {
            InterfaceC32697a interfaceC32697a2 = this.f114487m1;
            if (interfaceC32697a2 instanceof InterfaceC32699c) {
                float f12 = this.f114477h1;
                if (f12 < 10.0f) {
                    f12 *= this.f114467c1;
                }
                interfaceC33813f.mo136847L1((InterfaceC32699c) interfaceC32697a2, this.f114467c1, (int) f12);
            }
        }
        if (valueAnimatorMo121900a == null) {
            c30121b.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z11) {
        C30122c c30122c = new C30122c(z11);
        m121831F0(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorMo121900a = this.f114495q1.mo121900a(this.f114461a1);
        if (valueAnimatorMo121900a != null) {
            valueAnimatorMo121900a.addListener(c30122c);
        }
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a != null) {
            float f11 = this.f114475g1;
            if (f11 < 10.0f) {
                f11 *= this.f114461a1;
            }
            interfaceC32697a.mo121649c(this, this.f114461a1, (int) f11);
        }
        InterfaceC33813f interfaceC33813f = this.f114430C0;
        if (interfaceC33813f != null) {
            InterfaceC32697a interfaceC32697a2 = this.f114485l1;
            if (interfaceC32697a2 instanceof InterfaceC32700d) {
                float f12 = this.f114475g1;
                if (f12 < 10.0f) {
                    f12 *= this.f114461a1;
                }
                interfaceC33813f.mo136849U0((InterfaceC32700d) interfaceC32697a2, this.f114461a1, (int) f12);
            }
        }
        if (valueAnimatorMo121900a == null) {
            c30122c.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.f114497r1;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            m121831F0(RefreshState.None);
        }
        if (this.f114499s1 != refreshState) {
            this.f114499s1 = refreshState;
        }
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: v */
    public InterfaceC32703g mo121894v(boolean z11) {
        this.f114432D = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: w */
    public InterfaceC32703g mo121895w(boolean z11) {
        this.f114443N = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: x */
    public boolean mo121896x() {
        return mo121879m0(0, this.f114472f, (this.f114477h1 + this.f114481j1) / 2.0f, false);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: y */
    public InterfaceC32703g mo121897y(boolean z11) {
        this.f114444O = z11;
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: z */
    public InterfaceC32703g mo121898z(@NonNull InterfaceC32699c interfaceC32699c, int i11, int i12) {
        InterfaceC32697a interfaceC32697a;
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        if (interfaceC32697a2 != null) {
            super.removeView(interfaceC32697a2.getView());
        }
        this.f114487m1 = interfaceC32699c;
        this.f114513z1 = false;
        this.f114505v1 = 0;
        this.f114451U = false;
        this.f114509x1 = false;
        this.f114469d1 = C32952a.f126957c;
        this.f114429C = !this.f114452V || this.f114429C;
        if (i11 == 0) {
            i11 = -1;
        }
        if (i12 == 0) {
            i12 = -2;
        }
        C30132m c30132m = new C30132m(i11, i12);
        ViewGroup.LayoutParams layoutParams = interfaceC32699c.getView().getLayoutParams();
        if (layoutParams instanceof C30132m) {
            c30132m = (C30132m) layoutParams;
        }
        if (this.f114487m1.getSpinnerStyle().f126979b) {
            super.addView(this.f114487m1.getView(), getChildCount(), c30132m);
        } else {
            super.addView(this.f114487m1.getView(), 0, c30132m);
        }
        int[] iArr = this.f114425A;
        if (iArr != null && (interfaceC32697a = this.f114487m1) != null) {
            interfaceC32697a.setPrimaryColors(iArr);
        }
        return this;
    }

    /* renamed from: z0 */
    public ValueAnimator m121899z0(int i11, int i12, Interpolator interpolator, int i13) {
        if (this.f114462b == i11) {
            return null;
        }
        ValueAnimator valueAnimator = this.f114433D1;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f114433D1.cancel();
            this.f114433D1 = null;
        }
        this.f114431C1 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f114462b, i11);
        this.f114433D1 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i13);
        this.f114433D1.setInterpolator(interpolator);
        this.f114433D1.addListener(new C30123d());
        this.f114433D1.addUpdateListener(new C30124e());
        this.f114433D1.setStartDelay(i12);
        this.f114433D1.start();
        return this.f114433D1;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: A */
    public InterfaceC32703g mo121820A(boolean z11) {
        setNestedScrollingEnabled(z11);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: K */
    public InterfaceC32703g mo121838K() {
        return mo121883o0(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f114501t1))), 300) << 16, true, true);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: O */
    public InterfaceC32703g mo121842O() {
        return mo121869h0(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f114501t1))), 300) << 16, true, Boolean.TRUE);
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: W */
    public InterfaceC32703g mo121850W(float f11) {
        this.f114473f1 = InterpolatorC35245b.m140257c(f11);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: X */
    public InterfaceC32703g mo121851X(float f11) {
        this.f114471e1 = InterpolatorC35245b.m140257c(f11);
        return this;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: g0 */
    public InterfaceC32703g mo121867g0(float f11) {
        return mo121853Z(InterpolatorC35245b.m140257c(f11));
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: k */
    public InterfaceC32703g mo121874k(float f11) {
        return mo121880n(InterpolatorC35245b.m140257c(f11));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC32697a interfaceC32697a;
        InterfaceC33810c interfaceC33810c;
        super.onAttachedToWindow();
        boolean z11 = true;
        this.f114511y1 = true;
        if (!isInEditMode()) {
            if (this.f114485l1 == null && (interfaceC33810c = f114422F1) != null) {
                InterfaceC32700d interfaceC32700dM136842a = interfaceC33810c.m136842a(getContext(), this);
                if (interfaceC32700dM136842a != null) {
                    mo121832G(interfaceC32700dM136842a);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.f114487m1 == null) {
                InterfaceC33809b interfaceC33809b = f114421E1;
                if (interfaceC33809b != null) {
                    InterfaceC32699c interfaceC32699cM136841a = interfaceC33809b.m136841a(getContext(), this);
                    if (interfaceC32699cM136841a != null) {
                        mo121885p0(interfaceC32699cM136841a);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                if (!this.f114429C && this.f114452V) {
                    z11 = false;
                }
                this.f114429C = z11;
            }
            if (this.f114489n1 == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    InterfaceC32697a interfaceC32697a2 = this.f114485l1;
                    if ((interfaceC32697a2 == null || childAt != interfaceC32697a2.getView()) && ((interfaceC32697a = this.f114487m1) == null || childAt != interfaceC32697a.getView())) {
                        this.f114489n1 = new C37309a(childAt);
                    }
                }
            }
            if (this.f114489n1 == null) {
                int iM140257c = InterpolatorC35245b.m140257c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(C30134R.string.srl_content_empty);
                super.addView(textView, 0, new C30132m(-1, -1));
                C37309a c37309a = new C37309a(textView);
                this.f114489n1 = c37309a;
                c37309a.getView().setPadding(iM140257c, iM140257c, iM140257c, iM140257c);
            }
            View viewFindViewById = findViewById(this.f114494q);
            View viewFindViewById2 = findViewById(this.f114496r);
            this.f114489n1.mo133004c(this.f114446P0);
            this.f114489n1.mo133003b(this.f114445P);
            this.f114489n1.mo133008g(this.f114495q1, viewFindViewById, viewFindViewById2);
            if (this.f114462b != 0) {
                m121831F0(RefreshState.None);
                InterfaceC32698b interfaceC32698b = this.f114489n1;
                this.f114462b = 0;
                interfaceC32698b.mo133007f(0, this.f114498s, this.f114500t);
            }
        }
        int[] iArr = this.f114425A;
        if (iArr != null) {
            InterfaceC32697a interfaceC32697a3 = this.f114485l1;
            if (interfaceC32697a3 != null) {
                interfaceC32697a3.setPrimaryColors(iArr);
            }
            InterfaceC32697a interfaceC32697a4 = this.f114487m1;
            if (interfaceC32697a4 != null) {
                interfaceC32697a4.setPrimaryColors(this.f114425A);
            }
        }
        InterfaceC32698b interfaceC32698b2 = this.f114489n1;
        if (interfaceC32698b2 != null) {
            super.bringChildToFront(interfaceC32698b2.getView());
        }
        InterfaceC32697a interfaceC32697a5 = this.f114485l1;
        if (interfaceC32697a5 != null && interfaceC32697a5.getSpinnerStyle().f126979b) {
            super.bringChildToFront(this.f114485l1.getView());
        }
        InterfaceC32697a interfaceC32697a6 = this.f114487m1;
        if (interfaceC32697a6 != null && interfaceC32697a6.getSpinnerStyle().f126979b) {
            super.bringChildToFront(this.f114487m1.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f114511y1 = false;
        this.f114452V = true;
        this.f114431C1 = null;
        ValueAnimator valueAnimator = this.f114433D1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f114433D1.removeAllUpdateListeners();
            this.f114433D1.setDuration(0L);
            this.f114433D1.cancel();
            this.f114433D1 = null;
        }
        InterfaceC32697a interfaceC32697a = this.f114485l1;
        if (interfaceC32697a != null && this.f114497r1 == RefreshState.Refreshing) {
            interfaceC32697a.mo121651i(this, false);
        }
        InterfaceC32697a interfaceC32697a2 = this.f114487m1;
        if (interfaceC32697a2 != null && this.f114497r1 == RefreshState.Loading) {
            interfaceC32697a2.mo121651i(this, false);
        }
        if (this.f114462b != 0) {
            this.f114495q1.mo121910k(0, true);
        }
        RefreshState refreshState = this.f114497r1;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            m121831F0(refreshState2);
        }
        Handler handler = this.f114493p1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f114513z1 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        int i11;
        int i12;
        InterfaceC32700d refreshHeaderWrapper;
        boolean z11;
        InterfaceC32699c refreshFooterWrapper;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount <= 3) {
            int i13 = 0;
            int i14 = -1;
            char c11 = 0;
            while (true) {
                i11 = 2;
                if (i13 >= childCount) {
                    break;
                }
                View childAt = super.getChildAt(i13);
                if (InterpolatorC35245b.m140259e(childAt) && (c11 < 2 || i13 == 1)) {
                    i14 = i13;
                    c11 = 2;
                } else if (!(childAt instanceof InterfaceC32697a) && c11 < 1) {
                    if (i13 > 0) {
                        c11 = 1;
                    } else {
                        c11 = 0;
                    }
                    i14 = i13;
                }
                i13++;
            }
            if (i14 >= 0) {
                this.f114489n1 = new C37309a(super.getChildAt(i14));
                if (i14 == 1) {
                    if (childCount == 3) {
                        i12 = 0;
                    } else {
                        i12 = 0;
                        i11 = -1;
                    }
                } else {
                    if (childCount == 2) {
                        i12 = -1;
                        i11 = 1;
                    }
                    i12 = -1;
                    i11 = -1;
                }
            } else {
                i12 = -1;
                i11 = -1;
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt2 = super.getChildAt(i15);
                if (i15 != i12 && (i15 == i11 || i12 != -1 || this.f114485l1 != null || !(childAt2 instanceof InterfaceC32700d))) {
                    if (i15 == i11 || (i11 == -1 && (childAt2 instanceof InterfaceC32699c))) {
                        if (!this.f114429C && this.f114452V) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        this.f114429C = z11;
                        if (childAt2 instanceof InterfaceC32699c) {
                            refreshFooterWrapper = (InterfaceC32699c) childAt2;
                        } else {
                            refreshFooterWrapper = new RefreshFooterWrapper(childAt2);
                        }
                        this.f114487m1 = refreshFooterWrapper;
                    }
                } else {
                    if (childAt2 instanceof InterfaceC32700d) {
                        refreshHeaderWrapper = (InterfaceC32700d) childAt2;
                    } else {
                        refreshHeaderWrapper = new RefreshHeaderWrapper(childAt2);
                    }
                    this.f114485l1 = refreshHeaderWrapper;
                }
            }
            return;
        }
        throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iMax;
        int i15;
        int i16;
        boolean z12;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z13;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = super.getChildAt(i17);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(C30134R.id.srl_tag))) {
                InterfaceC32698b interfaceC32698b = this.f114489n1;
                boolean z14 = true;
                if (interfaceC32698b != null && interfaceC32698b.getView() == childAt) {
                    if (isInEditMode() && this.f114438I && m121825C0(this.f114427B) && this.f114485l1 != null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    View view = this.f114489n1.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams3 = f114424H1;
                    }
                    int i18 = marginLayoutParams3.leftMargin + paddingLeft;
                    int i19 = marginLayoutParams3.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i18;
                    int measuredHeight = view.getMeasuredHeight() + i19;
                    if (z13 && m121827D0(this.f114435F, this.f114485l1)) {
                        int i21 = this.f114461a1;
                        i19 += i21;
                        measuredHeight += i21;
                    }
                    view.layout(i18, i19, measuredWidth, measuredHeight);
                }
                InterfaceC32697a interfaceC32697a = this.f114485l1;
                if (interfaceC32697a != null && interfaceC32697a.getView() == childAt) {
                    if (isInEditMode() && this.f114438I && m121825C0(this.f114427B)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    View view2 = this.f114485l1.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = f114424H1;
                    }
                    int i22 = marginLayoutParams2.leftMargin;
                    int i23 = marginLayoutParams2.topMargin + this.f114471e1;
                    int measuredWidth2 = view2.getMeasuredWidth() + i22;
                    int measuredHeight2 = view2.getMeasuredHeight() + i23;
                    if (!z12 && this.f114485l1.getSpinnerStyle() == C32953b.f126972d) {
                        int i24 = this.f114461a1;
                        i23 -= i24;
                        measuredHeight2 -= i24;
                    }
                    view2.layout(i22, i23, measuredWidth2, measuredHeight2);
                }
                InterfaceC32697a interfaceC32697a2 = this.f114487m1;
                if (interfaceC32697a2 != null && interfaceC32697a2.getView() == childAt) {
                    if (!isInEditMode() || !this.f114438I || !m121825C0(this.f114429C)) {
                        z14 = false;
                    }
                    View view3 = this.f114487m1.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams = f114424H1;
                    }
                    C32953b spinnerStyle = this.f114487m1.getSpinnerStyle();
                    int i25 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.f114473f1;
                    if (this.f114450T && this.f114451U && this.f114437H && this.f114489n1 != null && this.f114487m1.getSpinnerStyle() == C32953b.f126972d && m121825C0(this.f114429C)) {
                        View view4 = this.f114489n1.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            i16 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        } else {
                            i16 = 0;
                        }
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + i16;
                    }
                    if (spinnerStyle == C32953b.f126976h) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.f114473f1;
                    } else {
                        if (!z14 && spinnerStyle != C32953b.f126975g && spinnerStyle != C32953b.f126974f) {
                            if (spinnerStyle.f126980c && this.f114462b < 0) {
                                if (m121825C0(this.f114429C)) {
                                    i15 = -this.f114462b;
                                } else {
                                    i15 = 0;
                                }
                                iMax = Math.max(i15, 0);
                            }
                        } else {
                            iMax = this.f114467c1;
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i25, measuredHeight3, view3.getMeasuredWidth() + i25, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i11) {
        if (isEnabled() && isNestedScrollingEnabled() && (i11 & 2) != 0) {
            if (this.f114440K || this.f114427B || this.f114429C) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // e20.InterfaceC32703g
    /* renamed from: p */
    public InterfaceC32703g mo121884p(boolean z11) {
        int iMin;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f114501t1;
        if (z11) {
            iMin = Math.min(Math.max(0, 300 - ((int) jCurrentTimeMillis)), 300) << 16;
        } else {
            iMin = 0;
        }
        return mo121883o0(iMin, z11, false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$m */
    public static class C30132m extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f114526a;

        /* renamed from: b */
        public C32953b f114527b;

        public C30132m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f114526a = 0;
            this.f114527b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.SmartRefreshLayout_Layout);
            this.f114526a = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f114526a);
            if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f114527b = C32953b.f126977i[typedArrayObtainStyledAttributes.getInt(C30134R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, C32953b.f126972d.f126978a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public C30132m(int i11, int i12) {
            super(i11, i12);
            this.f114526a = 0;
            this.f114527b = null;
        }
    }

    @Override // e20.InterfaceC32703g
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }
}
