package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27463w0 {
    /* renamed from: a */
    private static void m110486a(String str, String str2) {
        C27406b0.m110129a().m110132a(new C27431j1(str, str2));
    }

    /* renamed from: a */
    public static boolean m110487a() throws NumberFormatException {
        String strM110384a = AbstractC27451q0.m110384a();
        if (TextUtils.isEmpty(strM110384a)) {
            strM110384a = C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_time_interval", "");
            AbstractC27451q0.m110395f(strM110384a);
        }
        String strM110404m = AbstractC27451q0.m110404m();
        if (TextUtils.isEmpty(strM110404m)) {
            strM110404m = C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_time_last", "");
            AbstractC27451q0.m110389c(strM110404m);
        }
        if (!TextUtils.isEmpty(strM110384a) && !TextUtils.isEmpty(strM110404m)) {
            try {
                return System.currentTimeMillis() - Long.parseLong(strM110404m) > ((long) Integer.parseInt(strM110384a));
            } catch (NumberFormatException e11) {
                C27460v.m110478e("GetPublicKey", "checkCachePubKey NumberFormatException :" + e11.getMessage());
            }
        }
        return true;
    }

    /* renamed from: b */
    public static void m110488b(String str, String str2) {
        C27442n0 c27442n0M110481a;
        String str3;
        String strReplace = "{url}/getPublicKey?keytype=4".replace("{url}", AbstractC27404a1.m110113f(str, str2));
        String strM110394f = AbstractC27451q0.m110394f();
        HashMap map = new HashMap();
        map.put("App-Id", strM110394f);
        try {
            c27442n0M110481a = AbstractC27462w.m110481a(strReplace, new byte[0], map);
        } catch (Exception e11) {
            C27460v.m110478e("GetPublicKey", "get pubKey response Exception :" + e11.getMessage());
            c27442n0M110481a = null;
        }
        if (c27442n0M110481a == null) {
            str3 = "get pubKey response is null";
        } else if (c27442n0M110481a.m110338b() == 200) {
            if (TextUtils.isEmpty(c27442n0M110481a.m110337a())) {
                return;
            }
            m110490d(c27442n0M110481a.m110337a(), str2);
            return;
        } else {
            str3 = "get pubKey fail HttpCode :" + c27442n0M110481a.m110338b();
        }
        C27460v.m110478e("GetPublicKey", str3);
    }

    /* renamed from: d */
    private static void m110490d(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("publicKey");
            String strOptString2 = jSONObject.optString("publicKeyOM");
            String strOptString3 = jSONObject.optString("pubkey_version");
            String str3 = System.currentTimeMillis() + "";
            String strOptString4 = jSONObject.optString("timeInterval");
            C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_oper", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", strOptString));
            C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_maint", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", strOptString2));
            C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_time_interval", strOptString4);
            C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_version", strOptString3);
            C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_time_last", str3);
            AbstractC27451q0.m110393e(strOptString);
            AbstractC27451q0.m110391d(strOptString2);
            AbstractC27451q0.m110397g(strOptString3);
            AbstractC27451q0.m110389c(str3);
            AbstractC27451q0.m110395f(strOptString4);
        } catch (JSONException e11) {
            C27460v.m110478e("GetPublicKey", "get pubKey parse json JSONException :" + e11.getMessage());
        }
    }

    /* renamed from: c */
    public static String m110489c(String str, String str2) {
        String strM110406o;
        String strM110388c = AbstractC27451q0.m110388c();
        if (TextUtils.isEmpty(strM110388c)) {
            strM110388c = C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_version", "");
            AbstractC27451q0.m110397g(strM110388c);
        }
        if (!"2.0".equals(strM110388c)) {
            m110486a(str, str2);
            return null;
        }
        if ("maint".equals(str2)) {
            strM110406o = AbstractC27451q0.m110405n();
            if (TextUtils.isEmpty(strM110406o)) {
                strM110406o = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_maint", ""));
                AbstractC27451q0.m110391d(strM110406o);
            }
        } else {
            strM110406o = AbstractC27451q0.m110406o();
            if (TextUtils.isEmpty(strM110406o)) {
                strM110406o = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "public_key_oper", ""));
                AbstractC27451q0.m110393e(strM110406o);
            }
        }
        if (!TextUtils.isEmpty(strM110406o) && !m110487a()) {
            return strM110406o;
        }
        m110486a(str, str2);
        return null;
    }
}
