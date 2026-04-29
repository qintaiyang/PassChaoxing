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
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenCaptureFloat4FeedbackWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f39795a;

    /* renamed from: b */
    public View f39796b;

    /* renamed from: c */
    public TextView f39797c;

    /* renamed from: d */
    public ImageView f39798d;

    /* renamed from: e */
    public GestureDetector f39799e;

    /* renamed from: f */
    public View.OnTouchListener f39800f;

    /* renamed from: g */
    public GestureDetector.OnGestureListener f39801g;

    /* renamed from: h */
    public InterfaceC11609c f39802h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloat4FeedbackWindow$a */
    public class ViewOnTouchListenerC11607a implements View.OnTouchListener {
        public ViewOnTouchListenerC11607a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return ScreenCaptureFloat4FeedbackWindow.this.f39799e.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloat4FeedbackWindow$b */
    public class C11608b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f39804a;

        /* renamed from: b */
        public int f39805b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            ScreenCaptureFloat4FeedbackWindow.this.f39796b.getLocationOnScreen(iArr);
            this.f39804a = iArr[0];
            this.f39805b = iArr[1];
            return super.onDown(e11);
        }

        public C11608b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (ScreenCaptureFloat4FeedbackWindow.this.f39802h == null) {
                return true;
            }
            ScreenCaptureFloat4FeedbackWindow.this.f39802h.mo44726a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ScreenCaptureFloat4FeedbackWindow.this.f39796b.getLayoutParams();
            layoutParams.x = (int) (this.f39804a + rawX);
            layoutParams.y = (int) (this.f39805b + rawY);
            ScreenCaptureFloat4FeedbackWindow.this.f39795a.updateViewLayout(ScreenCaptureFloat4FeedbackWindow.this.f39796b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.screenRecorder.ScreenCaptureFloat4FeedbackWindow$c */
    public interface InterfaceC11609c {
        /* renamed from: a */
        void mo44726a();
    }

    public ScreenCaptureFloat4FeedbackWindow(@NonNull Context context) {
        super(context);
        this.f39800f = new ViewOnTouchListenerC11607a();
        this.f39801g = new C11608b();
        m44720g();
    }

    /* renamed from: f */
    public void m44719f() {
        this.f39796b.setVisibility(8);
    }

    public InterfaceC11609c getOnClickListener() {
        return this.f39802h;
    }

    /* renamed from: h */
    public boolean m44721h() {
        return this.f39796b.getVisibility() == 0;
    }

    /* renamed from: i */
    public boolean m44722i() {
        return this.f39796b.getVisibility() == 0;
    }

    /* renamed from: j */
    public void m44723j() {
        this.f39795a.removeView(this);
    }

    /* renamed from: k */
    public void m44724k() {
        this.f39796b.setVisibility(0);
    }

    /* renamed from: l */
    public void m44725l(String timeTip) {
        this.f39797c.setText(timeTip);
    }

    public void setOnClickListener(InterfaceC11609c mOnClickListener) {
        this.f39802h = mOnClickListener;
    }

    /* renamed from: e */
    public static int m44718e(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: g */
    public final void m44720g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.feedback_screen_capture_window, (ViewGroup) this, true);
        this.f39796b = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_time);
        this.f39797c = textView;
        textView.setText("00:00");
        this.f39798d = (ImageView) this.f39796b.findViewById(C8207R.id.ivRecord);
        this.f39796b.setOnTouchListener(this.f39800f);
        this.f39799e = new GestureDetector(getContext(), this.f39801g);
    }

    public void setup(boolean front) {
        int i11;
        this.f39795a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f39795a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        int i13 = point.y;
        this.f39796b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f39796b.getMeasuredWidth();
        int measuredHeight = this.f39796b.getMeasuredHeight();
        layoutParams.x = (i12 - measuredWidth) - m44718e(getContext(), 10.0f);
        layoutParams.y = (i13 / 2) + (measuredHeight / 2);
        this.f39795a.addView(this, layoutParams);
        if (!front) {
            this.f39796b.setVisibility(8);
        }
    }

    public ScreenCaptureFloat4FeedbackWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f39800f = new ViewOnTouchListenerC11607a();
        this.f39801g = new C11608b();
        m44720g();
    }

    public ScreenCaptureFloat4FeedbackWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f39800f = new ViewOnTouchListenerC11607a();
        this.f39801g = new C11608b();
        m44720g();
    }
}
