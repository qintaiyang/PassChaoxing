package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import p684jg.C35147f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PPTActiveFloatWindow extends FrameLayout {

    /* renamed from: a */
    public WindowManager f23505a;

    /* renamed from: b */
    public View f23506b;

    /* renamed from: c */
    public ImageView f23507c;

    /* renamed from: d */
    public String f23508d;

    /* renamed from: e */
    public int f23509e;

    /* renamed from: f */
    public GestureDetector f23510f;

    /* renamed from: g */
    public View.OnTouchListener f23511g;

    /* renamed from: h */
    public GestureDetector.OnGestureListener f23512h;

    /* renamed from: i */
    public InterfaceC7394c f23513i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.PPTActiveFloatWindow$a */
    public class ViewOnTouchListenerC7392a implements View.OnTouchListener {
        public ViewOnTouchListenerC7392a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return PPTActiveFloatWindow.this.f23510f.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.PPTActiveFloatWindow$b */
    public class C7393b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f23515a;

        /* renamed from: b */
        public int f23516b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            PPTActiveFloatWindow.this.f23506b.getLocationOnScreen(iArr);
            this.f23515a = iArr[0];
            this.f23516b = iArr[1];
            return super.onDown(e11);
        }

        public C7393b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (PPTActiveFloatWindow.this.f23513i == null) {
                return true;
            }
            PPTActiveFloatWindow.this.f23513i.onClick();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) PPTActiveFloatWindow.this.f23506b.getLayoutParams();
            layoutParams.x = (int) (this.f23515a + rawX);
            layoutParams.y = (int) (this.f23516b + rawY);
            C35147f.m139465e().m139476i(PPTActiveFloatWindow.class.getName(), new C35147f.c().m139485d((int) C6514d.m23592a(PPTActiveFloatWindow.this.getContext(), 72.0f)).m139486e(layoutParams.x).m139487f(layoutParams.y));
            PPTActiveFloatWindow.this.f23505a.updateViewLayout(PPTActiveFloatWindow.this.f23506b, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.PPTActiveFloatWindow$c */
    public interface InterfaceC7394c {
        void onClick();
    }

    public PPTActiveFloatWindow(@NonNull Context context) {
        super(context);
        this.f23511g = new ViewOnTouchListenerC7392a();
        this.f23512h = new C7393b();
        m27443f();
    }

    /* renamed from: e */
    public void m27442e() {
        this.f23506b.setVisibility(8);
    }

    /* renamed from: g */
    public boolean m27444g() {
        return this.f23506b.getVisibility() == 0;
    }

    public InterfaceC7394c getOnClickListener() {
        return this.f23513i;
    }

    /* renamed from: h */
    public boolean m27445h() {
        return this.f23506b.getVisibility() == 0;
    }

    /* renamed from: j */
    public void m27447j() {
        if (!TextUtils.isEmpty(this.f23508d)) {
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17592t().load(this.f23508d).mo18337y(C8207R.drawable.ppt_active_float_button).m17547m1(this.f23507c);
        } else if (this.f23509e > 0) {
            this.f23507c.setImageDrawable(ContextCompat.getDrawable(getContext(), this.f23509e));
        } else {
            this.f23507c.setImageResource(C8207R.drawable.ppt_active_float_button);
        }
    }

    /* renamed from: k */
    public void m27448k() {
        this.f23506b.setVisibility(0);
        m27447j();
    }

    /* renamed from: l */
    public void m27449l(String logoUrl, int logoResource) {
        this.f23508d = logoUrl;
        this.f23509e = logoResource;
    }

    public void setOnClickListener(InterfaceC7394c mOnClickListener) {
        this.f23513i = mOnClickListener;
    }

    /* renamed from: f */
    public final void m27443f() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.ppt_active_float_button, (ViewGroup) this, true);
        this.f23506b = viewInflate;
        this.f23507c = (ImageView) viewInflate.findViewById(C8207R.id.iv_content);
        ClassCastScreenManager.m101093h().m101127k(getContext());
        this.f23506b.setOnTouchListener(this.f23511g);
        this.f23510f = new GestureDetector(getContext(), this.f23512h);
    }

    /* renamed from: i */
    public void m27446i() {
        C35147f.m139465e().m139478l(PPTActiveFloatWindow.class.getName());
        this.f23505a.removeView(this);
        this.f23509e = 0;
        this.f23508d = "";
    }

    public void setup(boolean front) {
        int i11;
        this.f23505a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f23505a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        this.f23506b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f23506b.getMeasuredWidth();
        this.f23506b.getMeasuredHeight();
        layoutParams.x = i12 - measuredWidth;
        layoutParams.y = (int) (C6514d.m23592a(getContext(), 92.0f) - C6515e.m23597b(this.f23505a).getHeight());
        C35147f.m139465e().m139478l(PPTActiveFloatWindow.class.getName());
        C35147f.c cVarM139474b = C35147f.m139465e().m139474b(getContext());
        layoutParams.x = cVarM139474b.m139483b();
        layoutParams.y = cVarM139474b.m139484c();
        layoutParams.x = C35147f.m139471n(getContext(), 76);
        layoutParams.y = C35147f.m139472o(getContext(), 100, true);
        layoutParams.width = (int) C6514d.m23592a(getContext(), 60.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 60.0f);
        C35147f.m139465e().m139476i(PPTActiveFloatWindow.class.getName(), new C35147f.c().m139485d((int) C6514d.m23592a(getContext(), 72.0f)).m139486e(layoutParams.x).m139487f(layoutParams.y));
        this.f23505a.addView(this, layoutParams);
        if (!front) {
            this.f23506b.setVisibility(8);
        }
    }

    public PPTActiveFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f23511g = new ViewOnTouchListenerC7392a();
        this.f23512h = new C7393b();
        m27443f();
    }

    public PPTActiveFloatWindow(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f23511g = new ViewOnTouchListenerC7392a();
        this.f23512h = new C7393b();
        m27443f();
    }
}
