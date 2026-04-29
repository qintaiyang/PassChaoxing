package com.chaoxing.mobile.intelligentclassroom;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroom.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16096a2 {

    /* renamed from: h */
    public static volatile C16096a2 f57637h;

    /* renamed from: a */
    public final Context f57638a;

    /* renamed from: b */
    public final WindowManager f57639b;

    /* renamed from: e */
    public C16114d2 f57642e;

    /* renamed from: f */
    public PushParams f57643f;

    /* renamed from: g */
    public final Object f57644g = new Object();

    /* renamed from: c */
    public final Handler f57640c = new Handler();

    /* renamed from: d */
    public final WindowManager.LayoutParams f57641d = new WindowManager.LayoutParams();

    /* renamed from: a */
    public static /* synthetic */ void m62400a(C16096a2 c16096a2) {
        C16114d2 c16114d2;
        WindowManager windowManager = c16096a2.f57639b;
        if (windowManager != null && (c16114d2 = c16096a2.f57642e) != null) {
            windowManager.removeView(c16114d2);
        }
        c16096a2.f57642e = null;
        synchronized (c16096a2.f57644g) {
            c16096a2.f57643f = null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m62401b(C16096a2 c16096a2, PushParams pushParams, Context context, Intent intent, int i11) {
        if (c16096a2.f57642e == null) {
            if (pushParams != null) {
                synchronized (c16096a2.f57644g) {
                    c16096a2.f57643f = new PushParams(pushParams);
                }
            }
            c16096a2.f57642e = new C16114d2(context);
            WindowManager.LayoutParams layoutParams = c16096a2.f57641d;
            layoutParams.type = 2038;
            if (Build.VERSION.SDK_INT < 26) {
                layoutParams.type = 2002;
            }
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.flags = 40;
            layoutParams.gravity = 8388659;
            layoutParams.format = 1;
            layoutParams.x = (int) (C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 35.0f));
            c16096a2.f57641d.y = (int) C6514d.m23592a(context, 380.0f);
            c16096a2.f57642e.m62438k(c16096a2.f57641d);
            c16096a2.f57639b.addView(c16096a2.f57642e, c16096a2.f57641d);
            c16096a2.f57642e.m62440m(intent, i11, pushParams);
        }
    }

    /* renamed from: c */
    public static C16096a2 m62402c(Context context) {
        if (f57637h == null) {
            synchronized (C16096a2.class) {
                try {
                    if (f57637h == null) {
                        f57637h = new C16096a2(context);
                    }
                } finally {
                }
            }
        }
        return f57637h;
    }

    /* renamed from: d */
    public PushParams m62403d() {
        synchronized (this.f57644g) {
            try {
                if (this.f57643f == null) {
                    return null;
                }
                return new PushParams(this.f57643f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m62404e() {
        WindowManager windowManager = this.f57639b;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = this.f57641d;
            layoutParams.width = 0;
            layoutParams.height = 0;
            C16114d2 c16114d2 = this.f57642e;
            if (c16114d2 != null) {
                windowManager.updateViewLayout(c16114d2, layoutParams);
            }
        }
    }

    /* renamed from: f */
    public boolean m62405f() {
        return this.f57642e != null;
    }

    /* renamed from: g */
    public void m62406g() {
        if (this.f57639b != null) {
            this.f57641d.width = (int) C6514d.m23592a(this.f57638a, 35.0f);
            this.f57641d.height = (int) C6514d.m23592a(this.f57638a, 80.0f);
            C16114d2 c16114d2 = this.f57642e;
            if (c16114d2 != null) {
                this.f57639b.updateViewLayout(c16114d2, this.f57641d);
            }
        }
    }

    /* renamed from: h */
    public void m62407h(final Context context, final Intent capScreenIntent, final int capScreenCode, final PushParams params) {
        this.f57640c.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.z1
            @Override // java.lang.Runnable
            public final void run() {
                C16096a2.m62401b(this.f57820a, params, context, capScreenIntent, capScreenCode);
            }
        }, 200L);
    }

    /* renamed from: i */
    public void m62408i() {
        C16114d2 c16114d2 = this.f57642e;
        if (c16114d2 != null) {
            c16114d2.m62441n();
            this.f57640c.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.y1
                @Override // java.lang.Runnable
                public final void run() {
                    C16096a2.m62400a(this.f57818a);
                }
            }, 300L);
        }
    }

    public C16096a2(Context context) {
        this.f57638a = context.getApplicationContext();
        this.f57639b = (WindowManager) context.getApplicationContext().getSystemService("window");
    }
}
