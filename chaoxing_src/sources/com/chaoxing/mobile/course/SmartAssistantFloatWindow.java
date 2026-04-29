package com.chaoxing.mobile.course;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SmartAssistantFloatWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f39506a;

    /* renamed from: b */
    public View f39507b;

    /* renamed from: c */
    public View f39508c;

    /* renamed from: d */
    public ImageView f39509d;

    /* renamed from: e */
    public ImageView f39510e;

    /* renamed from: f */
    public GestureDetector f39511f;

    /* renamed from: g */
    public View.OnTouchListener f39512g;

    /* renamed from: h */
    public GestureDetector.OnGestureListener f39513h;

    /* renamed from: i */
    public InterfaceC11515e f39514i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.SmartAssistantFloatWindow$a */
    public class ViewOnClickListenerC11511a implements View.OnClickListener {
        public ViewOnClickListenerC11511a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SmartAssistantFloatWindow.this.f39514i != null) {
                SmartAssistantFloatWindow.this.f39514i.mo44196a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.SmartAssistantFloatWindow$b */
    public class ViewOnClickListenerC11512b implements View.OnClickListener {
        public ViewOnClickListenerC11512b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SmartAssistantFloatWindow.this.f39514i != null) {
                SmartAssistantFloatWindow.this.f39514i.mo44197b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.SmartAssistantFloatWindow$c */
    public class ViewOnTouchListenerC11513c implements View.OnTouchListener {
        public ViewOnTouchListenerC11513c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return SmartAssistantFloatWindow.this.f39511f.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.SmartAssistantFloatWindow$d */
    public class C11514d extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f39518a;

        /* renamed from: b */
        public int f39519b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            SmartAssistantFloatWindow.this.f39507b.getLocationOnScreen(iArr);
            this.f39518a = iArr[0];
            this.f39519b = iArr[1];
            return super.onDown(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            return true;
        }

        public C11514d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) SmartAssistantFloatWindow.this.f39507b.getLayoutParams();
            layoutParams.x = (int) (this.f39518a + rawX);
            layoutParams.y = (int) (this.f39519b + rawY);
            SmartAssistantFloatWindow.this.f39506a.updateViewLayout(SmartAssistantFloatWindow.this.f39507b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.SmartAssistantFloatWindow$e */
    public interface InterfaceC11515e {
        /* renamed from: a */
        void mo44196a();

        /* renamed from: b */
        void mo44197b();
    }

    public SmartAssistantFloatWindow(@NonNull Context context) {
        super(context);
        this.f39512g = new ViewOnTouchListenerC11513c();
        this.f39513h = new C11514d();
        m44191g();
    }

    public InterfaceC11515e getOnClickListener() {
        return this.f39514i;
    }

    /* renamed from: h */
    public boolean m44192h() {
        return this.f39507b.getVisibility() == 0;
    }

    /* renamed from: i */
    public boolean m44193i() {
        return this.f39507b.getVisibility() == 0;
    }

    /* renamed from: j */
    public void m44194j() {
        this.f39506a.removeView(this);
    }

    /* renamed from: k */
    public void m44195k() throws Resources.NotFoundException {
        String str = AccountManager.m97946E().m97969F().getPuid() + "course_assistant";
        if (C33967m.m137200g(getContext(), str, false)) {
            this.f39509d.setBackgroundResource(C8207R.drawable.course_assistant_show);
        } else {
            this.f39509d.setBackgroundResource(C8207R.drawable.course_assistant_hide);
            C33967m.m137212s(getContext(), str, true);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C8207R.anim.course_assistant_in_anim);
        this.f39508c.clearAnimation();
        this.f39508c.startAnimation(animationLoadAnimation);
        this.f39508c.setVisibility(0);
        this.f39507b.setVisibility(0);
    }

    public void setOnClickListener(InterfaceC11515e mOnClickListener) {
        this.f39514i = mOnClickListener;
    }

    /* renamed from: e */
    public static int m44189e(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: f */
    public void m44190f() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C8207R.anim.course_assistant_out_anim);
        this.f39508c.clearAnimation();
        this.f39508c.startAnimation(animationLoadAnimation);
        this.f39508c.setVisibility(8);
        this.f39507b.setVisibility(8);
    }

    /* renamed from: g */
    public final void m44191g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.smart_assistant_float_view, (ViewGroup) this, true);
        this.f39507b = viewInflate;
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rl_assistant);
        this.f39508c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f39508c.setOnClickListener(new ViewOnClickListenerC11511a());
        this.f39509d = (ImageView) this.f39507b.findViewById(C8207R.id.iv_assistant_bg);
        ImageView imageView = (ImageView) this.f39507b.findViewById(C8207R.id.iv_assistant);
        this.f39510e = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC11512b());
    }

    public void setup(boolean front) {
        int i11;
        this.f39506a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f39506a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        this.f39507b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f39507b.getMeasuredWidth();
        int measuredHeight = this.f39507b.getMeasuredHeight();
        layoutParams.x = i12 - measuredWidth;
        layoutParams.y = measuredHeight + m44189e(getContext(), 90.0f);
        this.f39506a.addView(this, layoutParams);
        if (!front) {
            this.f39507b.setVisibility(8);
        }
    }

    public SmartAssistantFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f39512g = new ViewOnTouchListenerC11513c();
        this.f39513h = new C11514d();
        m44191g();
    }

    public SmartAssistantFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f39512g = new ViewOnTouchListenerC11513c();
        this.f39513h = new C11514d();
        m44191g();
    }
}
