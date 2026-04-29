package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.intelligentclassroomfeitu.bean.PushParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16233c2 {

    /* renamed from: h */
    public static volatile C16233c2 f58083h;

    /* renamed from: a */
    public final Context f58084a;

    /* renamed from: b */
    public final WindowManager f58085b;

    /* renamed from: e */
    public C16255f2 f58088e;

    /* renamed from: f */
    public PushParams f58089f;

    /* renamed from: g */
    public final Object f58090g = new Object();

    /* renamed from: c */
    public final Handler f58086c = new Handler();

    /* renamed from: d */
    public final WindowManager.LayoutParams f58087d = new WindowManager.LayoutParams();

    /* renamed from: a */
    public static /* synthetic */ void m62794a(C16233c2 c16233c2) {
        C16255f2 c16255f2;
        WindowManager windowManager = c16233c2.f58085b;
        if (windowManager != null && (c16255f2 = c16233c2.f58088e) != null) {
            windowManager.removeView(c16255f2);
        }
        c16233c2.f58088e = null;
        synchronized (c16233c2.f58090g) {
            c16233c2.f58089f = null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m62795b(C16233c2 c16233c2, PushParams pushParams, Context context, Intent intent, int i11) {
        if (c16233c2.f58088e == null) {
            if (pushParams != null) {
                synchronized (c16233c2.f58090g) {
                    c16233c2.f58089f = new PushParams(pushParams);
                }
            }
            c16233c2.f58088e = new C16255f2(context);
            WindowManager.LayoutParams layoutParams = c16233c2.f58087d;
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
            c16233c2.f58087d.y = (int) C6514d.m23592a(context, 380.0f);
            c16233c2.f58088e.m62887k(c16233c2.f58087d);
            c16233c2.f58085b.addView(c16233c2.f58088e, c16233c2.f58087d);
            c16233c2.f58088e.m62889m(intent, i11, pushParams);
        }
    }

    /* renamed from: c */
    public static C16233c2 m62796c(Context context) {
        if (f58083h == null) {
            synchronized (C16233c2.class) {
                try {
                    if (f58083h == null) {
                        f58083h = new C16233c2(context);
                    }
                } finally {
                }
            }
        }
        return f58083h;
    }

    /* renamed from: d */
    public PushParams m62797d() {
        synchronized (this.f58090g) {
            try {
                if (this.f58089f == null) {
                    return null;
                }
                return new PushParams(this.f58089f);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m62798e() {
        WindowManager windowManager = this.f58085b;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = this.f58087d;
            layoutParams.width = 0;
            layoutParams.height = 0;
            C16255f2 c16255f2 = this.f58088e;
            if (c16255f2 != null) {
                windowManager.updateViewLayout(c16255f2, layoutParams);
            }
        }
    }

    /* renamed from: f */
    public boolean m62799f() {
        return this.f58088e != null;
    }

    /* renamed from: g */
    public void m62800g() {
        if (this.f58085b != null) {
            this.f58087d.width = (int) C6514d.m23592a(this.f58084a, 35.0f);
            this.f58087d.height = (int) C6514d.m23592a(this.f58084a, 80.0f);
            C16255f2 c16255f2 = this.f58088e;
            if (c16255f2 != null) {
                this.f58085b.updateViewLayout(c16255f2, this.f58087d);
            }
        }
    }

    /* renamed from: h */
    public void m62801h(final Context context, final Intent capScreenIntent, final int capScreenCode, final PushParams params) {
        this.f58086c.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.b2
            @Override // java.lang.Runnable
            public final void run() {
                C16233c2.m62795b(this.f58067a, params, context, capScreenIntent, capScreenCode);
            }
        }, 200L);
    }

    /* renamed from: i */
    public void m62802i() {
        C16255f2 c16255f2 = this.f58088e;
        if (c16255f2 != null) {
            c16255f2.m62890n();
            this.f58086c.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.a2
                @Override // java.lang.Runnable
                public final void run() {
                    C16233c2.m62794a(this.f57932a);
                }
            }, 300L);
        }
    }

    public C16233c2(Context context) {
        this.f58084a = context.getApplicationContext();
        this.f58085b = (WindowManager) context.getApplicationContext().getSystemService("window");
    }
}
