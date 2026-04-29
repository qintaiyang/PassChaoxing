package com.cmic.gen.sdk.auth;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25247f;
import com.cmic.gen.sdk.p279e.C25250i;
import com.cmic.gen.sdk.p279e.C25256o;
import com.cmic.gen.sdk.view.C25285b;
import com.cmic.gen.sdk.view.GenAuthThemeConfig;
import com.cmic.gen.sdk.view.GenLoginPageInListener;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GenAuthnHelper extends C25209c {

    /* renamed from: f */
    private static GenAuthnHelper f95691f;

    /* renamed from: g */
    private GenAuthThemeConfig f95692g;

    /* renamed from: h */
    private GenLoginPageInListener f95693h;

    private GenAuthnHelper(Context context) {
        super(context);
        this.f95693h = null;
    }

    public static GenAuthnHelper getInstance(Context context) {
        if (f95691f == null) {
            synchronized (GenAuthnHelper.class) {
                try {
                    if (f95691f == null) {
                        f95691f = new GenAuthnHelper(context);
                    }
                } finally {
                }
            }
        }
        return f95691f;
    }

    public void deleteAuthThemeConfig() {
        this.f95692g = null;
    }

    @Override // com.cmic.gen.sdk.auth.C25209c
    public void getPhoneInfo(String str, String str2, GenTokenListener genTokenListener) {
        getPhoneInfo(str, str2, genTokenListener, -1);
    }

    @Override // com.cmic.gen.sdk.auth.C25209c
    public void loginAuth(String str, String str2, GenTokenListener genTokenListener) {
        loginAuth(str, str2, genTokenListener, -1);
    }

    @Override // com.cmic.gen.sdk.auth.C25209c
    public void mobileAuth(String str, String str2, GenTokenListener genTokenListener) {
        mobileAuth(str, str2, genTokenListener, -1);
    }

    /* renamed from: b */
    private void m102990b(C25198a c25198a) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuffer stringBuffer = new StringBuffer();
        int iMin = Math.min(stackTrace.length, 5);
        for (int i11 = 0; i11 < iMin; i11++) {
            stringBuffer.append(stackTrace[i11].toString());
            stringBuffer.append("\n");
        }
        c25198a.m102900a("pathOfCallingMethod", stringBuffer.toString());
    }

    public GenAuthThemeConfig getAuthThemeConfig() {
        if (this.f95692g == null) {
            this.f95692g = new GenAuthThemeConfig.Builder().build();
        }
        return this.f95692g;
    }

    public long getOverTime() {
        return this.f95723c;
    }

    public void getPhoneInfo(final String str, final String str2, final GenTokenListener genTokenListener, int i11) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        c25198aM103006a.m102898a("SDKRequestCode", i11);
        c25198aM103006a.m102900a("methodChain", "100001");
        c25198aM103006a.m102899a("methodCostTimePre", System.currentTimeMillis());
        m102990b(c25198aM103006a);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.GenAuthnHelper.1
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (GenAuthnHelper.this.m103007a(c25198aM103006a, str, str2, "preGetMobile", 3, genTokenListener)) {
                    GenAuthnHelper.super.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    public void loginAuth(final String str, final String str2, final GenTokenListener genTokenListener, int i11) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        c25198aM103006a.m102898a("SDKRequestCode", i11);
        c25198aM103006a.m102900a("methodChain", "100001");
        c25198aM103006a.m102899a("methodCostTimePre", System.currentTimeMillis());
        c25198aM103006a.m102900a("displayLogo", this.f95692g.isDisplayLogo() ? "1" : "0");
        m102990b(c25198aM103006a);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.GenAuthnHelper.2
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (GenAuthnHelper.this.m103007a(c25198aM103006a, str, str2, "loginAuth", 3, genTokenListener)) {
                    String strM103206a = C25250i.m103206a(GenAuthnHelper.this.f95722b);
                    if (!TextUtils.isEmpty(strM103206a)) {
                        c25198aM103006a.m102900a("phonescrip", strM103206a);
                    }
                    GenAuthnHelper.this.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    public void loginPageInCallBack(String str) {
        GenLoginPageInListener genLoginPageInListener = this.f95693h;
        if (genLoginPageInListener != null) {
            genLoginPageInListener.onLoginPageInComplete(str);
        }
    }

    public void mobileAuth(final String str, final String str2, final GenTokenListener genTokenListener, int i11) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        c25198aM103006a.m102898a("SDKRequestCode", i11);
        c25198aM103006a.m102900a("methodChain", "100001");
        c25198aM103006a.m102899a("methodCostTimePre", System.currentTimeMillis());
        m102990b(c25198aM103006a);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.GenAuthnHelper.3
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (GenAuthnHelper.this.m103007a(c25198aM103006a, str, str2, "mobileAuth", 0, genTokenListener)) {
                    GenAuthnHelper.super.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    public void setAuthThemeConfig(GenAuthThemeConfig genAuthThemeConfig) {
        this.f95692g = genAuthThemeConfig;
    }

    public void setPageInListener(GenLoginPageInListener genLoginPageInListener) {
        this.f95693h = genLoginPageInListener;
    }

    private GenAuthnHelper(Context context, String str) {
        super(context);
        this.f95693h = null;
        this.f95725e = str;
    }

    @Override // com.cmic.gen.sdk.auth.C25209c
    /* renamed from: a */
    public void mo102992a(C25198a c25198a) {
        final C25209c.a aVar = new C25209c.a(c25198a);
        this.f95724d.postDelayed(aVar, this.f95723c);
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100003");
        c25198a.m102900a("methodCostTime", c25198a.m102907b("methodCostTime") + "," + (System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        this.f95721a.m103001a(c25198a, new InterfaceC25208b() { // from class: com.cmic.gen.sdk.auth.GenAuthnHelper.4
            @Override // com.cmic.gen.sdk.auth.InterfaceC25208b
            /* renamed from: a */
            public void mo102993a(String str, String str2, C25198a c25198a2, JSONObject jSONObject) {
                C25244c.m103188b("onBusinessComplete", "onBusinessComplete");
                GenAuthnHelper.this.f95724d.removeCallbacks(aVar);
                if (!"103000".equals(str) || C25247f.m103195a(c25198a2.m102907b("traceId"))) {
                    GenAuthnHelper.this.callBackResult(str, str2, c25198a2, jSONObject);
                } else {
                    GenAuthnHelper.m102989b(GenAuthnHelper.this.f95722b, c25198a2);
                }
            }
        });
    }

    public void quitAuthActivity() {
        try {
            if (C25285b.m103432a().m103434b() != null) {
                C25285b.m103432a().f96219a = 0;
                C25285b.m103432a().m103434b().mo103413a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C25244c.m103186a("AuthnHelper", "关闭授权页失败");
        }
    }

    public static GenAuthnHelper getInstance(Context context, String str) {
        if (f95691f == null) {
            synchronized (GenAuthnHelper.class) {
                try {
                    if (f95691f == null) {
                        f95691f = new GenAuthnHelper(context, str);
                    }
                } finally {
                }
            }
        }
        return f95691f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m102989b(Context context, C25198a c25198a) {
        String strM102907b = c25198a.m102907b("traceId");
        Intent intent = new Intent();
        intent.putExtra("traceId", strM102907b);
        C25247f.m103193a(c25198a.m102907b("traceId"), c25198a);
        intent.setClassName(context, "com.cmic.gen.sdk.view.GenLoginAuthActivity");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
