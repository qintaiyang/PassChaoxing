package cn.com.chinatelecom.account.sdk.p039a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.com.chinatelecom.account.api.C2717b;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p041ui.AuthActivity;
import cn.com.chinatelecom.account.sdk.p041ui.MiniAuthActivity;

/* renamed from: cn.com.chinatelecom.account.sdk.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2754d {

    /* renamed from: a */
    private static AuthPageConfig f2793a;

    /* renamed from: b */
    private static AuthViewConfig f2794b;

    /* renamed from: c */
    private static volatile C2754d f2795c;

    /* renamed from: a */
    public static C2754d m2776a() {
        if (f2795c == null) {
            synchronized (C2754d.class) {
                try {
                    if (f2795c == null) {
                        f2795c = new C2754d();
                    }
                } finally {
                }
            }
        }
        return f2795c;
    }

    /* renamed from: b */
    public AuthPageConfig m2781b() {
        AuthPageConfig authPageConfig;
        synchronized (C2754d.class) {
            authPageConfig = f2793a;
        }
        return authPageConfig;
    }

    /* renamed from: f */
    public static synchronized void m2777f() {
        f2793a = null;
        f2794b = null;
    }

    /* renamed from: a */
    public void m2778a(Context context) {
        if (C2717b.m2401a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.AuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f2793a;
        if (authPageConfig != null && authPageConfig.m2583C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f2793a.m2585E(), f2793a.m2586F());
        }
    }

    /* renamed from: b */
    public void m2782b(Context context) {
        if (C2717b.m2401a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f2793a;
        if (authPageConfig != null && authPageConfig.m2583C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f2793a.m2585E(), f2793a.m2586F());
        }
    }

    /* renamed from: c */
    public AuthViewConfig m2783c() {
        AuthViewConfig authViewConfig;
        synchronized (C2754d.class) {
            authViewConfig = f2794b;
        }
        return authViewConfig;
    }

    /* renamed from: a */
    public void m2779a(AuthPageConfig authPageConfig) {
        synchronized (C2754d.class) {
            f2793a = authPageConfig;
        }
    }

    /* renamed from: d */
    public void m2784d() {
        AuthActivity authActivityM2815a = AuthActivity.m2815a();
        if (authActivityM2815a != null) {
            authActivityM2815a.m2821d();
            AuthPageConfig authPageConfig = f2793a;
            if (authPageConfig != null && authPageConfig.m2584D()) {
                authActivityM2815a.overridePendingTransition(f2793a.m2587G(), f2793a.m2588H());
            }
        }
    }

    /* renamed from: e */
    public void m2785e() {
        MiniAuthActivity miniAuthActivityM2822a = MiniAuthActivity.m2822a();
        if (miniAuthActivityM2822a != null) {
            miniAuthActivityM2822a.m2827d();
            AuthPageConfig authPageConfig = f2793a;
            if (authPageConfig != null && authPageConfig.m2584D()) {
                miniAuthActivityM2822a.overridePendingTransition(f2793a.m2587G(), f2793a.m2588H());
            }
        }
    }

    /* renamed from: a */
    public void m2780a(AuthViewConfig authViewConfig) {
        synchronized (C2754d.class) {
            f2794b = authViewConfig;
        }
    }
}
