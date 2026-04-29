package com.chaoxing.mobile.login;

import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.util.C26107m;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16761i {
    /* renamed from: a */
    public static C25893a m64965a(String url) {
        C25893a c25893a = new C25893a();
        try {
            JSONObject jSONObject = new JSONObject(C26107m.m106675h(url));
            c25893a.m105748c(jSONObject.optInt("result"));
            c25893a.m105749d(jSONObject.optString("errorMsg"));
            return c25893a;
        } catch (Exception e11) {
            e11.printStackTrace();
            c25893a.m105749d("网络异常，邮箱绑定失败");
            return c25893a;
        }
    }
}
