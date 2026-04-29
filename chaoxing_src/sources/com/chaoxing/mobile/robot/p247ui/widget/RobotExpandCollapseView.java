package com.chaoxing.mobile.robot.p247ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotExpandCollapseView extends RelativeLayout {

    /* renamed from: o */
    public static final String f80425o = "展开";

    /* renamed from: p */
    public static final String f80426p = "收起";

    /* renamed from: a */
    public String f80427a;

    /* renamed from: b */
    public String f80428b;

    /* renamed from: c */
    public Drawable f80429c;

    /* renamed from: d */
    public Drawable f80430d;

    /* renamed from: e */
    public TextView f80431e;

    /* renamed from: f */
    public TextView f80432f;

    /* renamed from: g */
    public boolean f80433g;

    /* renamed from: h */
    public int f80434h;

    /* renamed from: i */
    public boolean f80435i;

    /* renamed from: j */
    public float f80436j;

    /* renamed from: k */
    public int f80437k;

    /* renamed from: l */
    public int f80438l;

    /* renamed from: m */
    public int f80439m;

    /* renamed from: n */
    public int f80440n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.widget.RobotExpandCollapseView$a */
    public class ViewOnClickListenerC21818a implements View.OnClickListener {
        public ViewOnClickListenerC21818a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotExpandCollapseView.this.f80433g = !r4.f80433g;
            if (RobotExpandCollapseView.this.f80433g) {
                RobotExpandCollapseView.this.f80432f.setText(RobotExpandCollapseView.this.f80427a);
                RobotExpandCollapseView.this.f80432f.setCompoundDrawables(null, null, RobotExpandCollapseView.this.f80429c, null);
                RobotExpandCollapseView robotExpandCollapseView = RobotExpandCollapseView.this;
                robotExpandCollapseView.m86286y(robotExpandCollapseView, robotExpandCollapseView.getHeight(), RobotExpandCollapseView.this.f80439m);
            } else {
                RobotExpandCollapseView.this.f80432f.setText(RobotExpandCollapseView.this.f80428b);
                RobotExpandCollapseView.this.f80432f.setCompoundDrawables(null, null, RobotExpandCollapseView.this.f80430d, null);
                RobotExpandCollapseView robotExpandCollapseView2 = RobotExpandCollapseView.this;
                robotExpandCollapseView2.m86286y(robotExpandCollapseView2, robotExpandCollapseView2.getHeight(), (RobotExpandCollapseView.this.getHeight() + RobotExpandCollapseView.this.f80438l) - RobotExpandCollapseView.this.f80431e.getHeight());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.widget.RobotExpandCollapseView$b */
    public class AnimationAnimationListenerC21819b implements Animation.AnimationListener {
        public AnimationAnimationListenerC21819b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RobotExpandCollapseView.this.clearAnimation();
            RobotExpandCollapseView.this.f80435i = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            RobotExpandCollapseView robotExpandCollapseView = RobotExpandCollapseView.this;
            robotExpandCollapseView.m86280s(robotExpandCollapseView.f80431e, RobotExpandCollapseView.this.f80436j);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.widget.RobotExpandCollapseView$c */
    public class RunnableC21820c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21820c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RobotExpandCollapseView robotExpandCollapseView = RobotExpandCollapseView.this;
            robotExpandCollapseView.f80439m = robotExpandCollapseView.getHeight();
            RobotExpandCollapseView robotExpandCollapseView2 = RobotExpandCollapseView.this;
            robotExpandCollapseView2.f80440n = robotExpandCollapseView2.getHeight() - RobotExpandCollapseView.this.f80431e.getHeight();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.widget.RobotExpandCollapseView$d */
    public class C21821d extends Animation {

        /* renamed from: a */
        public View f80443a;

        /* renamed from: b */
        public int f80444b;

        /* renamed from: c */
        public int f80445c;

        public C21821d(View view, int start, int end) {
            this.f80443a = view;
            this.f80444b = start;
            this.f80445c = end;
            setDuration(RobotExpandCollapseView.this.f80437k);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float interpolatedTime, Transformation t11) {
            super.applyTransformation(interpolatedTime, t11);
            int i11 = (int) (this.f80444b + ((this.f80445c - r7) * interpolatedTime));
            RobotExpandCollapseView.this.f80431e.setMaxHeight(i11 - RobotExpandCollapseView.this.f80440n);
            if (Float.compare(RobotExpandCollapseView.this.f80436j, 1.0f) != 0) {
                RobotExpandCollapseView robotExpandCollapseView = RobotExpandCollapseView.this;
                robotExpandCollapseView.m86280s(robotExpandCollapseView.f80431e, RobotExpandCollapseView.this.f80436j + (interpolatedTime * (1.0f - RobotExpandCollapseView.this.f80436j)));
            }
            this.f80443a.getLayoutParams().height = i11;
            this.f80443a.requestLayout();
        }
    }

    public RobotExpandCollapseView(Context context) {
        this(context, null);
    }

    public void setContent(int resId) {
        this.f80431e.setText(resId);
    }

    /* renamed from: y */
    public final void m86286y(View view, int start, int end) {
        this.f80435i = true;
        C21821d c21821d = new C21821d(view, start, end);
        c21821d.setFillAfter(true);
        c21821d.setAnimationListener(new AnimationAnimationListenerC21819b());
        clearAnimation();
        startAnimation(c21821d);
    }

    public RobotExpandCollapseView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return this.f80435i;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.f80431e.getLineCount() <= this.f80434h) {
            this.f80432f.setVisibility(8);
        } else {
            this.f80438l = m86282u();
            if (this.f80433g) {
                this.f80431e.setMaxLines(this.f80434h);
                this.f80432f.setVisibility(0);
                post(new RunnableC21820c());
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public void setActionColor(int colorId) {
        this.f80432f.setTextColor(colorId);
    }

    public void setActionCompoundDrawablePadding(int padding) {
        this.f80432f.setCompoundDrawablePadding(padding);
    }

    public void setActionSize(float textSize) {
        this.f80432f.setTextSize(textSize);
    }

    public void setContent(CharSequence content) {
        this.f80431e.setText(content);
    }

    public void setContentColor(int colorId) {
        this.f80431e.setTextColor(colorId);
    }

    public void setContentSize(float textSize) {
        this.f80431e.setTextSize(textSize);
    }

    public void setContentVisibility(int visibility) {
        this.f80431e.setVisibility(visibility);
    }

    /* renamed from: u */
    public final int m86282u() {
        return this.f80431e.getLayout().getLineTop(this.f80431e.getLineCount()) + this.f80431e.getCompoundPaddingTop() + this.f80431e.getCompoundPaddingBottom();
    }

    /* renamed from: v */
    public void m86283v(int unit, float size) {
        this.f80432f.setTextSize(unit, size);
    }

    /* renamed from: w */
    public void m86284w(float add, float mult) {
        this.f80431e.setLineSpacing(add, mult);
    }

    /* renamed from: x */
    public void m86285x(int unit, float size) {
        this.f80431e.setTextSize(unit, size);
    }

    public RobotExpandCollapseView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f80433g = true;
        m86281t(attrs);
    }

    /* renamed from: s */
    public final void m86280s(View view, float alpha) {
        view.setAlpha(alpha);
    }

    /* renamed from: t */
    public final void m86281t(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C8207R.styleable.RobotExpandCollapseView);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotExpandCollapseView_contentSize, 14);
        int color = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.RobotExpandCollapseView_contentColor, Color.parseColor("#333333"));
        float f11 = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.RobotExpandCollapseView_contentLineSpacingMultiplier, 0.0f);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotExpandCollapseView_contentLineSpacingExtra, 0);
        String string = typedArrayObtainStyledAttributes.getString(C8207R.styleable.RobotExpandCollapseView_expandAction);
        this.f80427a = string;
        if (TextUtils.isEmpty(string)) {
            this.f80427a = f80425o;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(C8207R.styleable.RobotExpandCollapseView_collapseAction);
        this.f80428b = string2;
        if (TextUtils.isEmpty(string2)) {
            this.f80428b = f80426p;
        }
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotExpandCollapseView_actionSize, 14);
        int color2 = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.RobotExpandCollapseView_actionColor, Color.parseColor(WheelView.f45509w));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.RobotExpandCollapseView_expandDrawable);
        this.f80429c = drawable;
        if (drawable == null) {
            this.f80429c = getResources().getDrawable(C8207R.drawable.robot_expand);
        }
        Drawable drawable2 = this.f80429c;
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), this.f80429c.getMinimumHeight());
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(C8207R.styleable.RobotExpandCollapseView_collapseDrawable);
        this.f80430d = drawable3;
        if (drawable3 == null) {
            this.f80430d = getResources().getDrawable(C8207R.drawable.robot_collapse);
        }
        Drawable drawable4 = this.f80430d;
        drawable4.setBounds(0, 0, drawable4.getMinimumWidth(), this.f80430d.getMinimumHeight());
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.RobotExpandCollapseView_actionCompoundDrawablePadding, 6);
        this.f80434h = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RobotExpandCollapseView_maxCollapsedLines, 3);
        this.f80436j = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.RobotExpandCollapseView_animAlphaStart, 0.7f);
        this.f80437k = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.RobotExpandCollapseView_animDuration, 300);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), C8207R.layout.view_robot_expand_collapse, this);
        this.f80431e = (TextView) findViewById(C8207R.id.content);
        m86284w(dimensionPixelSize2, f11);
        m86285x(0, dimensionPixelSize);
        setContentColor(color);
        TextView textView = (TextView) findViewById(C8207R.id.action);
        this.f80432f = textView;
        textView.setText(this.f80427a);
        m86283v(0, dimensionPixelSize3);
        setActionColor(color2);
        this.f80432f.setCompoundDrawables(null, null, this.f80429c, null);
        setActionCompoundDrawablePadding(dimensionPixelSize4);
        this.f80432f.setOnClickListener(new ViewOnClickListenerC21818a());
    }
}
