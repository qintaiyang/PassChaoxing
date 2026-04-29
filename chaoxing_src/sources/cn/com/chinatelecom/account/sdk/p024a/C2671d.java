package cn.com.chinatelecom.account.sdk.p024a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.com.chinatelecom.account.api.C2634b;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p026ui.AuthActivity;
import cn.com.chinatelecom.account.sdk.p026ui.MiniAuthActivity;

/* renamed from: cn.com.chinatelecom.account.sdk.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2671d {

    /* renamed from: a */
    private static AuthPageConfig f2551a;

    /* renamed from: b */
    private static AuthViewConfig f2552b;

    /* renamed from: c */
    private static volatile C2671d f2553c;

    /* renamed from: a */
    public static C2671d m2471a() {
        if (f2553c == null) {
            synchronized (C2671d.class) {
                try {
                    if (f2553c == null) {
                        f2553c = new C2671d();
                    }
                } finally {
                }
            }
        }
        return f2553c;
    }

    /* renamed from: b */
    public AuthPageConfig m2476b() {
        AuthPageConfig authPageConfig;
        synchronized (C2671d.class) {
            authPageConfig = f2551a;
        }
        return authPageConfig;
    }

    /* renamed from: f */
    public static synchronized void m2472f() {
        f2551a = null;
        f2552b = null;
    }

    /* renamed from: a */
    public void m2473a(Context context) {
        if (C2634b.m2096a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.AuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f2551a;
        if (authPageConfig != null && authPageConfig.m2278C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f2551a.m2280E(), f2551a.m2281F());
        }
    }

    /* renamed from: b */
    public void m2477b(Context context) {
        if (C2634b.m2096a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f2551a;
        if (authPageConfig != null && authPageConfig.m2278C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f2551a.m2280E(), f2551a.m2281F());
        }
    }

    /* renamed from: c */
    public AuthViewConfig m2478c() {
        AuthViewConfig authViewConfig;
        synchronized (C2671d.class) {
            authViewConfig = f2552b;
        }
        return authViewConfig;
    }

    /* renamed from: a */
    public void m2474a(AuthPageConfig authPageConfig) {
        synchronized (C2671d.class) {
            f2551a = authPageConfig;
        }
    }

    /* renamed from: d */
    public void m2479d() {
        AuthActivity authActivityM2510a = AuthActivity.m2510a();
        if (authActivityM2510a != null) {
            authActivityM2510a.m2516d();
            AuthPageConfig authPageConfig = f2551a;
            if (authPageConfig != null && authPageConfig.m2279D()) {
                authActivityM2510a.overridePendingTransition(f2551a.m2282G(), f2551a.m2283H());
            }
        }
    }

    /* renamed from: e */
    public void m2480e() {
        MiniAuthActivity miniAuthActivityM2517a = MiniAuthActivity.m2517a();
        if (miniAuthActivityM2517a != null) {
            miniAuthActivityM2517a.m2522d();
            AuthPageConfig authPageConfig = f2551a;
            if (authPageConfig != null && authPageConfig.m2279D()) {
                miniAuthActivityM2517a.overridePendingTransition(f2551a.m2282G(), f2551a.m2283H());
            }
        }
    }

    /* renamed from: a */
    public void m2475a(AuthViewConfig authViewConfig) {
        synchronized (C2671d.class) {
            f2552b = authViewConfig;
        }
    }
}
