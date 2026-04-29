package com.cmic.gen.sdk.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p271a.C25199a;
import com.cmic.gen.sdk.p271a.C25201c;
import com.cmic.gen.sdk.p272b.C25212a;
import com.cmic.gen.sdk.p278d.C25239b;
import com.cmic.gen.sdk.p278d.C25241d;
import com.cmic.gen.sdk.p279e.C25243b;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25247f;
import com.cmic.gen.sdk.p279e.C25250i;
import com.cmic.gen.sdk.p279e.C25252k;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25255n;
import com.cmic.gen.sdk.p279e.C25256o;
import com.cmic.gen.sdk.p279e.C25257p;
import com.cmic.gen.sdk.p279e.C25259r;
import com.cmic.gen.sdk.p279e.C25260s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.tencent.open.SocialConstants;
import io.noties.markwon.image.C34306j;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.auth.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25209c {
    public static final String SDK_VERSION = "quick_login_android_5.9.11";

    /* renamed from: f */
    @SuppressLint({"StaticFieldLeak"})
    private static C25209c f95720f;

    /* renamed from: a */
    protected final C25207a f95721a;

    /* renamed from: b */
    protected final Context f95722b;

    /* renamed from: c */
    protected long f95723c;

    /* renamed from: d */
    protected final Handler f95724d;

    /* renamed from: e */
    protected String f95725e;

    /* renamed from: g */
    private final Object f95726g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.cmic.gen.sdk.auth.c$a */
    public class a implements Runnable {

        /* renamed from: b */
        private final C25198a f95754b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C25198a c25198a) {
            this.f95754b = c25198a;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObjectM103010a = C25210d.m103010a("200023", "登录超时");
            C25209c.this.callBackResult(jSONObjectM103010a.optString(AbstractC30272b.JSON_ERRORCODE, "200023"), jSONObjectM103010a.optString(SocialConstants.PARAM_APP_DESC, "登录超时"), this.f95754b, jSONObjectM103010a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C25209c(Context context) {
        this.f95723c = 8000L;
        this.f95726g = new Object();
        Context applicationContext = context.getApplicationContext();
        this.f95722b = applicationContext;
        this.f95724d = new Handler(applicationContext.getMainLooper());
        this.f95721a = C25207a.m102994a(applicationContext);
        C25260s.m103270a(applicationContext);
        C25253l.m103234a(applicationContext);
        C25252k.m103224a(applicationContext);
        C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.auth.c.1
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                String strM103239b = C25253l.m103239b("AID", "");
                C25244c.m103188b("AuthnHelperCore", "aid = " + strM103239b);
                if (TextUtils.isEmpty(strM103239b)) {
                    C25209c.this.m103003a();
                }
                if (C25243b.m103179a(C25209c.this.f95722b, true)) {
                    C25244c.m103188b("AuthnHelperCore", "生成androidkeystore成功");
                } else {
                    C25244c.m103188b("AuthnHelperCore", "生成androidkeystore失败");
                }
            }
        });
    }

    public static C25209c getInstance(Context context) {
        if (f95720f == null) {
            synchronized (C25209c.class) {
                try {
                    if (f95720f == null) {
                        f95720f = new C25209c(context);
                    }
                } finally {
                }
            }
        }
        return f95720f;
    }

    public void delScrip() {
        try {
            C25250i.m103210a(true, true);
            C25244c.m103188b("AuthnHelperCore", "删除scrip");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m103003a() {
        String str = C34306j.f129810a + C25259r.m103264b();
        C25244c.m103188b("AuthnHelperCore", "generate aid = " + str);
        C25253l.m103236a("AID", str);
    }

    public void callBackResult(String str, String str2, C25198a c25198a, JSONObject jSONObject) {
        try {
            String strM102907b = c25198a.m102907b("traceId");
            final int iM102904b = c25198a.m102904b("SDKRequestCode", -1);
            if (C25247f.m103195a(strM102907b)) {
                return;
            }
            synchronized (this) {
                try {
                    final GenTokenListener genTokenListenerM103197c = C25247f.m103197c(strM102907b);
                    if (jSONObject == null || !jSONObject.optBoolean("keepListener", false)) {
                        C25247f.m103196b(strM102907b);
                    }
                    if (genTokenListenerM103197c == null) {
                        return;
                    }
                    c25198a.m102899a("systemEndTime", SystemClock.elapsedRealtime());
                    c25198a.m102900a("endtime", C25257p.m103258a());
                    int iM102910c = c25198a.m102910c("logintype");
                    if (jSONObject == null) {
                        jSONObject = C25210d.m103010a(str, str2);
                    }
                    final JSONObject jSONObjectM103009a = iM102910c == 3 ? C25210d.m103009a(str, c25198a, jSONObject) : C25210d.m103011a(str, str2, c25198a, jSONObject);
                    jSONObjectM103009a.put("traceId", strM102907b);
                    jSONObjectM103009a.put("scripExpiresIn", String.valueOf(C25250i.m103205a()));
                    this.f95724d.post(new Runnable() { // from class: com.cmic.gen.sdk.auth.c.6
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            genTokenListenerM103197c.onGetTokenComplete(iM102904b, jSONObjectM103009a);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    C25201c.m102970a(this.f95722b).m102974a(c25198a);
                    if (c25198a.m102906b().m102932j() || C25259r.m103262a(c25198a.m102906b())) {
                        return;
                    }
                    m103004a(this.f95722b, str, c25198a);
                } finally {
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public JSONObject getNetworkType(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                boolean zM103250a = C25255n.m103250a(this.f95722b);
                C25212a.m103013a().m103016a(context, zM103250a);
                String strM103225a = C25252k.m103222a().m103225a(null, zM103250a);
                int iM103248a = C25255n.m103248a(context, zM103250a, new C25198a(1));
                jSONObject.put("operatortype", strM103225a);
                jSONObject.put("networktype", iM103248a + "");
                C25244c.m103188b("AuthnHelperCore", "网络类型: " + iM103248a);
                C25244c.m103188b("AuthnHelperCore", "运营商类型: " + strM103225a);
                return jSONObject;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return jSONObject;
            }
        } catch (Exception unused) {
            jSONObject.put("errorDes", "发生未知错误");
            return jSONObject;
        }
    }

    public void setOverTime(long j11) {
        this.f95723c = j11;
    }

    public static void setDebugMode(boolean z11) {
        C25244c.m103187a(z11);
    }

    public void getPhoneInfo(final String str, final String str2, final GenTokenListener genTokenListener) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.c.4
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (C25209c.this.m103007a(c25198aM103006a, str, str2, "preGetMobile", 3, genTokenListener)) {
                    C25209c.this.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    public void loginAuth(final String str, final String str2, final GenTokenListener genTokenListener) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.c.2
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (C25209c.this.m103007a(c25198aM103006a, str, str2, "loginAuth", 1, genTokenListener)) {
                    C25209c.this.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    public void mobileAuth(final String str, final String str2, final GenTokenListener genTokenListener) {
        final C25198a c25198aM103006a = m103006a(genTokenListener);
        C25256o.m103256a(new C25256o.a(this.f95722b, c25198aM103006a) { // from class: com.cmic.gen.sdk.auth.c.3
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if (C25209c.this.m103007a(c25198aM103006a, str, str2, "mobileAuth", 0, genTokenListener)) {
                    C25209c.this.mo102992a(c25198aM103006a);
                }
            }
        });
    }

    /* renamed from: a */
    public C25198a m103006a(GenTokenListener genTokenListener) {
        C25198a c25198a = new C25198a(64);
        String strM103266c = C25259r.m103266c();
        c25198a.m102897a(new C25239b());
        c25198a.m102900a("traceId", strM103266c);
        C25244c.m103186a("traceId", strM103266c);
        if (genTokenListener != null) {
            C25247f.m103194a(strM103266c, genTokenListener);
        }
        return c25198a;
    }

    public static C25209c getInstance(Context context, String str) {
        if (f95720f == null) {
            synchronized (C25209c.class) {
                try {
                    if (f95720f == null) {
                        f95720f = new C25209c(context, str);
                    }
                } finally {
                }
            }
        }
        return f95720f;
    }

    private C25209c(Context context, String str) {
        this(context);
        this.f95725e = str;
    }

    /* renamed from: a */
    public void mo102992a(C25198a c25198a) {
        final a aVar = new a(c25198a);
        this.f95724d.postDelayed(aVar, this.f95723c);
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100003");
        c25198a.m102900a("methodCostTime", c25198a.m102907b("methodCostTime") + "," + (System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        this.f95721a.m103001a(c25198a, new InterfaceC25208b() { // from class: com.cmic.gen.sdk.auth.c.5
            @Override // com.cmic.gen.sdk.auth.InterfaceC25208b
            /* renamed from: a */
            public void mo102993a(String str, String str2, C25198a c25198a2, JSONObject jSONObject) {
                C25209c.this.f95724d.removeCallbacks(aVar);
                C25209c.this.callBackResult(str, str2, c25198a2, jSONObject);
            }
        });
    }

    /* renamed from: a */
    public boolean m103007a(C25198a c25198a, String str, String str2, String str3, int i11, GenTokenListener genTokenListener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zM103212a;
        C25199a c25199aM102973a = C25201c.m102970a(this.f95722b).m102973a();
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100002");
        c25198a.m102900a("methodCostTime", String.valueOf(System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        c25198a.m102896a(c25199aM102973a);
        c25198a.m102901a("use2048PublicKey", "rsa2048".equals(this.f95725e));
        c25198a.m102899a("systemStartTime", SystemClock.elapsedRealtime());
        c25198a.m102900a("starttime", C25257p.m103258a());
        c25198a.m102900a("loginMethod", str3);
        c25198a.m102900a("appkey", str2);
        c25198a.m102900a("appid", str);
        c25198a.m102900a("timeOut", String.valueOf(this.f95723c));
        boolean zM103250a = C25255n.m103250a(this.f95722b);
        C25212a.m103013a().m103016a(this.f95722b, zM103250a);
        String strM103227b = C25252k.m103222a().m103227b();
        String strM103226a = C25252k.m103222a().m103226a(zM103250a);
        String strM103225a = C25252k.m103222a().m103225a(strM103226a, zM103250a);
        c25198a.m102900a("operator", strM103226a);
        c25198a.m102900a("operatortype", strM103225a);
        c25198a.m102898a("logintype", i11);
        C25244c.m103188b("AuthnHelperCore", "subId = " + strM103227b);
        if (!TextUtils.isEmpty(strM103227b)) {
            C25244c.m103186a("AuthnHelperCore", "使用subId作为缓存key = " + strM103227b);
            c25198a.m102900a("scripType", "subid");
            c25198a.m102900a("scripKey", strM103227b);
        } else if (!TextUtils.isEmpty(strM103226a)) {
            C25244c.m103186a("AuthnHelperCore", "使用operator作为缓存key = " + strM103226a);
            c25198a.m102900a("scripType", "operator");
            c25198a.m102900a("scripKey", strM103226a);
        }
        int iM103248a = C25255n.m103248a(this.f95722b, zM103250a, c25198a);
        c25198a.m102898a("networktype", iM103248a);
        if (!zM103250a) {
            c25198a.m102900a("authType", String.valueOf(0));
            callBackResult("200010", "无法识别sim卡或没有sim卡", c25198a, null);
            return false;
        }
        if (genTokenListener == null) {
            callBackResult("102203", "listener不能为空", c25198a, null);
            return false;
        }
        if (c25199aM102973a.m102929g()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", c25198a, null);
            return false;
        }
        if (TextUtils.isEmpty(str == null ? "" : str.trim())) {
            callBackResult("102203", "appId 不能为空", c25198a, null);
            return false;
        }
        if (TextUtils.isEmpty(str2 == null ? "" : str2.trim())) {
            callBackResult("102203", "appkey不能为空", c25198a, null);
            return false;
        }
        if (iM103248a == 0) {
            callBackResult("102101", "未检测到网络", c25198a, null);
            return false;
        }
        if ("2".equals(strM103225a) && c25199aM102973a.m102928f()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", c25198a, null);
            return false;
        }
        if ("3".equals(strM103225a) && c25199aM102973a.m102927e()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", c25198a, null);
            return false;
        }
        synchronized (this.f95726g) {
            try {
                zM103212a = C25250i.m103212a(c25198a);
                if (zM103212a) {
                    c25198a.m102900a("securityphone", C25250i.m103214b(this.f95722b));
                    if (3 != i11) {
                        String strM103206a = C25250i.m103206a(this.f95722b);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("解密phoneScript ");
                        sb2.append(!TextUtils.isEmpty(strM103206a));
                        C25244c.m103188b("AuthnHelperCore", sb2.toString());
                        if (TextUtils.isEmpty(strM103206a)) {
                            zM103212a = false;
                        } else {
                            c25198a.m102900a("phonescrip", strM103206a);
                        }
                        C25250i.m103210a(true, false);
                    }
                }
                c25198a.m102901a("isCacheScrip", zM103212a);
                C25244c.m103188b("AuthnHelperCore", "isCachePhoneScrip = " + zM103212a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (iM103248a != 2 || zM103212a) {
            return true;
        }
        callBackResult("102103", "无数据网络", c25198a, null);
        return false;
    }

    /* renamed from: a */
    private void m103004a(final Context context, final String str, final C25198a c25198a) {
        C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.auth.c.7
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                if ("200023".equals(str)) {
                    SystemClock.sleep(8000L);
                }
                new C25241d().m103172a(context, str, c25198a);
            }
        });
    }
}
