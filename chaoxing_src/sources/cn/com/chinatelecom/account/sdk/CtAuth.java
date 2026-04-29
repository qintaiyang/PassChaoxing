package cn.com.chinatelecom.account.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.C3230b;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.InterfaceC3236c;
import cn.com.chinatelecom.account.api.InterfaceC3245d;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import cn.com.chinatelecom.account.sdk.p072a.C3265b;
import cn.com.chinatelecom.account.sdk.p072a.C3267d;
import cn.com.chinatelecom.account.sdk.p074ui.PrivacyWebviewActivity;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CtAuth {
    public static final String CT_PRIVACY_TITLE = "服务与隐私协议";

    /* renamed from: a */
    private static final String f4477a = "CtAuth";

    /* renamed from: b */
    private static volatile CtAuth f4478b;

    /* renamed from: c */
    private static boolean f4479c;

    /* renamed from: d */
    private static boolean f4480d;

    /* renamed from: e */
    private InterfaceC3245d f4481e = new InterfaceC3245d() { // from class: cn.com.chinatelecom.account.sdk.CtAuth.2
        @Override // cn.com.chinatelecom.account.api.InterfaceC3245d
        /* renamed from: a */
        public void mo5766a(String str, String str2) {
            if (CtAuth.f4479c) {
                Log.i(str, str2);
            }
        }

        @Override // cn.com.chinatelecom.account.api.InterfaceC3245d
        /* renamed from: a */
        public void mo5767a(String str, String str2, Throwable th2) {
            if (CtAuth.f4479c) {
                Log.w(str, str2);
                if (th2 != null) {
                    th2.printStackTrace();
                }
            }
        }
    };

    public void openAuthActivity(Context context, AuthPageConfig authPageConfig, AuthViewConfig authViewConfig, ResultListener resultListener) {
        String str = f4477a;
        C3225a.m5672a(str, "called openAuthActivity()");
        if (context == null || TextUtils.isEmpty(C3230b.m5693b()) || TextUtils.isEmpty(C3230b.m5694c())) {
            throw new IllegalArgumentException("Please call the init method");
        }
        if (!f4480d) {
            C3225a.m5672a(str, "Please call the requestPreLogin method");
            return;
        }
        if (authPageConfig == null) {
            C3225a.m5672a(str, "The authPageConfig is empty");
            return;
        }
        C3267d.m6067a().m6070a(authPageConfig);
        C3267d.m6067a().m6071a(authViewConfig);
        C3264a.m6044a().m6051a(resultListener);
        C3267d.m6067a().m6069a(context);
    }

    public void openMiniAuthActivity(Context context, AuthPageConfig authPageConfig, AuthViewConfig authViewConfig, ResultListener resultListener) {
        String str = f4477a;
        C3225a.m5672a(str, "called openCenterMiniAuthActivity()");
        if (context == null || TextUtils.isEmpty(C3230b.m5693b()) || TextUtils.isEmpty(C3230b.m5694c())) {
            throw new IllegalArgumentException("Please call the init method");
        }
        if (!f4480d) {
            C3225a.m5672a(str, "Please call the requestPreLogin method");
            return;
        }
        if (authPageConfig == null) {
            C3225a.m5672a(str, "The authPageConfig is empty");
            return;
        }
        C3267d.m6067a().m6070a(authPageConfig);
        C3267d.m6067a().m6071a(authViewConfig);
        C3264a.m6044a().m6051a(resultListener);
        C3267d.m6067a().m6073b(context);
    }

    public void requestPreLogin(CtSetting ctSetting, final ResultListener resultListener) {
        f4480d = true;
        C3225a.m5671a().m5677a(ctSetting, new InterfaceC3236c() { // from class: cn.com.chinatelecom.account.sdk.CtAuth.1
            @Override // cn.com.chinatelecom.account.api.InterfaceC3236c
            /* renamed from: a */
            public void mo5726a(String str) {
                C3264a.m6044a().m6053a(str, resultListener);
                try {
                    C3225a.f4023c.sendBroadcast(new Intent("cn.com.chinatelecom.account.sdk.preAuth.Action"));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
    }

    public static CtAuth getInstance() {
        if (f4478b == null) {
            synchronized (CtAuth.class) {
                try {
                    if (f4478b == null) {
                        f4478b = new CtAuth();
                    }
                } finally {
                }
            }
        }
        return f4478b;
    }

    public void init(Context context, String str, String str2, boolean z11) {
        f4479c = z11;
        C3230b.m5691a();
        C3225a.m5671a().m5675a(context, str, str2, this.f4481e);
    }

    public void openAuthActivity(Context context, AuthPageConfig authPageConfig, ResultListener resultListener) {
        openAuthActivity(context, authPageConfig, null, resultListener);
    }

    public void openMiniAuthActivity(Context context, AuthPageConfig authPageConfig, ResultListener resultListener) {
        openMiniAuthActivity(context, authPageConfig, null, resultListener);
    }

    public void openWebviewActivity(Context context, String str, String str2) {
        try {
            Intent intent = new Intent(context, (Class<?>) PrivacyWebviewActivity.class);
            intent.putExtra("privacyProtocolUrl", str);
            intent.putExtra("privacyProtocolTitle", str2);
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static String getCtPrivacyUrl() {
        return C3265b.m6061b();
    }

    public void finishAuthActivity() {
        C3267d.m6067a().m6075d();
        C3267d.m6068f();
    }

    public void finishMiniAuthActivity() {
        C3267d.m6067a().m6076e();
        C3267d.m6068f();
    }

    public String getOperatorType() {
        return C3225a.m5671a().m5680c();
    }

    public boolean isMobileDataEnabled() {
        return C3225a.m5671a().m5679b();
    }

    public void setDomainName(String str, String str2, String str3) {
        C3225a.m5671a().m5678a(str, str2, str3);
    }
}
