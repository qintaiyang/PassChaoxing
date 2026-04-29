package com.chaoxing.mobile.course.screenRecorder;

import android.content.Context;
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
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenCaptureFloatWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f39807a;

    /* renamed from: b */
    public View f39808b;

    /* renamed from: c */
    public TextView f39809c;

    /* renamed from: d */
    public TextView f39810d;

    /* renamed from: e */
    public TextView f39811e;

    /* renamed from: f */
    public GestureDetector f39812f;

    /* renamed from: g */
    public View.OnTouchListener f39813g;

    /* renamed from: h */
    public GestureDetector.OnGestureListener f39814h;

    /* renamed from: i */
    public InterfaceC11614e f39815i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow$a */
    public class ViewOnClickListenerC11610a implements View.OnClickListener {
        public ViewOnClickListenerC11610a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ScreenCaptureFloatWindow.this.f39815i != null) {
                ScreenCaptureFloatWindow.this.f39815i.mo44739a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow$b */
    public class ViewOnClickListenerC11611b implements View.OnClickListener {
        public ViewOnClickListenerC11611b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ScreenCaptureFloatWindow.this.f39815i != null) {
                ScreenCaptureFloatWindow.this.f39815i.onStop();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow$c */
    public class ViewOnTouchListenerC11612c implements View.OnTouchListener {
        public ViewOnTouchListenerC11612c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return ScreenCaptureFloatWindow.this.f39812f.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow$d */
    public class C11613d extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f39819a;

        /* renamed from: b */
        public int f39820b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            ScreenCaptureFloatWindow.this.f39808b.getLocationOnScreen(iArr);
            this.f39819a = iArr[0];
            this.f39820b = iArr[1];
            return super.onDown(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            return false;
        }

        public C11613d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ScreenCaptureFloatWindow.this.f39808b.getLayoutParams();
            layoutParams.x = (int) (this.f39819a + rawX);
            layoutParams.y = (int) (this.f39820b + rawY);
            ScreenCaptureFloatWindow.this.f39807a.updateViewLayout(ScreenCaptureFloatWindow.this.f39808b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloatWindow$e */
    public interface InterfaceC11614e {
        /* renamed from: a */
        void mo44739a();

        void onStop();
    }

    public ScreenCaptureFloatWindow(@NonNull Context context) {
        super(context);
        this.f39813g = new ViewOnTouchListenerC11612c();
        this.f39814h = new C11613d();
        m44733g();
    }

    /* renamed from: f */
    public void m44732f() {
        this.f39808b.setVisibility(8);
    }

    public InterfaceC11614e getOnClickListener() {
        return this.f39815i;
    }

    /* renamed from: h */
    public boolean m44734h() {
        return this.f39808b.getVisibility() == 0;
    }

    /* renamed from: i */
    public boolean m44735i() {
        return this.f39808b.getVisibility() == 0;
    }

    /* renamed from: j */
    public void m44736j() {
        this.f39807a.removeView(this);
    }

    /* renamed from: k */
    public void m44737k() {
        this.f39808b.setVisibility(0);
    }

    /* renamed from: l */
    public void m44738l(String timeTip) {
        this.f39809c.setText(timeTip);
    }

    public void setOnClickListener(InterfaceC11614e mOnClickListener) {
        this.f39815i = mOnClickListener;
    }

    /* renamed from: e */
    public static int m44731e(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: g */
    public final void m44733g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.screen_capture_window, (ViewGroup) this, true);
        this.f39808b = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_time);
        this.f39809c = textView;
        textView.setText("00:00");
        TextView textView2 = (TextView) this.f39808b.findViewById(C8207R.id.tv_start_pause);
        this.f39810d = textView2;
        textView2.setVisibility(8);
        TextView textView3 = (TextView) this.f39808b.findViewById(C8207R.id.tv_stop);
        this.f39811e = textView3;
        textView3.setText("结束录制");
        this.f39808b.setOnTouchListener(this.f39813g);
        this.f39810d.setOnClickListener(new ViewOnClickListenerC11610a());
        this.f39811e.setOnClickListener(new ViewOnClickListenerC11611b());
        this.f39812f = new GestureDetector(getContext(), this.f39814h);
    }

    public void setup(boolean front) {
        int i11;
        this.f39807a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f39807a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        this.f39808b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f39808b.getMeasuredWidth();
        int measuredHeight = this.f39808b.getMeasuredHeight();
        layoutParams.x = (i12 - measuredWidth) + m44731e(getContext(), 10.0f);
        layoutParams.y = measuredHeight + m44731e(getContext(), 130.0f);
        this.f39807a.addView(this, layoutParams);
        if (!front) {
            this.f39808b.setVisibility(8);
        }
    }

    public ScreenCaptureFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f39813g = new ViewOnTouchListenerC11612c();
        this.f39814h = new C11613d();
        m44733g();
    }

    public ScreenCaptureFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f39813g = new ViewOnTouchListenerC11612c();
        this.f39814h = new C11613d();
        m44733g();
    }
}
