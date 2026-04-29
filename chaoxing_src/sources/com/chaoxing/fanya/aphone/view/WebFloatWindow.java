package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.AttributeSet;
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
import p684jg.C35147f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WebFloatWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f23518a;

    /* renamed from: b */
    public View f23519b;

    /* renamed from: c */
    public TextView f23520c;

    /* renamed from: d */
    public GestureDetector f23521d;

    /* renamed from: e */
    public View.OnTouchListener f23522e;

    /* renamed from: f */
    public GestureDetector.OnGestureListener f23523f;

    /* renamed from: g */
    public InterfaceC7397c f23524g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.WebFloatWindow$a */
    public class ViewOnTouchListenerC7395a implements View.OnTouchListener {
        public ViewOnTouchListenerC7395a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return WebFloatWindow.this.f23521d.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.WebFloatWindow$b */
    public class C7396b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f23526a;

        /* renamed from: b */
        public int f23527b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            WebFloatWindow.this.f23519b.getLocationOnScreen(iArr);
            this.f23526a = iArr[0];
            this.f23527b = iArr[1];
            return super.onDown(e11);
        }

        public C7396b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (WebFloatWindow.this.f23524g == null) {
                return true;
            }
            WebFloatWindow.this.f23524g.onClick();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) WebFloatWindow.this.f23519b.getLayoutParams();
            layoutParams.x = (int) (this.f23526a + rawX);
            layoutParams.y = (int) (this.f23527b + rawY);
            WebFloatWindow.this.f23518a.updateViewLayout(WebFloatWindow.this.f23519b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.WebFloatWindow$c */
    public interface InterfaceC7397c {
        void onClick();
    }

    public WebFloatWindow(@NonNull Context context) {
        super(context);
        this.f23522e = new ViewOnTouchListenerC7395a();
        this.f23523f = new C7396b();
        m27455f();
    }

    /* renamed from: j */
    public void m27459j(boolean front, int ballType) {
        if (ballType == 1) {
            this.f23520c.setBackgroundResource(C8207R.drawable.ic_live_float_button);
        }
        this.f23518a = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 40, 1);
        layoutParams.gravity = 51;
        this.f23518a.getDefaultDisplay().getSize(new Point());
        this.f23519b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f23519b.getMeasuredWidth();
        this.f23519b.getMeasuredHeight();
        layoutParams.x = C35147f.m139471n(getContext(), 76);
        layoutParams.y = C35147f.m139472o(getContext(), 100, true);
        this.f23518a.addView(this, layoutParams);
        if (front) {
            return;
        }
        this.f23519b.setVisibility(8);
    }

    /* renamed from: e */
    public void m27454e() {
        this.f23519b.setVisibility(8);
    }

    /* renamed from: g */
    public boolean m27456g() {
        return this.f23519b.getVisibility() == 0;
    }

    public InterfaceC7397c getOnClickListener() {
        return this.f23524g;
    }

    /* renamed from: h */
    public boolean m27457h() {
        return this.f23519b.getVisibility() == 0;
    }

    /* renamed from: i */
    public void m27458i() {
        this.f23518a.removeView(this);
    }

    /* renamed from: k */
    public void m27460k() {
        this.f23519b.setVisibility(0);
    }

    public void setOnClickListener(InterfaceC7397c mOnClickListener) {
        this.f23524g = mOnClickListener;
    }

    /* renamed from: f */
    public final void m27455f() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.web_float_button, (ViewGroup) this, true);
        this.f23519b = viewInflate;
        this.f23520c = (TextView) viewInflate.findViewById(C8207R.id.tv_content);
        this.f23519b.setOnTouchListener(this.f23522e);
        this.f23521d = new GestureDetector(getContext(), this.f23523f);
    }

    public WebFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f23522e = new ViewOnTouchListenerC7395a();
        this.f23523f = new C7396b();
        m27455f();
    }

    public WebFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f23522e = new ViewOnTouchListenerC7395a();
        this.f23523f = new C7396b();
        m27455f();
    }
}
