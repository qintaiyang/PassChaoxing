package com.alipay.apmobilesecuritysdk.p081d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p080c.C3940a;
import com.alipay.apmobilesecuritysdk.p082e.C3952e;
import com.alipay.apmobilesecuritysdk.p082e.C3953f;
import com.alipay.apmobilesecuritysdk.p083f.C3957a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p319q2.C6671a;
import p340s2.C7174c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3945c {
    /* renamed from: a */
    public static Map<String, String> m8607a(Context context) throws JSONException {
        C7174c c7174cM24022e = C7174c.m24022e();
        HashMap map = new HashMap();
        C3953f c3953fM8629a = C3952e.m8629a(context);
        String strM24019b = C7174c.m24019b(context);
        String strM24021d = C7174c.m24021d(context);
        String strM24040w = C7174c.m24040w(context);
        String strM24000A = C7174c.m24000A(context);
        if (c3953fM8629a != null) {
            if (C6671a.m22033d(strM24019b)) {
                strM24019b = c3953fM8629a.m8630a();
            }
            if (C6671a.m22033d(strM24021d)) {
                strM24021d = c3953fM8629a.m8632b();
            }
            if (C6671a.m22033d(strM24040w)) {
                strM24040w = c3953fM8629a.m8634c();
            }
            if (C6671a.m22033d(strM24000A)) {
                strM24000A = c3953fM8629a.m8638e();
            }
        }
        String str = strM24019b;
        String str2 = strM24021d;
        String str3 = strM24040w;
        String str4 = strM24000A;
        C3953f c3953f = new C3953f(str, str2, str3, "", str4);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", c3953f.m8630a());
                jSONObject.put("imsi", c3953f.m8632b());
                jSONObject.put("mac", c3953f.m8634c());
                jSONObject.put("bluetoothmac", c3953f.m8636d());
                jSONObject.put("gsi", c3953f.m8638e());
                String string = jSONObject.toString();
                C3957a.m8682a("device_feature_file_name", "device_feature_file_key", string);
                C3957a.m8681a(context, "device_feature_prefs_name", "device_feature_prefs_key", string);
            } catch (Exception e10) {
                C3940a.m8601a(e10);
            }
        }
        map.put("AD1", str);
        map.put("AD2", str2);
        map.put("AD3", C7174c.m24030m(context));
        map.put("AD5", C7174c.m24034q(context));
        map.put("AD6", C7174c.m24036s(context));
        map.put("AD7", C7174c.m24038u(context));
        map.put("AD8", str3);
        map.put("AD9", C7174c.m24042y(context));
        map.put("AD10", str4);
        map.put("AD11", C7174c.m24027j());
        map.put("AD12", c7174cM24022e.m24044a());
        map.put("AD13", C7174c.m24029l());
        map.put("AD14", C7174c.m24033p());
        map.put("AD15", C7174c.m24035r());
        map.put("AD16", C7174c.m24037t());
        map.put("AD17", "");
        map.put("AD19", C7174c.m24002C(context));
        map.put("AD20", C7174c.m24039v());
        map.put("AD22", "");
        map.put("AD23", C7174c.m24006G(context));
        map.put("AD24", C6671a.m22041l(C7174c.m24032o(context)));
        map.put("AD26", C7174c.m24028k(context));
        map.put("AD27", C7174c.m24005F());
        map.put("AD28", C7174c.m24009J());
        map.put("AD29", C7174c.m24013N());
        map.put("AD30", C7174c.m24007H());
        map.put("AD31", C7174c.m24011L());
        map.put("AD32", C7174c.m24001B());
        map.put("AD33", C7174c.m24003D());
        map.put("AD34", C7174c.m24010K(context));
        map.put("AD35", C7174c.m24012M(context));
        map.put("AD36", C7174c.m24008I(context));
        map.put("AD37", C7174c.m24043z());
        map.put("AD38", C7174c.m24041x());
        map.put("AD39", C7174c.m24024g(context));
        map.put("AD40", C7174c.m24026i(context));
        map.put("AD41", C7174c.m24023f());
        map.put("AD42", C7174c.m24025h());
        map.put("AL3", C7174c.m24004E(context));
        return map;
    }
}
