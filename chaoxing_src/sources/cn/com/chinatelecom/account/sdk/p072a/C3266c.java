package cn.com.chinatelecom.account.sdk.p072a;

import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.C3230b;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.sdk.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3266c {

    /* renamed from: a */
    private static final String f4493a = "c";

    /* renamed from: a */
    public static C3268e m6065a(String str) {
        C3268e c3268e = new C3268e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("ifaaMsg");
            c3268e.m6078a(iOptInt);
            c3268e.m6080a(strOptString);
            c3268e.m6091g(strOptString2);
            jSONObject.remove("ifaaMsg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt != 0 || jSONObjectOptJSONObject == null) {
                c3268e.m6088e(jSONObject.toString());
            } else {
                long jOptLong = (jSONObjectOptJSONObject.optLong("expiredTime") * 1000) + System.currentTimeMillis();
                c3268e.m6079a(jOptLong);
                c3268e.m6084c(jSONObjectOptJSONObject.optString(OPPOHomeBader.f139275e));
                c3268e.m6082b(jSONObjectOptJSONObject.optString("operatorType"));
                c3268e.m6086d(C3230b.m5690a(jSONObjectOptJSONObject.optString("gwAuth")));
                jSONObjectOptJSONObject.put("expiredTime", jOptLong);
                jSONObjectOptJSONObject.remove("gwAuth");
                jSONObjectOptJSONObject.remove(OPPOHomeBader.f139275e);
                jSONObject.put("data", jSONObjectOptJSONObject);
                c3268e.m6088e(jSONObject.toString());
                jSONObject.put("data", jSONObjectOptJSONObject);
            }
            c3268e.m6090f(jSONObject.toString());
            return c3268e;
        } catch (Throwable th2) {
            C3225a.m5673a(f4493a, "parse result exception", th2);
            return c3268e;
        }
    }

    /* renamed from: a */
    public static String m6066a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("result") == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject.put("authCode", str2);
            jSONObject.put("data", jSONObjectOptJSONObject);
        }
        return jSONObject.toString();
    }
}
