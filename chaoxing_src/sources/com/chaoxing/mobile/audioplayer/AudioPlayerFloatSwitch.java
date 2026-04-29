package com.chaoxing.mobile.audioplayer;

import android.animation.ObjectAnimator;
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
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.floatwindow.C8161a;
import com.chaoxing.mobile.C8207R;
import p684jg.C35147f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AudioPlayerFloatSwitch extends FrameLayout {

    /* renamed from: a */
    public WindowManager f27824a;

    /* renamed from: b */
    public View f27825b;

    /* renamed from: c */
    public ImageView f27826c;

    /* renamed from: d */
    public GestureDetector f27827d;

    /* renamed from: e */
    public InterfaceC8506c f27828e;

    /* renamed from: f */
    public C8161a f27829f;

    /* renamed from: g */
    public View.OnTouchListener f27830g;

    /* renamed from: h */
    public GestureDetector.OnGestureListener f27831h;

    /* renamed from: i */
    public ObjectAnimator f27832i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.audioplayer.AudioPlayerFloatSwitch$a */
    public class ViewOnTouchListenerC8504a implements View.OnTouchListener {
        public ViewOnTouchListenerC8504a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return AudioPlayerFloatSwitch.this.f27827d.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.audioplayer.AudioPlayerFloatSwitch$b */
    public class C8505b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f27834a;

        /* renamed from: b */
        public int f27835b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            AudioPlayerFloatSwitch.this.f27825b.getLocationOnScreen(iArr);
            this.f27834a = iArr[0];
            this.f27835b = iArr[1];
            return super.onDown(e11);
        }

        public C8505b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (AudioPlayerFloatSwitch.this.f27828e == null) {
                return true;
            }
            AudioPlayerFloatSwitch.this.f27828e.m32229a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) AudioPlayerFloatSwitch.this.f27825b.getLayoutParams();
            layoutParams.x = (int) (this.f27834a + rawX);
            layoutParams.y = (int) (this.f27835b + rawY);
            AudioPlayerFloatSwitch.this.f27824a.updateViewLayout(AudioPlayerFloatSwitch.this.f27825b, layoutParams);
            AudioPlayerFloatSwitch.this.f27829f.m31291c();
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.audioplayer.AudioPlayerFloatSwitch$c */
    public interface InterfaceC8506c {
        /* renamed from: a */
        void m32229a();
    }

    public AudioPlayerFloatSwitch(@NonNull Context context) {
        super(context);
        this.f27830g = new ViewOnTouchListenerC8504a();
        this.f27831h = new C8505b();
        m32222h();
    }

    /* renamed from: g */
    public void m32221g() {
        View view = this.f27825b;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f27825b.setVisibility(8);
    }

    /* renamed from: i */
    public boolean m32223i() {
        return this.f27825b.getVisibility() == 0;
    }

    /* renamed from: j */
    public boolean m32224j() {
        return this.f27825b.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m32225k() {
        ObjectAnimator objectAnimator = this.f27832i;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    /* renamed from: l */
    public void m32226l() {
        this.f27829f.m31298j();
        this.f27824a.removeView(this);
    }

    /* renamed from: m */
    public void m32227m() {
        View view = this.f27825b;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.f27825b.setVisibility(0);
    }

    /* renamed from: n */
    public void m32228n() {
        if (this.f27832i == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f27826c, "rotation", -360.0f, 0.0f);
            this.f27832i = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5000L);
            this.f27832i.setRepeatCount(-1);
            this.f27832i.setRepeatMode(1);
        }
        if (this.f27832i.isPaused()) {
            this.f27832i.resume();
        } else {
            if (this.f27832i.isRunning()) {
                return;
            }
            this.f27832i.start();
        }
    }

    public void setOnSwitchListener(InterfaceC8506c onSwitchListener) {
        this.f27828e = onSwitchListener;
    }

    /* renamed from: f */
    public static int m32220f(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: h */
    public final void m32222h() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.music_float_switch, (ViewGroup) this, true);
        this.f27825b = viewInflate;
        viewInflate.setOnTouchListener(this.f27830g);
        this.f27826c = (ImageView) this.f27825b.findViewById(C8207R.id.iv_switch);
        this.f27827d = new GestureDetector(getContext(), this.f27831h);
    }

    public void setup(boolean front) {
        int i11;
        this.f27824a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        this.f27824a.getDefaultDisplay().getSize(new Point());
        this.f27825b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f27825b.getMeasuredWidth();
        this.f27825b.getMeasuredHeight();
        layoutParams.x = C35147f.m139471n(getContext(), 76);
        layoutParams.y = C35147f.m139472o(getContext(), 210, false);
        this.f27824a.addView(this, layoutParams);
        if (!front) {
            this.f27825b.setVisibility(8);
        }
        C8161a c8161a = new C8161a(this.f27824a, this);
        this.f27829f = c8161a;
        c8161a.m31294f();
    }

    public AudioPlayerFloatSwitch(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f27830g = new ViewOnTouchListenerC8504a();
        this.f27831h = new C8505b();
        m32222h();
    }

    public AudioPlayerFloatSwitch(@NonNull Context context, @Nullable AttributeSet attrs, @AttrRes int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f27830g = new ViewOnTouchListenerC8504a();
        this.f27831h = new C8505b();
        m32222h();
    }
}
