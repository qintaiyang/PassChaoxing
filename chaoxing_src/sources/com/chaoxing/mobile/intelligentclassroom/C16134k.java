package com.chaoxing.mobile.intelligentclassroom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16134k extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f57718a;

    /* renamed from: b */
    public WindowManager.LayoutParams f57719b;

    /* renamed from: c */
    public float f57720c;

    /* renamed from: d */
    public float f57721d;

    /* renamed from: e */
    public float f57722e;

    /* renamed from: f */
    public float f57723f;

    /* renamed from: g */
    public float f57724g;

    /* renamed from: h */
    public float f57725h;

    /* renamed from: i */
    public float f57726i;

    /* renamed from: j */
    public float f57727j;

    /* renamed from: k */
    public a f57728k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.k$a */
    public interface a {
        void onFinish();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62469a(C16134k c16134k) {
        WindowManager windowManager = c16134k.f57718a;
        if (windowManager != null) {
            windowManager.removeView(c16134k);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m62470b(C16134k c16134k) {
        WindowManager windowManager = c16134k.f57718a;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = c16134k.f57719b;
            layoutParams.width = 0;
            layoutParams.height = 0;
            windowManager.updateViewLayout(c16134k, layoutParams);
        }
    }

    /* renamed from: c */
    public void m62471c() {
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.i
            @Override // java.lang.Runnable
            public final void run() {
                C16134k.m62470b(this.f57708a);
            }
        }, 200L);
    }

    /* renamed from: d */
    public void m62472d() {
        WindowManager.LayoutParams layoutParams = this.f57719b;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 40;
        layoutParams.gravity = 8388659;
        layoutParams.format = 1;
        layoutParams.x = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 35.0f));
        this.f57719b.y = (int) C6514d.m23592a(getContext(), 380.0f);
        this.f57718a.addView(this, this.f57719b);
    }

    /* renamed from: f */
    public void m62474f() {
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.j
            @Override // java.lang.Runnable
            public final void run() {
                C16134k.m62469a(this.f57715a);
            }
        }, 200L);
    }

    /* renamed from: g */
    public void m62475g(a listener) {
        this.f57728k = listener;
    }

    /* renamed from: h */
    public void m62476h() {
        WindowManager windowManager = this.f57718a;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = this.f57719b;
            layoutParams.width = -2;
            layoutParams.height = -2;
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public C16134k(Context context) {
        super(context);
        m62473e();
    }

    /* renamed from: e */
    public final void m62473e() {
        this.f57718a = (WindowManager) getContext().getSystemService("window");
        this.f57719b = new WindowManager.LayoutParams();
        View.inflate(getContext(), C8207R.layout.view_content_screen_float, this);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        a aVar;
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float f11 = this.f57724g - this.f57720c;
                    float f12 = this.f57725h - this.f57721d;
                    if (f11 < 0.0f) {
                        f11 = 0.0f;
                    }
                    float f13 = this.f57726i;
                    if (f11 > f13) {
                        f11 = f13;
                    }
                    if (f12 < 0.0f) {
                        f12 = 0.0f;
                    }
                    float f14 = this.f57727j;
                    if (f12 > f14) {
                        f12 = f14;
                    }
                    WindowManager.LayoutParams layoutParams = this.f57719b;
                    layoutParams.x = (int) f11;
                    layoutParams.y = (int) f12;
                    this.f57718a.updateViewLayout(this, layoutParams);
                }
            } else if (Math.abs(this.f57724g - this.f57722e) < 3.0f && Math.abs(this.f57725h - this.f57723f) < 3.0f && (aVar = this.f57728k) != null) {
                aVar.onFinish();
            }
        } else {
            this.f57720c = event.getX();
            this.f57721d = event.getY();
            this.f57722e = event.getRawX();
            this.f57723f = event.getRawY();
            this.f57718a.getDefaultDisplay().getRealSize(new Point());
            this.f57726i = r0.x - getWidth();
            this.f57727j = r0.y - getHeight();
        }
        this.f57724g = event.getRawX();
        this.f57725h = event.getRawY();
        return true;
    }
}
