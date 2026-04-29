package cn.com.chinatelecom.account.sdk.p039a;

import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.C2717b;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6276i;

/* renamed from: cn.com.chinatelecom.account.sdk.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2753c {

    /* renamed from: a */
    private static final String f2792a = "c";

    /* renamed from: a */
    public static C2755e m2774a(String str) {
        C2755e c2755e = new C2755e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(C6276i.f19320c);
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("ifaaMsg");
            c2755e.m2787a(iOptInt);
            c2755e.m2789a(strOptString);
            c2755e.m2800g(strOptString2);
            jSONObject.remove("ifaaMsg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            if (iOptInt != 0 || jSONObjectOptJSONObject == null) {
                c2755e.m2797e(jSONObject.toString());
            } else {
                long jOptLong = (jSONObjectOptJSONObject.optLong("expiredTime") * 1000) + System.currentTimeMillis();
                c2755e.m2788a(jOptLong);
                c2755e.m2793c(jSONObjectOptJSONObject.optString("number"));
                c2755e.m2791b(jSONObjectOptJSONObject.optString("operatorType"));
                c2755e.m2795d(C2717b.m2399a(jSONObjectOptJSONObject.optString("gwAuth")));
                jSONObjectOptJSONObject.put("expiredTime", jOptLong);
                jSONObjectOptJSONObject.remove("gwAuth");
                jSONObjectOptJSONObject.remove("number");
                jSONObject.put(AbstractC6021e.f18737m, jSONObjectOptJSONObject);
                c2755e.m2797e(jSONObject.toString());
                jSONObject.put(AbstractC6021e.f18737m, jSONObjectOptJSONObject);
            }
            c2755e.m2799f(jSONObject.toString());
            return c2755e;
        } catch (Throwable th) {
            C2712a.m2382a(f2792a, "parse result exception", th);
            return c2755e;
        }
    }

    /* renamed from: a */
    public static String m2775a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt(C6276i.f19320c) == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            jSONObjectOptJSONObject.put("authCode", str2);
            jSONObject.put(AbstractC6021e.f18737m, jSONObjectOptJSONObject);
        }
        return jSONObject.toString();
    }
}
