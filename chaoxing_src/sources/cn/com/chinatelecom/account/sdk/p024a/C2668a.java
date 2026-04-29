package cn.com.chinatelecom.account.sdk.p024a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.widget.TextView;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.C2634b;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import cn.com.chinatelecom.account.sdk.PrivacyAgreementConfig;
import cn.com.chinatelecom.account.sdk.ResultListener;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.sdk.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2668a {

    /* renamed from: a */
    private static final String f2542a = "a";

    /* renamed from: b */
    private static C2672e f2543b;

    /* renamed from: c */
    private static C2672e f2544c;

    /* renamed from: d */
    private static volatile C2668a f2545d;

    /* renamed from: e */
    private ResultListener f2546e;

    /* renamed from: f */
    private Context f2547f;

    /* renamed from: g */
    private String f2548g = "";

    /* renamed from: h */
    private boolean f2549h = false;

    /* renamed from: a */
    public Point m2450a(Activity activity) {
        Point point = new Point();
        try {
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            return point;
        } catch (Exception e2) {
            e2.printStackTrace();
            return point;
        }
    }

    /* renamed from: b */
    public String m2458b(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM2449g = m2449g();
        return (!strM2449g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileUrl)) ? (!strM2449g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomUrl)) ? C2669b.m2465b() : privacyAgreementConfig.chinaUnicomUrl : privacyAgreementConfig.chinaMobileUrl;
    }

    /* renamed from: a */
    public static C2668a m2448a() {
        if (f2545d == null) {
            synchronized (C2668a.class) {
                try {
                    if (f2545d == null) {
                        f2545d = new C2668a();
                    }
                } finally {
                }
            }
        }
        return f2545d;
    }

    /* renamed from: g */
    private String m2449g() {
        synchronized (C2668a.class) {
            try {
                C2672e c2672e = f2543b;
                if (c2672e == null || c2672e.m2485b() == null) {
                    return "CT";
                }
                return f2543b.m2485b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public boolean m2459b() {
        synchronized (C2668a.class) {
            try {
                C2672e c2672e = f2543b;
                if (c2672e == null) {
                    return false;
                }
                return c2672e.m2496g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public String m2460c() {
        synchronized (C2668a.class) {
            try {
                C2672e c2672e = f2543b;
                if (c2672e == null || c2672e.m2487c() == null) {
                    return "以本机号码登录";
                }
                return f2543b.m2487c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public void m2463f() {
        synchronized (C2668a.class) {
            f2543b = null;
            f2544c = null;
        }
    }

    /* renamed from: a */
    public String m2451a(PrivacyAgreementConfig privacyAgreementConfig) {
        String strM2449g = m2449g();
        return (!strM2449g.equals("CM") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaMobileTitle)) ? (!strM2449g.equals("CU") || privacyAgreementConfig == null || TextUtils.isEmpty(privacyAgreementConfig.chinaUnicomTitle)) ? C2669b.m2464a() : privacyAgreementConfig.chinaUnicomTitle : privacyAgreementConfig.chinaMobileTitle;
    }

    /* renamed from: d */
    public String m2461d() {
        String strM2449g = m2449g();
        if (strM2449g.equals("CM")) {
            return C2669b.m2467d();
        }
        if (strM2449g.equals("CU")) {
            return C2669b.m2468e();
        }
        return C2669b.m2466c();
    }

    /* renamed from: e */
    public boolean m2462e() {
        String strM2449g = m2449g();
        if (strM2449g != null && strM2449g.equals("CM")) {
            return true;
        }
        if (strM2449g != null && strM2449g.equals("CU")) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m2452a(Context context) {
        C2672e c2672e = f2543b;
        if (c2672e == null || c2672e.m2491e() == null) {
            m2456a(C2659j.m2271g());
            return;
        }
        try {
            m2456a(C2670c.m2470a(f2543b.m2491e(), C2634b.m2093a(context, f2543b.m2489d()).toLowerCase()));
        } catch (Throwable th) {
            m2456a(C2659j.m2272h());
            C2629a.m2077a(f2542a, "login exception ", th);
            C2655f.m2225a(this.f2548g).m2224g("login exception : " + th.getMessage()).m2216b(C2656g.m2245f(context));
        }
        m2463f();
    }

    /* renamed from: a */
    public void m2453a(Context context, String str, TextView textView) {
        try {
            C2672e c2672eM2469a = C2670c.m2469a(str);
            f2544c = c2672eM2469a;
            m2456a(c2672eM2469a.m2481a() == 0 ? C2670c.m2470a(f2544c.m2491e(), C2634b.m2093a(context, f2544c.m2489d()).toLowerCase()) : !TextUtils.isEmpty(f2544c.m2491e()) ? f2544c.m2491e() : C2659j.m2272h());
        } catch (Throwable th) {
            m2456a(C2659j.m2272h());
            C2629a.m2077a(f2542a, "login  exception 2", th);
            C2655f.m2225a(this.f2548g).m2224g("login exception 2 : " + th.getMessage());
        }
        m2463f();
    }

    /* renamed from: a */
    public void m2454a(Context context, boolean z, String str) {
        this.f2547f = context.getApplicationContext();
        this.f2549h = z;
        this.f2548g = str;
    }

    /* renamed from: a */
    public synchronized void m2455a(ResultListener resultListener) {
        this.f2546e = resultListener;
    }

    /* renamed from: a */
    public synchronized void m2456a(String str) {
        if (this.f2549h) {
            return;
        }
        if (this.f2546e != null) {
            try {
                C2629a.m2076a(f2542a, str);
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("reqId", this.f2548g);
                this.f2546e.onResult(jSONObject.toString());
                this.f2549h = true;
                this.f2546e = null;
                C2655f.m2225a(this.f2548g).m2223f(C2656g.f2239d).m2216b(C2656g.m2245f(this.f2547f));
                C2655f.m2231b(this.f2548g, jSONObject, "");
                C2655f.m2232c(this.f2548g);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m2457a(String str, ResultListener resultListener) {
        if (resultListener != null) {
            C2672e c2672eM2469a = C2670c.m2469a(str);
            f2543b = c2672eM2469a;
            resultListener.onResult(c2672eM2469a.m2493f());
        }
    }
}
