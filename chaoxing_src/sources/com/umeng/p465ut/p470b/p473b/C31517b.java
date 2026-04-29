package com.umeng.p465ut.p470b.p473b;

import com.umeng.p465ut.p466a.C31496a;
import com.umeng.p465ut.p466a.p469c.C31510e;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31517b {

    /* renamed from: d */
    int f120959d = -1;

    /* renamed from: a */
    public static boolean m127287a(int i11) {
        return i11 >= 0 && i11 != 10012;
    }

    /* renamed from: a */
    public static C31517b m127286a(String str) {
        JSONObject jSONObject;
        C31517b c31517b = new C31517b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                c31517b.f120959d = jSONObject2.getInt("code");
            }
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null && jSONObject.has("id") && jSONObject.has("d_ts")) {
                C31519d.m127289a(C31496a.m127236a().m127238a()).m127301a(jSONObject.getString("id"), jSONObject.getLong("d_ts"));
            }
            C31510e.m127265a("BizResponse", "content", str);
            return c31517b;
        } catch (Throwable th2) {
            C31510e.m127265a("", th2.toString());
            return c31517b;
        }
    }
}
