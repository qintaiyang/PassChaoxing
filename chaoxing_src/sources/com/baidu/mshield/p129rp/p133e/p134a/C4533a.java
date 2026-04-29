package com.baidu.mshield.p129rp.p133e.p134a;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4541d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.e.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4533a {

    /* renamed from: a */
    public Context f12595a;

    /* renamed from: a */
    public boolean m12109a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        C4510a.m12010b("report from" + str3);
        C4510a.m12010b("sj-trigger report" + str);
        try {
            if (TextUtils.isEmpty(str2)) {
                str4 = null;
            } else {
                str4 = "&topic=" + str2;
            }
            String str5 = str4;
            String str6 = C4538a.m12235f(this.f12595a) + "p/1/r";
            C4510a.m12010b("sj-trigger report" + str6);
            String strM12265a = C4541d.m12265a(this.f12595a, str6, str, false, false, str5);
            if (TextUtils.isEmpty(strM12265a)) {
                return false;
            }
            return new JSONObject(strM12265a).getInt("response") == 1;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return true;
        }
    }

    public C4533a(Context context) {
        this.f12595a = context;
    }

    /* renamed from: a */
    public void m12108a() {
        try {
            JSONObject jSONObject = new JSONObject(C4541d.m12267a(this.f12595a, C4538a.m12235f(this.f12595a) + "p/1/rs", false, true)).getJSONObject("c");
            C4535a c4535aM12132a = C4535a.m12132a(this.f12595a);
            int iOptInt = jSONObject.optInt("n");
            if (iOptInt > 0) {
                c4535aM12132a.m12181i(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("i");
            if (iOptInt2 > 0) {
                c4535aM12132a.m12193m(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("i2");
            if (iOptInt3 > 0) {
                c4535aM12132a.m12190l(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("w");
            if (iOptInt4 > 0) {
                c4535aM12132a.m12178h(iOptInt4);
            }
            if (jSONObject.optInt("s1") > 0) {
                c4535aM12132a.m12184j(jSONObject.optInt("s1"));
            }
            int iOptInt5 = jSONObject.optInt("s2");
            if (iOptInt5 > 0) {
                c4535aM12132a.m12172f(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt(DispatchConstants.TIMESTAMP);
            if (iOptInt6 > 0) {
                c4535aM12132a.m12187k(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("l1");
            if (iOptInt7 > 0) {
                c4535aM12132a.m12196n(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("l2");
            if (iOptInt8 > 0) {
                c4535aM12132a.m12199o(iOptInt8);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }
}
