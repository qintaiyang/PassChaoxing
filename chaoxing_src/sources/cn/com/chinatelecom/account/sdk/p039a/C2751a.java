package cn.com.chinatelecom.account.sdk.p039a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.widget.TextView;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.C2717b;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import cn.com.chinatelecom.account.sdk.PrivacyAgreementConfig;
import cn.com.chinatelecom.account.sdk.ResultListener;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.sdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2751a {

    /* renamed from: a */
    private static final String f2784a = "a";

    /* renamed from: b */
    private static C2755e f2785b;

    /* renamed from: c */
    private static C2755e f2786c;

    /* renamed from: d */
    private static volatile C2751a f2787d;

    /* renamed from: e */
    private ResultListener f2788e;

    /* renamed from: f */
    private Context f2789f;

    /* renamed from: g */
    private String f2790g = "";

    /* renamed from: h */
    private boolean f2791h = false;

    /* renamed from: a */
    public Point m2755a(Activity activity) {
        Point point = new Point();
        try {
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            return point;
        } catch (Exception e10) {
            e10.printStackTrace();
            return point;
        }
    }

    /* renamed from: b */
    public String m2763b(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM2754g = m2754g();
        return (!strM2754g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileUrl)) ? (!strM2754g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomUrl)) ? C2752b.m2770b() : privacyAgreementConfig.chinaUnicomUrl : privacyAgreementConfig.chinaMobileUrl;
    }

    /* renamed from: a */
    public static C2751a m2753a() {
        if (f2787d == null) {
            synchronized (C2751a.class) {
                try {
                    if (f2787d == null) {
                        f2787d = new C2751a();
                    }
                } finally {
                }
            }
        }
        return f2787d;
    }

    /* renamed from: g */
    private String m2754g() {
        synchronized (C2751a.class) {
            try {
                C2755e c2755e = f2785b;
                if (c2755e == null || c2755e.m2790b() == null) {
                    return "CT";
                }
                return f2785b.m2790b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public boolean m2764b() {
        synchronized (C2751a.class) {
            try {
                C2755e c2755e = f2785b;
                if (c2755e == null) {
                    return false;
                }
                return c2755e.m2801g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public String m2765c() {
        synchronized (C2751a.class) {
            try {
                C2755e c2755e = f2785b;
                if (c2755e == null || c2755e.m2792c() == null) {
                    return "以本机号码登录";
                }
                return f2785b.m2792c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public void m2768f() {
        synchronized (C2751a.class) {
            f2785b = null;
            f2786c = null;
        }
    }

    /* renamed from: a */
    public String m2756a(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM2754g = m2754g();
        return (!strM2754g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileTitle)) ? (!strM2754g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomTitle)) ? C2752b.m2769a() : privacyAgreementConfig.chinaUnicomTitle : privacyAgreementConfig.chinaMobileTitle;
    }

    /* renamed from: d */
    public String m2766d() {
        String strM2754g = m2754g();
        if (strM2754g.equals("CM")) {
            return C2752b.m2772d();
        }
        if (strM2754g.equals("CU")) {
            return C2752b.m2773e();
        }
        return C2752b.m2771c();
    }

    /* renamed from: e */
    public boolean m2767e() {
        String strM2754g = m2754g();
        if (strM2754g != null && strM2754g.equals("CM")) {
            return true;
        }
        if (strM2754g != null && strM2754g.equals("CU")) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m2757a(Context context) {
        C2755e c2755e = f2785b;
        if (c2755e == null || c2755e.m2796e() == null) {
            m2761a(C2742j.m2576g());
            return;
        }
        try {
            m2761a(C2753c.m2775a(f2785b.m2796e(), C2717b.m2398a(context, f2785b.m2794d()).toLowerCase()));
        } catch (Throwable th) {
            m2761a(C2742j.m2577h());
            C2712a.m2382a(f2784a, "login exception ", th);
            C2738f.m2530a(this.f2790g).m2529g("login exception : " + th.getMessage()).m2521b(C2739g.m2550f(context));
        }
        m2768f();
    }

    /* renamed from: a */
    public void m2758a(Context context, String str, TextView textView) {
        try {
            C2755e c2755eM2774a = C2753c.m2774a(str);
            f2786c = c2755eM2774a;
            m2761a(c2755eM2774a.m2786a() == 0 ? C2753c.m2775a(f2786c.m2796e(), C2717b.m2398a(context, f2786c.m2794d()).toLowerCase()) : !TextUtils.isEmpty(f2786c.m2796e()) ? f2786c.m2796e() : C2742j.m2577h());
        } catch (Throwable th) {
            m2761a(C2742j.m2577h());
            C2712a.m2382a(f2784a, "login  exception 2", th);
            C2738f.m2530a(this.f2790g).m2529g("login exception 2 : " + th.getMessage());
        }
        m2768f();
    }

    /* renamed from: a */
    public void m2759a(Context context, boolean z9, String str) {
        this.f2789f = context.getApplicationContext();
        this.f2791h = z9;
        this.f2790g = str;
    }

    /* renamed from: a */
    public synchronized void m2760a(ResultListener resultListener) {
        this.f2788e = resultListener;
    }

    /* renamed from: a */
    public synchronized void m2761a(String str) {
        if (this.f2791h) {
            return;
        }
        if (this.f2788e != null) {
            try {
                C2712a.m2381a(f2784a, str);
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("reqId", this.f2790g);
                this.f2788e.onResult(jSONObject.toString());
                this.f2791h = true;
                this.f2788e = null;
                C2738f.m2530a(this.f2790g).m2528f(C2739g.f2481d).m2521b(C2739g.m2550f(this.f2789f));
                C2738f.m2536b(this.f2790g, jSONObject, "");
                C2738f.m2537c(this.f2790g);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m2762a(String str, ResultListener resultListener) {
        if (resultListener != null) {
            C2755e c2755eM2774a = C2753c.m2774a(str);
            f2785b = c2755eM2774a;
            resultListener.onResult(c2755eM2774a.m2798f());
        }
    }
}
