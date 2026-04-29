package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MaskView extends FrameLayout {

    /* renamed from: n */
    public static final int f21174n = 1;

    /* renamed from: a */
    public boolean f21175a;

    /* renamed from: b */
    public float f21176b;

    /* renamed from: c */
    public float f21177c;

    /* renamed from: d */
    public View f21178d;

    /* renamed from: e */
    public int f21179e;

    /* renamed from: f */
    public int f21180f;

    /* renamed from: g */
    public int f21181g;

    /* renamed from: h */
    public int f21182h;

    /* renamed from: i */
    public int f21183i;

    /* renamed from: j */
    public WindowManager.LayoutParams f21184j;

    /* renamed from: k */
    public WindowManager f21185k;

    /* renamed from: l */
    public LayoutInflater f21186l;

    /* renamed from: m */
    public final Rect f21187m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.MaskView$a */
    public class RunnableC6808a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$animTarget;
        final /* synthetic */ long val$delay;
        final /* synthetic */ InterfaceC6811d val$listener;

        public RunnableC6808a(final View val$animTarget, final InterfaceC6811d val$listener, final long val$delay) {
            this.val$animTarget = val$animTarget;
            this.val$listener = val$listener;
            this.val$delay = val$delay;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MaskView.this.m24936c(this.val$animTarget, this.val$listener, this.val$delay);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.MaskView$b */
    public class C6809b extends AnimationAnimationListenerC6819a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6811d f21188a;

        public C6809b(final InterfaceC6811d val$listener) {
            this.f21188a = val$listener;
        }

        @Override // com.chaoxing.core.widget.AnimationAnimationListenerC6819a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            InterfaceC6811d interfaceC6811d = this.f21188a;
            if (interfaceC6811d != null) {
                interfaceC6811d.m24946b(MaskView.this);
            }
            MaskView.this.f21179e &= -2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.MaskView$c */
    public class C6810c extends AnimationAnimationListenerC6819a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6811d f21190a;

        public C6810c(final InterfaceC6811d val$listener) {
            this.f21190a = val$listener;
        }

        @Override // com.chaoxing.core.widget.AnimationAnimationListenerC6819a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MaskView.this.setVisibility(8);
            MaskView.this.f21185k.removeView(MaskView.this);
            InterfaceC6811d interfaceC6811d = this.f21190a;
            if (interfaceC6811d != null) {
                interfaceC6811d.m24945a(MaskView.this);
            }
            MaskView.this.f21179e &= -2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.MaskView$d */
    public interface InterfaceC6811d {
        /* renamed from: a */
        void m24945a(MaskView view);

        /* renamed from: b */
        void m24946b(MaskView view);
    }

    public MaskView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f21187m = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.MaskView, defStyle, 0);
        this.f21177c = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.MaskView_heightPercentToParent, 1.0f);
        this.f21176b = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.MaskView_widthPercentToParent, 1.0f);
        this.f21175a = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.MaskView_frame, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    public void m24938e() {
        m24939f(null);
    }

    /* renamed from: h */
    public void m24941h(final View animTarget) {
        m24944k(animTarget, null, 0L);
    }

    /* renamed from: i */
    public void m24942i(final View animTarget, long delay) {
        m24944k(animTarget, null, delay);
    }

    /* renamed from: b */
    public void m24935b(final InterfaceC6811d listener) {
        AnimationSet animationSet = new AnimationSet(true);
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        animationSet.addAnimation(new ScaleAnimation(1.0f, 0.01f, 1.0f, 0.01f, 1, 0.5f, 1, 0.5f));
        animationSet.addAnimation(new AlphaAnimation(1.0f, 0.2f));
        animationSet.setStartTime(jCurrentThreadTimeMillis);
        animationSet.setInterpolator(new LinearInterpolator());
        animationSet.setDuration(300L);
        animationSet.setAnimationListener(new C6810c(listener));
        this.f21179e |= 1;
        this.f21178d.startAnimation(animationSet);
    }

    /* renamed from: c */
    public void m24936c(View animTarget, final InterfaceC6811d listener, long delay) {
        AnimationSet animationSet = new AnimationSet(true);
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        int width = animTarget.getWidth();
        int height = animTarget.getHeight();
        int measuredWidth = this.f21178d.getMeasuredWidth();
        int measuredHeight = this.f21178d.getMeasuredHeight();
        animTarget.getLocationOnScreen(new int[2]);
        this.f21178d.getLocationOnScreen(new int[2]);
        animationSet.addAnimation(new ScaleAnimation(width / measuredWidth, 1.0f, height / measuredHeight, 1.0f));
        animationSet.addAnimation(new TranslateAnimation(0, r10[0] - r9[0], 1, 0.0f, 0, r10[1] - r9[1], 1, 0.0f));
        animationSet.addAnimation(new AlphaAnimation(0.1f, 1.0f));
        animationSet.setStartTime(jCurrentThreadTimeMillis);
        animationSet.setStartOffset(delay);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setDuration(300L);
        animationSet.setAnimationListener(new C6809b(listener));
        this.f21179e = 1 | this.f21179e;
        this.f21178d.clearAnimation();
        this.f21178d.startAnimation(animationSet);
    }

    /* renamed from: d */
    public void m24937d(boolean b11) {
        if (b11) {
            WindowManager.LayoutParams layoutParams = this.f21184j;
            int i11 = layoutParams.flags;
            if ((i11 & 8) != 0) {
                layoutParams.flags = i11 & (-9);
                this.f21185k.updateViewLayout(this, layoutParams);
                return;
            }
            return;
        }
        WindowManager.LayoutParams layoutParams2 = this.f21184j;
        int i12 = layoutParams2.flags;
        if ((i12 & 8) == 0) {
            layoutParams2.flags = i12 | 8;
            this.f21185k.updateViewLayout(this, layoutParams2);
        }
    }

    /* renamed from: g */
    public View m24940g(int resId) {
        View viewInflate = this.f21186l.inflate(resId, (ViewGroup) null);
        setContentView(viewInflate);
        return viewInflate;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    /* renamed from: j */
    public void m24943j(final View animTarget, InterfaceC6811d listener) {
        m24944k(animTarget, listener, 0L);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int i11 = (this.f21180f - this.f21182h) / 2;
        int i12 = (this.f21181g - this.f21183i) / 2;
        View view = this.f21178d;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f21178d.layout(i11, i12, this.f21182h + i11, this.f21183i + i12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View view = this.f21178d;
        if (view != null) {
            view.getHitRect(this.f21187m);
            if (!this.f21187m.contains((int) event.getX(), (int) event.getY())) {
                if (event.getAction() == 1) {
                    m24938e();
                }
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    public void setHeightPercent(float heightPercent) {
        this.f21177c = heightPercent;
    }

    public void setWidthPercent(float widthPercent) {
        this.f21176b = widthPercent;
    }

    /* renamed from: f */
    public void m24939f(InterfaceC6811d listener) {
        if (getVisibility() != 8 && (this.f21179e & 1) == 0) {
            m24935b(listener);
            invalidate();
        }
    }

    /* renamed from: k */
    public void m24944k(final View animTarget, final InterfaceC6811d listener, final long delay) {
        if (getVisibility() != 0 && (this.f21179e & 1) == 0) {
            if (this.f21184j == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                this.f21184j = layoutParams;
                layoutParams.gravity = 17;
                layoutParams.height = -1;
                layoutParams.width = -1;
                layoutParams.flags |= 8;
                layoutParams.windowAnimations = 0;
                layoutParams.format = -3;
                layoutParams.alpha = 1.0f;
            }
            setVisibility(0);
            this.f21185k.addView(this, this.f21184j);
            post(new RunnableC6808a(animTarget, listener, delay));
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f21185k = (WindowManager) getContext().getSystemService("window");
        this.f21186l = (LayoutInflater) getContext().getSystemService("layout_inflater");
        setVisibility(8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f21180f = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.f21181g = size;
        int i11 = (int) (this.f21180f * this.f21176b);
        int i12 = (int) (size * this.f21177c);
        View view = this.f21178d;
        if (view != null && view.getVisibility() != 8) {
            this.f21178d.measure(i11 | 1073741824, Integer.MIN_VALUE | i12);
            this.f21182h = this.f21178d.getMeasuredWidth();
            int measuredHeight = this.f21178d.getMeasuredHeight();
            this.f21183i = measuredHeight;
            if (measuredHeight <= i12) {
                i12 = measuredHeight;
            }
            this.f21183i = i12;
        }
        setMeasuredDimension(this.f21180f, this.f21181g);
    }

    public void setContentView(View view) {
        setContentViewInLayout(view);
        requestLayout();
        invalidate();
    }

    public void setContentViewInLayout(View view) {
        removeAllViewsInLayout();
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParamsGenerateDefaultLayoutParams == null) {
            layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        }
        if (addViewInLayout(view, 0, layoutParamsGenerateDefaultLayoutParams)) {
            this.f21178d = view;
        }
    }

    public MaskView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MaskView(Context context) {
        this(context, null, 0);
    }
}
