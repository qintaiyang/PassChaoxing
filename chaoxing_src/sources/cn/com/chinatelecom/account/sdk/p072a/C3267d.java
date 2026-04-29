package cn.com.chinatelecom.account.sdk.p072a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.com.chinatelecom.account.api.C3230b;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.p074ui.AuthActivity;
import cn.com.chinatelecom.account.sdk.p074ui.MiniAuthActivity;

/* renamed from: cn.com.chinatelecom.account.sdk.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3267d {

    /* renamed from: a */
    private static AuthPageConfig f4494a;

    /* renamed from: b */
    private static AuthViewConfig f4495b;

    /* renamed from: c */
    private static volatile C3267d f4496c;

    /* renamed from: a */
    public static C3267d m6067a() {
        if (f4496c == null) {
            synchronized (C3267d.class) {
                try {
                    if (f4496c == null) {
                        f4496c = new C3267d();
                    }
                } finally {
                }
            }
        }
        return f4496c;
    }

    /* renamed from: b */
    public AuthPageConfig m6072b() {
        AuthPageConfig authPageConfig;
        synchronized (C3267d.class) {
            authPageConfig = f4494a;
        }
        return authPageConfig;
    }

    /* renamed from: f */
    public static synchronized void m6068f() {
        f4494a = null;
        f4495b = null;
    }

    /* renamed from: a */
    public void m6069a(Context context) {
        if (C3230b.m5692a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.AuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f4494a;
        if (authPageConfig != null && authPageConfig.m5874C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f4494a.m5876E(), f4494a.m5877F());
        }
    }

    /* renamed from: b */
    public void m6073b(Context context) {
        if (C3230b.m5692a(context)) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity");
        context.startActivity(intent);
        AuthPageConfig authPageConfig = f4494a;
        if (authPageConfig != null && authPageConfig.m5874C() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(f4494a.m5876E(), f4494a.m5877F());
        }
    }

    /* renamed from: c */
    public AuthViewConfig m6074c() {
        AuthViewConfig authViewConfig;
        synchronized (C3267d.class) {
            authViewConfig = f4495b;
        }
        return authViewConfig;
    }

    /* renamed from: a */
    public void m6070a(AuthPageConfig authPageConfig) {
        synchronized (C3267d.class) {
            f4494a = authPageConfig;
        }
    }

    /* renamed from: d */
    public void m6075d() {
        AuthActivity authActivityM6106a = AuthActivity.m6106a();
        if (authActivityM6106a != null) {
            authActivityM6106a.m6112d();
            AuthPageConfig authPageConfig = f4494a;
            if (authPageConfig != null && authPageConfig.m5875D()) {
                authActivityM6106a.overridePendingTransition(f4494a.m5878G(), f4494a.m5879H());
            }
        }
    }

    /* renamed from: e */
    public void m6076e() {
        MiniAuthActivity miniAuthActivityM6113a = MiniAuthActivity.m6113a();
        if (miniAuthActivityM6113a != null) {
            miniAuthActivityM6113a.m6118d();
            AuthPageConfig authPageConfig = f4494a;
            if (authPageConfig != null && authPageConfig.m5875D()) {
                miniAuthActivityM6113a.overridePendingTransition(f4494a.m5878G(), f4494a.m5879H());
            }
        }
    }

    /* renamed from: a */
    public void m6071a(AuthViewConfig authViewConfig) {
        synchronized (C3267d.class) {
            f4495b = authViewConfig;
        }
    }
}
