package com.chaoxing.study.screencast.controllerpanel;

import android.animation.ObjectAnimator;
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
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.floatwindow.C8161a;
import com.chaoxing.libraryscreencast.C8175R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MediaPlayerFloatSwitch extends FrameLayout {

    /* renamed from: a */
    public WindowManager f94087a;

    /* renamed from: b */
    public View f94088b;

    /* renamed from: c */
    public ImageView f94089c;

    /* renamed from: d */
    public GestureDetector f94090d;

    /* renamed from: e */
    public InterfaceC24760d f94091e;

    /* renamed from: f */
    public C8161a f94092f;

    /* renamed from: g */
    public View.OnClickListener f94093g;

    /* renamed from: h */
    public View.OnTouchListener f94094h;

    /* renamed from: i */
    public GestureDetector.OnGestureListener f94095i;

    /* renamed from: j */
    public ObjectAnimator f94096j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch$a */
    public class ViewOnClickListenerC24757a implements View.OnClickListener {
        public ViewOnClickListenerC24757a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C8175R.id.iv_switch == MediaPlayerFloatSwitch.this.f94088b.getId() && MediaPlayerFloatSwitch.this.f94091e != null) {
                MediaPlayerFloatSwitch.this.f94091e.mo101207a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch$b */
    public class ViewOnTouchListenerC24758b implements View.OnTouchListener {
        public ViewOnTouchListenerC24758b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return MediaPlayerFloatSwitch.this.f94090d.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch$c */
    public class C24759c extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f94099a;

        /* renamed from: b */
        public int f94100b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            MediaPlayerFloatSwitch.this.f94088b.getLocationOnScreen(iArr);
            this.f94099a = iArr[0];
            this.f94100b = iArr[1];
            return super.onDown(motionEvent);
        }

        public C24759c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (MediaPlayerFloatSwitch.this.f94091e == null) {
                return true;
            }
            MediaPlayerFloatSwitch.this.f94091e.mo101207a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) MediaPlayerFloatSwitch.this.f94088b.getLayoutParams();
            layoutParams.x = (int) (this.f94099a + rawX);
            layoutParams.y = ((int) (this.f94100b + rawY)) - C24777h.m101309a(MediaPlayerFloatSwitch.this.getContext());
            MediaPlayerFloatSwitch.this.f94087a.updateViewLayout(MediaPlayerFloatSwitch.this.f94088b, layoutParams);
            MediaPlayerFloatSwitch.this.f94092f.m31291c();
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatSwitch$d */
    public interface InterfaceC24760d {
        /* renamed from: a */
        void mo101207a();
    }

    public MediaPlayerFloatSwitch(@NonNull Context context) {
        super(context);
        this.f94093g = new ViewOnClickListenerC24757a();
        this.f94094h = new ViewOnTouchListenerC24758b();
        this.f94095i = new C24759c();
        m101218h();
    }

    /* renamed from: g */
    public void m101217g() {
        View view = this.f94088b;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f94088b.setVisibility(8);
    }

    /* renamed from: i */
    public boolean m101219i() {
        return this.f94088b.getVisibility() == 0;
    }

    /* renamed from: j */
    public boolean m101220j() {
        return this.f94088b.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m101221k() {
        ObjectAnimator objectAnimator = this.f94096j;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    /* renamed from: l */
    public void m101222l() {
        this.f94092f.m31298j();
        this.f94087a.removeView(this);
    }

    /* renamed from: m */
    public void m101223m() {
        View view = this.f94088b;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.f94088b.setVisibility(0);
    }

    /* renamed from: n */
    public void m101224n() {
        if (this.f94096j == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f94089c, "rotation", -360.0f, 0.0f);
            this.f94096j = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5000L);
            this.f94096j.setRepeatCount(-1);
            this.f94096j.setRepeatMode(1);
        }
        if (this.f94096j.isPaused()) {
            this.f94096j.resume();
        } else {
            if (this.f94096j.isRunning()) {
                return;
            }
            this.f94096j.start();
        }
    }

    public void setOnSwitchListener(InterfaceC24760d interfaceC24760d) {
        this.f94091e = interfaceC24760d;
    }

    /* renamed from: f */
    public static int m101216f(Context context, float f11) {
        return (int) TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: h */
    public final void m101218h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8175R.layout.study_screencast_panel_float_switch, (ViewGroup) this, true);
        this.f94088b = viewInflate;
        viewInflate.setOnTouchListener(this.f94094h);
        this.f94089c = (ImageView) this.f94088b.findViewById(C8175R.id.iv_switch);
        this.f94090d = new GestureDetector(getContext(), this.f94095i);
    }

    public void setup(boolean z11) throws Resources.NotFoundException {
        int i11;
        int dimensionPixelSize;
        this.f94087a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f94087a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        int i13 = point.y;
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(identifier);
        } else {
            dimensionPixelSize = 0;
        }
        this.f94088b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f94088b.getMeasuredWidth();
        int measuredHeight = this.f94088b.getMeasuredHeight();
        layoutParams.x = i12 - measuredWidth;
        layoutParams.y = ((i13 - dimensionPixelSize) - measuredHeight) - m101216f(getContext(), 60.0f);
        this.f94087a.addView(this, layoutParams);
        if (!z11) {
            this.f94088b.setVisibility(8);
        }
        C8161a c8161a = new C8161a(this.f94087a, this);
        this.f94092f = c8161a;
        c8161a.m31294f();
    }

    public MediaPlayerFloatSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94093g = new ViewOnClickListenerC24757a();
        this.f94094h = new ViewOnTouchListenerC24758b();
        this.f94095i = new C24759c();
        m101218h();
    }

    public MediaPlayerFloatSwitch(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f94093g = new ViewOnClickListenerC24757a();
        this.f94094h = new ViewOnTouchListenerC24758b();
        this.f94095i = new C24759c();
        m101218h();
    }
}
