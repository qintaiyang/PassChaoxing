package com.chaoxing.mobile.exam.face.window;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.facedetection.widget.AspectRatio;
import com.chaoxing.facedetection.widget.C6921g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.view.C12222b;
import com.chaoxing.mobile.exam.view.ExamCameraView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamFaceWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f41954a;

    /* renamed from: b */
    public View f41955b;

    /* renamed from: c */
    public ExamCameraView f41956c;

    /* renamed from: d */
    public GestureDetector f41957d;

    /* renamed from: e */
    public int f41958e;

    /* renamed from: f */
    public View.OnTouchListener f41959f;

    /* renamed from: g */
    public GestureDetector.OnGestureListener f41960g;

    /* renamed from: h */
    public WindowManager.LayoutParams f41961h;

    /* renamed from: i */
    public InterfaceC12193c f41962i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.face.window.ExamFaceWindow$a */
    public class ViewOnTouchListenerC12191a implements View.OnTouchListener {
        public ViewOnTouchListenerC12191a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return ExamFaceWindow.this.f41957d.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.face.window.ExamFaceWindow$b */
    public class C12192b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f41964a;

        /* renamed from: b */
        public int f41965b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            ExamFaceWindow.this.f41955b.getLocationOnScreen(iArr);
            this.f41964a = iArr[0];
            this.f41965b = iArr[1];
            return super.onDown(e11);
        }

        public C12192b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (ExamFaceWindow.this.f41962i == null) {
                return true;
            }
            ExamFaceWindow.this.f41962i.onClick();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ExamFaceWindow.this.f41955b.getLayoutParams();
            int i11 = (int) (this.f41964a + rawX);
            int i12 = (int) (this.f41965b + rawY);
            C12222b.m47202d(i11);
            C12222b.m47203e(i12);
            layoutParams.x = i11;
            layoutParams.y = i12;
            ExamFaceWindow.this.f41954a.updateViewLayout(ExamFaceWindow.this.f41955b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.face.window.ExamFaceWindow$c */
    public interface InterfaceC12193c {
        void onClick();
    }

    public ExamFaceWindow(@NonNull Context context) {
        super(context);
        this.f41959f = new ViewOnTouchListenerC12191a();
        this.f41960g = new C12192b();
        m47069h();
    }

    /* renamed from: e */
    public void m47067e(int cameraId) {
        if (this.f41955b.getVisibility() == 0) {
            if (cameraId == 0) {
                this.f41956c.m47192t();
            }
            this.f41956c.m25488g();
            this.f41956c.setFacing(cameraId);
            this.f41956c.m25487f();
        }
    }

    /* renamed from: g */
    public void m47068g() {
        try {
            this.f41961h = (WindowManager.LayoutParams) this.f41955b.getLayoutParams();
            this.f41956c.m47188p();
            this.f41956c.m25488g();
            this.f41955b.setVisibility(8);
            if (isAttachedToWindow()) {
                this.f41954a.removeView(this);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public ExamCameraView getCameraView() {
        return this.f41956c;
    }

    public InterfaceC12193c getOnClickListener() {
        return this.f41962i;
    }

    /* renamed from: i */
    public boolean m47070i() {
        ExamCameraView examCameraView = this.f41956c;
        return examCameraView == null || examCameraView.getFacing() == 1;
    }

    /* renamed from: j */
    public boolean m47071j() {
        return this.f41955b.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m47072k() {
        try {
            this.f41956c.m25488g();
            this.f41954a.removeView(this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public void m47074m() {
        this.f41956c.m47188p();
        if (this.f41961h != null && !isAttachedToWindow()) {
            this.f41954a.addView(this, this.f41961h);
        }
        this.f41955b.setVisibility(0);
        if (this.f41956c.m25484c()) {
            return;
        }
        m47067e(1);
    }

    /* renamed from: n */
    public void m47075n(boolean show) {
        if (show) {
            this.f41956c.m47192t();
        } else {
            this.f41956c.m47188p();
        }
    }

    public void setOnClickListener(InterfaceC12193c mOnClickListener) {
        this.f41962i = mOnClickListener;
    }

    /* renamed from: f */
    public static int m47066f(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: h */
    public final void m47069h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.face_collection_float_view, (ViewGroup) this, true);
        this.f41955b = viewInflate;
        ExamCameraView examCameraView = (ExamCameraView) viewInflate.findViewById(C8207R.id.vCamera);
        this.f41956c = examCameraView;
        examCameraView.setFacing(1);
        this.f41956c.setPictureAutoRotate(false);
        this.f41956c.setEnablePreviewFrame(true);
        this.f41955b.setOnTouchListener(this.f41959f);
        this.f41957d = new GestureDetector(getContext(), this.f41960g);
    }

    /* renamed from: l */
    public void m47073l(boolean front, int screenOrientation) {
        int iM47066f;
        int iM47066f2;
        this.f41954a = (WindowManager) getContext().getSystemService("window");
        this.f41956c.setScreenOrientation(screenOrientation);
        this.f41956c.setAspectRatio(AspectRatio.m25479of(16, 9));
        this.f41956c.setPreviewSize(new C6921g(1280, 720));
        ViewGroup.LayoutParams layoutParams = this.f41956c.getLayoutParams();
        if (layoutParams != null) {
            if (screenOrientation == 1) {
                layoutParams.width = (int) C6514d.m23592a(getContext(), 25.0f);
                layoutParams.height = (int) C6514d.m23592a(getContext(), 30.0f);
            } else {
                layoutParams.width = (int) C6514d.m23592a(getContext(), 100.0f);
                layoutParams.height = (int) C6514d.m23592a(getContext(), 120.0f);
            }
            this.f41956c.setLayoutParams(layoutParams);
        }
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 1000, 40, 1);
        layoutParams2.gravity = 51;
        Point point = new Point();
        this.f41954a.getDefaultDisplay().getSize(point);
        int i11 = point.x;
        this.f41955b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f41955b.getMeasuredWidth();
        this.f41955b.getMeasuredHeight();
        if (C12222b.m47204f()) {
            iM47066f = C12222b.m47200b();
            iM47066f2 = C12222b.m47201c();
        } else {
            iM47066f = (i11 - measuredWidth) - m47066f(getContext(), 10.0f);
            iM47066f2 = m47066f(getContext(), 85.0f);
            C12222b.m47202d(iM47066f);
            C12222b.m47203e(iM47066f2);
        }
        layoutParams2.x = iM47066f;
        layoutParams2.y = iM47066f2;
        this.f41954a.addView(this, layoutParams2);
        if (!front) {
            this.f41955b.setVisibility(8);
        }
    }

    public ExamFaceWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f41959f = new ViewOnTouchListenerC12191a();
        this.f41960g = new C12192b();
        m47069h();
    }

    public ExamFaceWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f41959f = new ViewOnTouchListenerC12191a();
        this.f41960g = new C12192b();
        m47069h();
    }
}
