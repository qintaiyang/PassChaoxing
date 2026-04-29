package com.baidu.mshield.p162rp.p166e.p167a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5067d;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.e.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5059a {

    /* renamed from: a */
    public Context f14322a;

    /* renamed from: a */
    public boolean m15390a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        C5036a.m15291b("report from" + str3);
        C5036a.m15291b("sj-trigger report" + str);
        try {
            if (TextUtils.isEmpty(str2)) {
                str4 = null;
            } else {
                str4 = "&topic=" + str2;
            }
            String str5 = str4;
            String str6 = C5064a.m15516f(this.f14322a) + "p/1/r";
            C5036a.m15291b("sj-trigger report" + str6);
            String strM15546a = C5067d.m15546a(this.f14322a, str6, str, false, false, str5);
            if (TextUtils.isEmpty(strM15546a)) {
                return false;
            }
            return new JSONObject(strM15546a).getInt("response") == 1;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return true;
        }
    }

    public C5059a(Context context) {
        this.f14322a = context;
    }

    /* renamed from: a */
    public void m15389a() {
        try {
            JSONObject jSONObject = new JSONObject(C5067d.m15548a(this.f14322a, C5064a.m15516f(this.f14322a) + "p/1/rs", false, true)).getJSONObject("c");
            C5061a c5061aM15413a = C5061a.m15413a(this.f14322a);
            int iOptInt = jSONObject.optInt(C16774n.f59671j);
            if (iOptInt > 0) {
                c5061aM15413a.m15462i(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("i");
            if (iOptInt2 > 0) {
                c5061aM15413a.m15474m(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("i2");
            if (iOptInt3 > 0) {
                c5061aM15413a.m15471l(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt(SpeechInfo.WORD);
            if (iOptInt4 > 0) {
                c5061aM15413a.m15459h(iOptInt4);
            }
            if (jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_1) > 0) {
                c5061aM15413a.m15465j(jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_1));
            }
            int iOptInt5 = jSONObject.optInt(UAPMCustomMapping.STRING_PARAM_2);
            if (iOptInt5 > 0) {
                c5061aM15413a.m15453f(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt("t");
            if (iOptInt6 > 0) {
                c5061aM15413a.m15468k(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("l1");
            if (iOptInt7 > 0) {
                c5061aM15413a.m15477n(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("l2");
            if (iOptInt8 > 0) {
                c5061aM15413a.m15480o(iOptInt8);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }
}
