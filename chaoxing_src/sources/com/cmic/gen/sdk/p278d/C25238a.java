package com.cmic.gen.sdk.p278d;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p279e.C25248g;
import com.cmic.gen.sdk.p279e.C25255n;
import com.cmic.gen.sdk.p279e.C25256o;
import com.cmic.gen.sdk.p279e.C25257p;
import com.cmic.gen.sdk.view.C25284a;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25238a {

    /* renamed from: a */
    private static a<String, String> f95886a = new a<>();

    /* renamed from: a */
    public static void m103137a() {
        String strValueOf = String.valueOf(0);
        f95886a.put("authPageIn", strValueOf);
        f95886a.put("authPageOut", strValueOf);
        f95886a.put("authClickFailed", strValueOf);
        f95886a.put("authClickSuccess", strValueOf);
        f95886a.put("timeOnAuthPage", strValueOf);
        f95886a.put("PrivacyNotSelectedToast", strValueOf);
        f95886a.put("PrivacyNotSelectedPopup", strValueOf);
        f95886a.put("PrivacyNotSelectedCustom", strValueOf);
        f95886a.put("PrivacyNotSelectedShake", strValueOf);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.d.a$a */
    public static class a<K, V> extends HashMap<K, V> {
        private a() {
        }

        /* renamed from: a */
        public V m103141a(Object obj, V v11) {
            if (containsKey(obj) && get(obj) != null) {
                return get(obj);
            }
            return v11;
        }
    }

    /* renamed from: a */
    public static void m103139a(String str) {
        try {
            String str2 = f95886a.get(str);
            f95886a.put(str, String.valueOf((!TextUtils.isEmpty(str2) ? Integer.parseInt(str2) : 0) + 1));
            f95886a.put(str + "Time", C25257p.m103258a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m103140a(String str, String str2) {
        f95886a.put(str, str2);
    }

    /* renamed from: a */
    public static void m103138a(Context context, final C25198a c25198a) {
        try {
            if (c25198a.m102906b().m102932j()) {
                return;
            }
            C25284a c25284a = new C25284a();
            String strValueOf = String.valueOf(0);
            c25284a.m103430j(!f95886a.m103141a("authPageIn", strValueOf).equals(strValueOf) ? f95886a.get("authPageIn") : null);
            c25284a.m103431k(!f95886a.m103141a("authPageOut", strValueOf).equals(strValueOf) ? f95886a.get("authPageOut") : null);
            c25284a.m103423c(!f95886a.m103141a("authClickSuccess", strValueOf).equals(strValueOf) ? f95886a.get("authClickSuccess") : null);
            c25284a.m103422b(!f95886a.m103141a("authClickFailed", strValueOf).equals(strValueOf) ? f95886a.get("authClickFailed") : null);
            c25284a.m103424d(!f95886a.m103141a("timeOnAuthPage", strValueOf).equals(strValueOf) ? f95886a.get("timeOnAuthPage") : null);
            c25284a.m103425e(!f95886a.m103141a("PrivacyNotSelectedToast", strValueOf).equals(strValueOf) ? f95886a.get("PrivacyNotSelectedToast") : null);
            c25284a.m103426f(!f95886a.m103141a("PrivacyNotSelectedPopup", strValueOf).equals(strValueOf) ? f95886a.get("PrivacyNotSelectedPopup") : null);
            c25284a.m103427g(!f95886a.m103141a("PrivacyNotSelectedShake", strValueOf).equals(strValueOf) ? f95886a.get("PrivacyNotSelectedShake") : null);
            c25284a.m103428h(f95886a.m103141a("PrivacyNotSelectedCustom", strValueOf).equals(strValueOf) ? null : f95886a.get("PrivacyNotSelectedCustom"));
            c25284a.m103421a(f95886a.m103141a("authPrivacyState", strValueOf));
            c25284a.m103429i(c25198a.m102907b("displayLogo"));
            JSONObject jSONObjectM103420a = c25284a.m103420a();
            final C25240c c25240c = new C25240c();
            c25240c.m103144b(c25198a.m102908b("appid", ""));
            c25240c.m103160r(c25198a.m102907b("traceId"));
            c25240c.m103144b(c25198a.m102907b("appid"));
            c25240c.m103151i(C25248g.m103199a(context));
            c25240c.m103152j(C25248g.m103200b(context));
            c25240c.m103153k(c25198a.m102907b("timeOut"));
            c25240c.m103161s(f95886a.m103141a("authPageInTime", ""));
            c25240c.m103162t(f95886a.m103141a("authPageOutTime", ""));
            c25240c.m103163u("eventTracking5");
            c25240c.m103156n(c25198a.m102908b("operatortype", ""));
            c25240c.m103164v(c25198a.m102904b("networktype", 0) + "");
            c25240c.m103147e(C25255n.m103249a());
            c25240c.m103157o(C25255n.m103252b());
            c25240c.m103158p(C25255n.m103253c());
            c25240c.m103155m(c25198a.m102907b("simCardNum"));
            c25240c.m103168a(jSONObjectM103420a);
            c25240c.m103145c(c25198a.m102908b("imsiState", "0"));
            c25240c.m103154l((System.currentTimeMillis() - c25198a.m102905b("methodTimes", 0L)) + "");
            C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.d.a.1
                @Override // com.cmic.gen.sdk.p279e.C25256o.a
                /* renamed from: a */
                public void mo102968a() {
                    new C25241d().m103173a(c25240c.mo103066b(), c25198a);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
