package cn.com.chinatelecom.account.sdk.p024a;

import androidx.core.app.NotificationCompat;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.C2634b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.sdk.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2670c {

    /* renamed from: a */
    private static final String f2550a = "c";

    /* renamed from: a */
    public static C2672e m2469a(String str) {
        C2672e c2672e = new C2672e();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            String strOptString2 = jSONObject.optString("ifaaMsg");
            c2672e.m2482a(iOptInt);
            c2672e.m2484a(strOptString);
            c2672e.m2495g(strOptString2);
            jSONObject.remove("ifaaMsg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (iOptInt != 0 || jSONObjectOptJSONObject == null) {
                c2672e.m2492e(jSONObject.toString());
            } else {
                long jOptLong = (jSONObjectOptJSONObject.optLong("expiredTime") * 1000) + System.currentTimeMillis();
                c2672e.m2483a(jOptLong);
                c2672e.m2488c(jSONObjectOptJSONObject.optString("number"));
                c2672e.m2486b(jSONObjectOptJSONObject.optString("operatorType"));
                c2672e.m2490d(C2634b.m2094a(jSONObjectOptJSONObject.optString("gwAuth")));
                jSONObjectOptJSONObject.put("expiredTime", jOptLong);
                jSONObjectOptJSONObject.remove("gwAuth");
                jSONObjectOptJSONObject.remove("number");
                jSONObject.put("data", jSONObjectOptJSONObject);
                c2672e.m2492e(jSONObject.toString());
                jSONObject.put("data", jSONObjectOptJSONObject);
            }
            c2672e.m2494f(jSONObject.toString());
            return c2672e;
        } catch (Throwable th) {
            C2629a.m2077a(f2550a, "parse result exception", th);
            return c2672e;
        }
    }

    /* renamed from: a */
    public static String m2470a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("result") == 0) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject.put("authCode", str2);
            jSONObject.put("data", jSONObjectOptJSONObject);
        }
        return jSONObject.toString();
    }
}
