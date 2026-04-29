package cn.com.chinatelecom.account.sdk.p072a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.widget.TextView;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.C3230b;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import cn.com.chinatelecom.account.sdk.PrivacyAgreementConfig;
import cn.com.chinatelecom.account.sdk.ResultListener;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.sdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3264a {

    /* renamed from: a */
    private static final String f4485a = "a";

    /* renamed from: b */
    private static C3268e f4486b;

    /* renamed from: c */
    private static C3268e f4487c;

    /* renamed from: d */
    private static volatile C3264a f4488d;

    /* renamed from: e */
    private ResultListener f4489e;

    /* renamed from: f */
    private Context f4490f;

    /* renamed from: g */
    private String f4491g = "";

    /* renamed from: h */
    private boolean f4492h = false;

    /* renamed from: a */
    public Point m6046a(Activity activity) {
        Point point = new Point();
        try {
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            return point;
        } catch (Exception e11) {
            e11.printStackTrace();
            return point;
        }
    }

    /* renamed from: b */
    public String m6054b(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM6045g = m6045g();
        return (!strM6045g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileUrl)) ? (!strM6045g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomUrl)) ? C3265b.m6061b() : privacyAgreementConfig.chinaUnicomUrl : privacyAgreementConfig.chinaMobileUrl;
    }

    /* renamed from: a */
    public static C3264a m6044a() {
        if (f4488d == null) {
            synchronized (C3264a.class) {
                try {
                    if (f4488d == null) {
                        f4488d = new C3264a();
                    }
                } finally {
                }
            }
        }
        return f4488d;
    }

    /* renamed from: g */
    private String m6045g() {
        synchronized (C3264a.class) {
            try {
                C3268e c3268e = f4486b;
                if (c3268e == null || c3268e.m6081b() == null) {
                    return "CT";
                }
                return f4486b.m6081b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public boolean m6055b() {
        synchronized (C3264a.class) {
            try {
                C3268e c3268e = f4486b;
                if (c3268e == null) {
                    return false;
                }
                return c3268e.m6092g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public String m6056c() {
        synchronized (C3264a.class) {
            try {
                C3268e c3268e = f4486b;
                if (c3268e == null || c3268e.m6083c() == null) {
                    return "以本机号码登录";
                }
                return f4486b.m6083c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m6059f() {
        synchronized (C3264a.class) {
            f4486b = null;
            f4487c = null;
        }
    }

    /* renamed from: a */
    public String m6047a(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM6045g = m6045g();
        return (!strM6045g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileTitle)) ? (!strM6045g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomTitle)) ? C3265b.m6060a() : privacyAgreementConfig.chinaUnicomTitle : privacyAgreementConfig.chinaMobileTitle;
    }

    /* renamed from: d */
    public String m6057d() {
        String strM6045g = m6045g();
        if (strM6045g.equals("CM")) {
            return C3265b.m6063d();
        }
        if (strM6045g.equals("CU")) {
            return C3265b.m6064e();
        }
        return C3265b.m6062c();
    }

    /* renamed from: e */
    public boolean m6058e() {
        String strM6045g = m6045g();
        if (strM6045g != null && strM6045g.equals("CM")) {
            return true;
        }
        if (strM6045g != null && strM6045g.equals("CU")) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m6048a(Context context) {
        C3268e c3268e = f4486b;
        if (c3268e == null || c3268e.m6087e() == null) {
            m6052a(C3255j.m5867g());
            return;
        }
        try {
            m6052a(C3266c.m6066a(f4486b.m6087e(), C3230b.m5689a(context, f4486b.m6085d()).toLowerCase()));
        } catch (Throwable th2) {
            m6052a(C3255j.m5868h());
            C3225a.m5673a(f4485a, "login exception ", th2);
            C3251f.m5821a(this.f4491g).m5820g("login exception : " + th2.getMessage()).m5812b(C3252g.m5841f(context));
        }
        m6059f();
    }

    /* renamed from: a */
    public void m6049a(Context context, String str, TextView textView) {
        try {
            C3268e c3268eM6065a = C3266c.m6065a(str);
            f4487c = c3268eM6065a;
            m6052a(c3268eM6065a.m6077a() == 0 ? C3266c.m6066a(f4487c.m6087e(), C3230b.m5689a(context, f4487c.m6085d()).toLowerCase()) : !TextUtils.isEmpty(f4487c.m6087e()) ? f4487c.m6087e() : C3255j.m5868h());
        } catch (Throwable th2) {
            m6052a(C3255j.m5868h());
            C3225a.m5673a(f4485a, "login  exception 2", th2);
            C3251f.m5821a(this.f4491g).m5820g("login exception 2 : " + th2.getMessage());
        }
        m6059f();
    }

    /* renamed from: a */
    public void m6050a(Context context, boolean z11, String str) {
        this.f4490f = context.getApplicationContext();
        this.f4492h = z11;
        this.f4491g = str;
    }

    /* renamed from: a */
    public synchronized void m6051a(ResultListener resultListener) {
        this.f4489e = resultListener;
    }

    /* renamed from: a */
    public synchronized void m6052a(String str) {
        if (this.f4492h) {
            return;
        }
        if (this.f4489e != null) {
            try {
                C3225a.m5672a(f4485a, str);
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("reqId", this.f4491g);
                this.f4489e.onResult(jSONObject.toString());
                this.f4492h = true;
                this.f4489e = null;
                C3251f.m5821a(this.f4491g).m5819f(C3252g.f4182d).m5812b(C3252g.m5841f(this.f4490f));
                C3251f.m5827b(this.f4491g, jSONObject, "");
                C3251f.m5828c(this.f4491g);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m6053a(String str, ResultListener resultListener) {
        if (resultListener != null) {
            C3268e c3268eM6065a = C3266c.m6065a(str);
            f4486b = c3268eM6065a;
            resultListener.onResult(c3268eM6065a.m6089f());
        }
    }
}
