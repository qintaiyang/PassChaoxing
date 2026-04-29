package com.chaoxing.mobile.intelligentclassroomfeitu;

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
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16298k extends RelativeLayout {

    /* renamed from: a */
    public WindowManager f58286a;

    /* renamed from: b */
    public WindowManager.LayoutParams f58287b;

    /* renamed from: c */
    public float f58288c;

    /* renamed from: d */
    public float f58289d;

    /* renamed from: e */
    public float f58290e;

    /* renamed from: f */
    public float f58291f;

    /* renamed from: g */
    public float f58292g;

    /* renamed from: h */
    public float f58293h;

    /* renamed from: i */
    public float f58294i;

    /* renamed from: j */
    public float f58295j;

    /* renamed from: k */
    public a f58296k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.k$a */
    public interface a {
        void onFinish();
    }

    /* renamed from: a */
    public static /* synthetic */ void m63046a(C16298k c16298k) {
        WindowManager windowManager = c16298k.f58286a;
        if (windowManager != null) {
            windowManager.removeView(c16298k);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m63047b(C16298k c16298k) {
        WindowManager windowManager = c16298k.f58286a;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = c16298k.f58287b;
            layoutParams.width = 0;
            layoutParams.height = 0;
            windowManager.updateViewLayout(c16298k, layoutParams);
        }
    }

    /* renamed from: c */
    public void m63048c() {
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.i
            @Override // java.lang.Runnable
            public final void run() {
                C16298k.m63047b(this.f58277a);
            }
        }, 200L);
    }

    /* renamed from: d */
    public void m63049d() {
        WindowManager.LayoutParams layoutParams = this.f58287b;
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
        this.f58287b.y = (int) C6514d.m23592a(getContext(), 380.0f);
        this.f58286a.addView(this, this.f58287b);
    }

    /* renamed from: f */
    public void m63051f() {
        postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.j
            @Override // java.lang.Runnable
            public final void run() {
                C16298k.m63046a(this.f58279a);
            }
        }, 200L);
    }

    /* renamed from: g */
    public void m63052g(a listener) {
        this.f58296k = listener;
    }

    /* renamed from: h */
    public void m63053h() {
        WindowManager windowManager = this.f58286a;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = this.f58287b;
            layoutParams.width = -2;
            layoutParams.height = -2;
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public C16298k(Context context) {
        super(context);
        m63050e();
    }

    /* renamed from: e */
    public final void m63050e() {
        this.f58286a = (WindowManager) getContext().getSystemService("window");
        this.f58287b = new WindowManager.LayoutParams();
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
                    float f11 = this.f58292g - this.f58288c;
                    float f12 = this.f58293h - this.f58289d;
                    if (f11 < 0.0f) {
                        f11 = 0.0f;
                    }
                    float f13 = this.f58294i;
                    if (f11 > f13) {
                        f11 = f13;
                    }
                    if (f12 < 0.0f) {
                        f12 = 0.0f;
                    }
                    float f14 = this.f58295j;
                    if (f12 > f14) {
                        f12 = f14;
                    }
                    WindowManager.LayoutParams layoutParams = this.f58287b;
                    layoutParams.x = (int) f11;
                    layoutParams.y = (int) f12;
                    this.f58286a.updateViewLayout(this, layoutParams);
                }
            } else if (Math.abs(this.f58292g - this.f58290e) < 3.0f && Math.abs(this.f58293h - this.f58291f) < 3.0f && (aVar = this.f58296k) != null) {
                aVar.onFinish();
            }
        } else {
            this.f58288c = event.getX();
            this.f58289d = event.getY();
            this.f58290e = event.getRawX();
            this.f58291f = event.getRawY();
            this.f58286a.getDefaultDisplay().getRealSize(new Point());
            this.f58294i = r0.x - getWidth();
            this.f58295j = r0.y - getHeight();
        }
        this.f58292g = event.getRawX();
        this.f58293h = event.getRawY();
        return true;
    }
}
