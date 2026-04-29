package com.networkbench.agent.impl.floatbtnmanager;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29359g {

    /* renamed from: b */
    private static C29359g f110924b;

    /* renamed from: d */
    private static final InterfaceC29242e f110925d = C29243f.m117462a();

    /* renamed from: a */
    private WindowManager f110926a;

    /* renamed from: c */
    private Context f110927c;

    /* renamed from: a */
    public static C29359g m118173a(Context context) {
        if (f110924b == null) {
            f110924b = new C29359g(context);
        }
        return f110924b;
    }

    /* renamed from: b */
    public boolean m118176b(View view, WindowManager.LayoutParams layoutParams) {
        try {
            this.f110926a.updateViewLayout(view, layoutParams);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private C29359g(Context context) {
        this.f110927c = context;
        this.f110926a = (WindowManager) context.getSystemService("window");
    }

    /* renamed from: a */
    public boolean m118175a(View view, WindowManager.LayoutParams layoutParams) {
        try {
            this.f110926a.addView(view, layoutParams);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m118174a(View view) {
        try {
            this.f110926a.removeView(view);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
