package com.cmic.gen.sdk.auth;

import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p279e.C25244c;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.tencent.open.SocialConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.auth.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25210d {
    /* renamed from: a */
    public static JSONObject m103010a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, str);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, str2);
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: b */
    public static JSONObject m103012b(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, str);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, str2);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m103009a(String str, C25198a c25198a, JSONObject jSONObject) {
        String[] strArr = {"未知", "移动", "联通", "电信", "香港移动"};
        try {
            String strM102908b = c25198a.m102908b("operatortype", "0");
            if (!"0".equals(strM102908b) && !TextUtils.isEmpty(strM102908b)) {
                jSONObject.put("operatorType", strArr[Integer.parseInt(strM102908b)]);
                return jSONObject;
            }
            if ("103000".equals(str)) {
                jSONObject.put("operatorType", strArr[1]);
                return jSONObject;
            }
            jSONObject.put("operatorType", strArr[0]);
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m103008a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, "103000");
            jSONObject.put(SocialConstants.PARAM_APP_DESC, C40111a.f146200j);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: a */
    public static JSONObject m103011a(String str, String str2, C25198a c25198a, JSONObject jSONObject) throws NumberFormatException {
        String str3;
        String str4;
        String str5;
        String str6 = "0";
        JSONObject jSONObject2 = new JSONObject();
        try {
            int i11 = Integer.parseInt(c25198a.m102908b("authType", "0"));
            int iM102910c = c25198a.m102910c("networktype");
            if (i11 == 3) {
                if (iM102910c == 3) {
                    str4 = "WIFI下网关鉴权";
                    str5 = "1";
                } else {
                    str4 = "网关鉴权";
                    str5 = "2";
                }
                String str7 = str5;
                str3 = str4;
                str6 = str7;
            } else {
                str3 = "其他";
            }
            jSONObject2.put(AbstractC30272b.JSON_ERRORCODE, str);
            jSONObject2.put("authType", str6);
            jSONObject2.put("authTypeDes", str3);
            if ("103000".equals(str)) {
                if (1 == c25198a.m102910c("logintype")) {
                    jSONObject2.put("openId", c25198a.m102907b("openId"));
                }
                jSONObject2.put("token", jSONObject.optString("token"));
                jSONObject2.put("tokenExpiresIn", jSONObject.optString("tokenExpiresIn"));
            } else {
                jSONObject2.put(SocialConstants.PARAM_APP_DESC, str2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C25244c.m103188b("AuthnResult", "返回参数:" + jSONObject2.toString());
        return jSONObject2;
    }
}
